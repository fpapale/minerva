# Struttura del Backend - Progetto MINERVA

## 1. Gestione del Progetto (Maven Multi-Module)
Il backend è strutturato come un progetto Maven Multi-Modulo per garantire una netta separazione delle responsabilità e facilitare la manutenzione.
Il **POM Root** (`d:\Minerva\pom.xml`) aggrega tutti i sottomoduli del progetto, permettendo la compilazione centralizzata di tutta la soluzione tramite un singolo comando (`mvn clean install`).
Il modulo **BOM (Bill of Materials)** (`minerva-bom`) definisce le versioni di tutte le dipendenze esterne (Spring Boot, HAPI FHIR, Camunda, ecc.) per assicurare omogeneità tra i sottomoduli, evitando conflitti di versione senza forzare relazioni genitore-figlio rigide.

## 2. Moduli Principali (Core)
- **`minerva-common`**: Contiene le classi di utilità condivise, le definizioni delle eccezioni globali (es. `MinervaException`), i DTO di base e i componenti trasversali utilizzati da tutti gli altri moduli.
- **`minerva-tenant-core`**: Implementa il cuore della logica multi-tenant.
  - `TenantFilter.java`: Filtro Servlet che estrae il tenant ID dalle richieste in ingresso.
  - `TenantContext.java`: Gestore del contesto basato su `ThreadLocal` per memorizzare il tenant corrente in modo thread-safe durante il ciclo di vita della richiesta.
  - `MultiTenantDataSource.java`: Motore di instradamento del database che estende `AbstractRoutingDataSource`.
  - `TenantConfig.java`: Configurazione dei database virtuali per i diversi tenant (es. `tenant1`, `tenant2`, `default`).
- **`minerva-experience`**: È il modulo eseguibile finale (l'Application Entry Point). Contiene l'annotazione `@SpringBootApplication`, i controller REST esposti al frontend (es. `CockpitController`) e aggrega le dipendenze degli altri moduli. Questo strato orchestrale mappa le richieste HTTP verso i servizi interni.

## 3. Moduli Funzionali (Dominio)
I moduli funzionali implementano le logiche di business specifiche del dominio Wound Care:
- **`minerva-guard`**: Sicurezza, autenticazione, autorizzazione, IAM (Identity and Access Management) e audit logs per la compliance (NIS2/GDPR).
- **`minerva-atlas`**: Integrazione HAPI FHIR per l'archiviazione e lo scambio interoperabile dei dati sanitari.
- **`minerva-woundvision`**: Modulo responsabile dell'elaborazione delle immagini e dell'integrazione con algoritmi di computer vision per l'analisi oggettiva delle lesioni.
- **`minerva-pathways`**: Modulo basato sul motore Camunda per l'orchestrazione e l'esecuzione dei flussi di lavoro clinici (PDTA).
- **`minerva-device-gateway`**: Gateway per la ricezione e la quarantena dei payload IoT inviati dai dispositivi diagnostici (es. WoundViewer).
- **`minerva-insight`** e **`minerva-observatory`**: Moduli per l'analisi dei dati (Analytics), calcolo KPI clinici, reporting avanzato e machine learning sulle traiettorie di cura.
- **`minerva-connect`**: Livello di integrazione con sistemi terzi e legacy delle strutture sanitarie (HL7 v2, DICOM, ecc.).
- **`minerva-identity`**: Gestione avanzata delle anagrafiche dei pazienti e del personale, incluse logiche di consenso privacy.
- **`minerva-research`**: Modulo per l'estrazione e l'anonimizzazione dei dati per scopi di ricerca clinica e trial.
