# Struttura del Frontend - Progetto MINERVA

## 1. Architettura e Tecnologie
Il frontend del Progetto MINERVA è un'applicazione Single Page Application (SPA) basata su **Angular 18**. L'approccio progettuale punta ad offrire un'interfaccia utente (UI) altamente reattiva, moderna e focalizzata sull'efficienza clinica.
Le tecnologie chiave includono:
- **Angular CLI**: Per lo scaffolding iniziale e la gestione dei processi di build.
- **Tailwind CSS**: Utilizzato per lo styling dei componenti. È stato adottato tramite caricamento globale in `index.html` per garantire rapida prototipazione ed aderenza alle specifiche di design.
- **Design System "Clinical Precision"**: Una palette di colori ottimizzata per il contesto medicale (ad es., Primary Blue `#00448C`), con tipografia chiara basata sul font *Inter* e l'impiego delle librerie di icone *Material Symbols Outlined*.

## 2. Configurazione Globale
- **`index.html`**: Definisce lo scheletro della pagina web. Include i collegamenti CDN per i font Google, la libreria Material Symbols e il framework Tailwind CSS (configurato tramite tag `<script>` con il setup del tema "Clinical Precision").
- **`app.html`**: Sostituisce il layout principale dell'applicazione, includendo in modo fisso i componenti infrastrutturali come la **SideNavBar** (menu laterale per la navigazione) e la **TopNavBar** (intestazione globale con ricerca globale e info utente). Contiene inoltre il `<router-outlet>` per il caricamento dinamico dei contenuti.

## 3. Struttura dei Componenti Pagina
L'interfaccia utente è strutturata in 6 sezioni principali, modellate come componenti Angular Standalone all'interno della directory `src/app/pages/`:
1. **Cockpit (`cockpit.component`)**: La dashboard principale per il monitoraggio dello stato del sistema. Visualizza dati dinamici (es. tenant attivo) recuperati dal backend.
2. **Patient Detail (`patient-detail.component`)**: L'interfaccia per la visualizzazione dettagliata della cartella clinica e dei parametri delle lesioni del singolo paziente.
3. **Pathway Editor (`pathway-editor.component`)**: L'ambiente visuale per la creazione e la configurazione dei PDTA (Percorsi Diagnostico Terapeutico Assistenziali).
4. **Devices (`devices.component`)**: La pagina dedicata al monitoraggio dello stato dei dispositivi medicali integrati (es. WoundViewer) e alla verifica dei dati acquisiti.
5. **Analytics (`analytics.component`)**: La sezione per l'analisi predittiva, le metriche aggregate e i KPI legati ai tempi di guarigione.
6. **Security Logs (`security-logs.component`)**: L'area per il tracciamento degli accessi (audit trail) e le checklist di conformità (NIS2, GDPR, MDR).

## 4. Routing
La gestione della navigazione è definita nel file `app.routes.ts`. Ogni componente di pagina è associato ad un URL specifico (es. `/cockpit`, `/patient-detail`). Il router è configurato con un reindirizzamento predefinito: ogni volta che l'utente atterra sulla radice (`/`), viene automaticamente rediretto al `cockpit`.
All'interno del menu laterale (`SideNavBar`), vengono utilizzate le direttive `routerLink` e `routerLinkActive` per aggiornare attivamente l'elemento di menu evidenziato in base all'URL corrente.

## 5. Integrazione con il Backend (REST Services)
La comunicazione con le API del backend (Spring Boot) avviene tramite il servizio `MinervaService` (`src/app/services/minerva.service.ts`).
- **HttpClient**: È configurato in `app.config.ts` tramite il provider `provideHttpClient()` ed iniettato nel costruttore dei servizi.
- **CORS e URL Assoluti**: Dato che il frontend e il backend vengono eseguiti su porte differenti (4200 e 8080 rispettivamente), il servizio effettua chiamate dirette su percorsi assoluti (es. `http://localhost:8080/api/cockpit/status`). Il backend è configurato per accettare queste chiamate tramite le annotazioni `@CrossOrigin`.
- Le chiamate restituiscono observable RxJS, a cui i componenti Angular si sottoscrivono per popolare dinamicamente la view (come implementato nel modulo Cockpit).
