# TP 25 — Conteneurisation des microservices avec Docker + découverte via Consul

Architecture `client-service`, `voiture-service`, `gateway` (Spring Cloud Gateway), **MySQL** et **phpMyAdmin**,
orchestrée par **Docker Compose**, avec enregistrement et découverte automatiques dans **Consul**.

## Consul : 3 microservices enregistrés et sains

![Consul UI](screenshots/02-consul-ui.png)

## Gateway → Consul → services (et Feign client → voiture)

![Flux](screenshots/01-gateway-consul-flow.png)

## Ce que démontre l'exécution

- `docker compose ps` : 6 conteneurs (`consul`, `mysql`, `phpmyadmin`, `voiture`, `client`, `gateway`)
- `GET :8500/v1/catalog/services` → `client-service`, `consul`, `gateway-service`, `voiture-service`
- Appels REST via la gateway `:8888` : `/api/voitures`, `/api/clients`, `/api/clients/1/voiture`
- `client-service` appelle `voiture-service` par **Feign** en résolvant l'instance via Consul (aucune URL en dur)
- Données persistées dans MySQL (`clientdb`, `voituredb`), administration via phpMyAdmin

## Structure

```text
tp25-docker-consul-microservices
├── voiture-service/   # Spring Boot + JPA + Consul (8089)
├── client-service/    # Spring Boot + JPA + Feign + Consul (8088)
├── gateway/           # Spring Cloud Gateway + Consul (8888)
├── mysql-init/        # création des bases
├── docker-compose.yml
└── screenshots/
```

## Exécution

```bash
docker compose up -d --build
curl http://localhost:8500/ui                         # Consul
curl http://localhost:8888/api/voitures                # via gateway
curl http://localhost:8888/api/clients/1/voiture       # Feign via Consul
```