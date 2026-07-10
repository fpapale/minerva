# Architettura di Sistema - Progetto MINERVA

## 1. Visione d'Insieme
L'architettura del Progetto MINERVA è concepita secondo il paradigma del **Software as a Service (SaaS)** con un'infrastruttura separata tra Frontend e Backend (architettura disaccoppiata). La comunicazione tra i due livelli avviene tramite API RESTful su protocollo HTTP, strutturata per essere sicura, scalabile e manutenibile.

## 2. Tecnologie Scelte
- **Backend**: Java 25, Spring Boot 3.3.1, Maven (struttura multi-modulo).
- **Frontend**: Angular 18 (o versione più recente), Tailwind CSS.
- **Data Layer (In-memory per fase di sviluppo)**: H2 Database.

## 3. Gestione della Multi-Tenancy
Una delle sfide architetturali primarie è l'isolamento dei dati per le diverse strutture sanitarie (Tenant).
L'approccio scelto è il **Database-per-Tenant** (o Schema-per-Tenant), implementato a livello applicativo in Spring Boot nel seguente modo:
1. **Identificazione**: Il Frontend Angular inietta l'header HTTP `X-Tenant-ID` in tutte le richieste verso il Backend tramite degli HTTP Interceptor (o configurazione diretta dei servizi).
2. **Intercettazione (Filtro)**: Un `TenantFilter` nel Backend intercetta la richiesta HTTP, estrae l'header e lo memorizza nel contesto del thread locale (`TenantContext`).
3. **Routing del Datasource**: Un bean personalizzato che estende `AbstractRoutingDataSource` (chiamato `MultiTenantDataSource`) viene interrogato da Hibernate/JDBC prima di ogni query. Esso legge l'ID del tenant dal `TenantContext` e seleziona la connessione al database specifico per quel cliente.
4. **Isolamento e Sicurezza**: In assenza di un ID valido, il sistema esegue un fallback su un database di default o blocca la transazione per prevenire leak di dati.

## 4. Disaccoppiamento e API Gateway
Il Backend espone i propri servizi sulla porta standard 8080. Il Frontend Angular, girando in fase di sviluppo sulla porta 4200, comunica con il Backend in maniera diretta.
Per risolvere il problema del Cross-Origin Resource Sharing (CORS), le API Spring Boot sono esplicitamente annotate con `@CrossOrigin(origins = "http://localhost:4200")`, garantendo che i browser accettino le risposte dal dominio differente.

## 5. Deployment e Pacchettizzazione
Il sistema è organizzato per supportare future integrazioni CI/CD.
Il backend è pacchettizzato in un unico JAR eseguibile (`minerva-experience`) che aggrega tutti i moduli sottostanti, rendendolo ideale per deployment in ambienti containerizzati come Docker e orchestrazione via Kubernetes.
Il frontend viene compilato tramite `npm run build` producendo file statici ottimizzati, distribuibili su CDN o web server come Nginx.
