#!/bin/bash

echo "======================================================="
echo "         Avvio del Progetto MINERVA (SaaS)            "
echo "======================================================="

# Assicurati che lo script termini tutto quando viene interrotto con CTRL+C
trap "echo 'Terminazione dei servizi in corso...'; kill $BACKEND_PID $FRONTEND_PID; exit" SIGINT SIGTERM

echo "[1/2] Avvio del Backend Spring Boot in background (porta 8080)..."
./mvnw spring-boot:run -pl minerva-experience &
BACKEND_PID=$!

echo "[2/2] Avvio del Frontend Angular in background (porta 4200)..."
cd minerva-frontend
npm run start &
FRONTEND_PID=$!

echo ""
echo "Processo di avvio completato."
echo "- Il Backend risponderà su http://localhost:8080"
echo "- Il Frontend risponderà su http://localhost:4200"
echo "Premi CTRL+C per terminare entrambi i processi contemporaneamente."
echo "======================================================="

# Aspetta la terminazione dei processi in background
wait $BACKEND_PID $FRONTEND_PID
