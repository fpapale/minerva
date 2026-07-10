package com.olidata.minerva.experience.cockpit;

import com.olidata.minerva.tenant.context.TenantContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/cockpit")
public class CockpitController {


    private static final Logger log = LoggerFactory.getLogger(CockpitController.class);

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CockpitController(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @GetMapping("/status")
    public Map<String, Object> getStatus() {
        String currentTenant = TenantContext.getTenantId();
        log.info("Richiesta di status per il Tenant: {}", currentTenant);

        // Eseguiamo una query sul database corrente del tenant per assicurarci che la connessione stia funzionando
        String dbUrl = "";
        try {
            dbUrl = jdbcTemplate.execute((java.sql.Connection conn) -> conn.getMetaData().getURL());
        } catch (Exception e) {
            log.error("Errore durante il recupero dei metadati del database: ", e);
            dbUrl = "Errore di connessione";
        }

        Map<String, Object> status = new HashMap<>();
        status.put("status", "ACTIVE");
        status.put("tenantId", currentTenant);
        status.put("databaseUrl", dbUrl);
        status.put("message", "Benvenuto nel Progetto MINERVA. Questo ambiente e isolato ed appartiene al tenant: " + currentTenant);
        
        return status;
    }
}
