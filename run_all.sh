#!/bin/bash

echo "Starting Discovery Service..."
nohup java -jar discovery-service/target/discovery-service-0.0.1-SNAPSHOT.jar > discovery.log 2>&1 &
echo "Discovery Service started (PID: $!)"
sleep 10

echo "Starting Auth Service..."
nohup java -jar auth-service/target/auth-service-0.0.1-SNAPSHOT.jar > auth.log 2>&1 &
echo "Auth Service started (PID: $!)"
sleep 5

echo "Starting Project Service..."
nohup java -jar project-service/target/project-service-0.0.1-SNAPSHOT.jar > project.log 2>&1 &
echo "Project Service started (PID: $!)"
sleep 5

echo "Starting API Gateway..."
nohup java -jar api-gateway/target/api-gateway-0.0.1-SNAPSHOT.jar > gateway.log 2>&1 &
echo "API Gateway started (PID: $!)"

echo "All services started!"
echo "Logs are being written to *.log files."
echo "Stop services with: pkill -f 'java -jar'"
