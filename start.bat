@echo off
echo =======================================================
echo          Avvio del Progetto MINERVA (SaaS)
echo =======================================================

echo [1/2] Avvio del Backend Spring Boot (porta 8080)...
start "MINERVA Backend" cmd /k ".\mvnw.cmd spring-boot:run -pl minerva-experience"

echo [2/2] Avvio del Frontend Angular (porta 4200)...
start "MINERVA Frontend" cmd /k "cd minerva-frontend && npm run start"

echo.
echo Processo di avvio completato. 
echo - Il Backend rispondera' su http://localhost:8080
echo - Il Frontend rispondera' su http://localhost:4200
echo Chiudi le due nuove finestre del terminale per fermare i servizi.
echo =======================================================
pause
