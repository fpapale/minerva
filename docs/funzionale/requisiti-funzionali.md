# Documento dei Requisiti Funzionali - Progetto MINERVA

## 1. Introduzione
Il Progetto **MINERVA** si pone come una piattaforma SaaS avanzata dedicata al monitoraggio, alla diagnosi e alla cura delle ferite croniche (Wound Care). L'obiettivo principale è fornire agli operatori sanitari uno strumento integrato per la gestione end-to-end dei pazienti, supportato da tecnologie di intelligenza artificiale, integrazione di dispositivi IoT medicali e un rigoroso rispetto delle normative sulla privacy e la sicurezza.

## 2. Obiettivi del Sistema
- **Gestione Pazienti e PDTA**: Digitalizzazione dei Percorsi Diagnostico Terapeutico Assistenziali (PDTA) per garantire cure standardizzate e tracciabili.
- **Integrazione Dispositivi (WoundViewer)**: Acquisizione automatica di misurazioni e parametri direttamente da dispositivi diagnostici specializzati.
- **Analisi Predittiva e Intelligenza Artificiale**: Valutazione dell'evoluzione delle lesioni e previsione dei tempi di guarigione.
- **Compliance Normativa**: Totale aderenza a GDPR, NIS2 e alle normative sui dispositivi medici (MDR).

## 3. Moduli Funzionali Core
### 3.1. Clinical Cockpit (Dashboard)
Una vista centralizzata che fornisce al medico o all'operatore un riassunto immediato:
- KPI principali (pazienti attivi, allerte critiche, dispositivi connessi).
- Flusso di lavoro giornaliero e task prioritari.
- Stato di connessione al database del tenant specifico per garantire l'isolamento dei dati.

### 3.2. Dettaglio Paziente e Gestione Lesioni
- Anagrafica completa e storia clinica.
- Visualizzazione cronologica delle lesioni con parametri dimensionali (Area, Profondità) acquisiti dai dispositivi.
- Validazione medica delle misurazioni.

### 3.3. Pathway Editor (PDTA)
- Strumento per la definizione e la modifica dei protocolli di cura.
- Motore di regole adattive basato su linee guida internazionali e dati storici.

### 3.4. Gestione Dispositivi (Device Gateway)
- Monitoraggio dello stato (online/offline) della flotta di dispositivi.
- Gestione della manutenzione, quarantena dei dati anomali e aggiornamenti firmware.

### 3.5. Analytics & AI
- Elaborazione dei dati raccolti per estrarre insight clinici.
- Curve di guarigione, previsioni di rischio (es. infezione) e metriche di performance dei modelli.

### 3.6. Sicurezza e Audit Logs
- Tracciamento immutabile di tutte le azioni sensibili nel sistema (lettura dati, modifiche ai protocolli, accessi anomali).
- Checklist automatizzate per la verifica della compliance (GDPR, NIS2).

## 4. Requisiti Non Funzionali
- **Multi-Tenancy**: Ogni struttura sanitaria (tenant) deve operare in un ambiente dati completamente isolato per garantire la massima riservatezza e conformità.
- **Scalabilità e Performance**: Architettura a micro-moduli progettata per crescere orizzontalmente.
- **Interfaccia Utente (UX/UI)**: Design responsivo, moderno e accessibile (Clinical Precision Theme), con componenti interattivi ottimizzati per l'efficienza clinica.
