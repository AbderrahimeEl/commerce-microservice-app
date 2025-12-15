A simple Spring Boot microservices architecture project using Spring Cloud, Docker, Consul, and Vault.

This repository is mainly for learning and experimentation with microservices concepts such as configuration management, service discovery, API gateway, and secrets management.

#### Architecture 
The project is composed of several independent microservices:

- config-service – Centralized configuration server (Spring Cloud Config)

- gateway-service – API Gateway for routing requests

- customer-service – Manages customers

- inventory-service – Manages products

- order-service – Manages orders and communicates with other services (Feign)

- billing-service – Demonstrates integration with HashiCorp Vault


#### Infrastructure components:

- Consul – Service discovery

- Vault – Secrets management

- Docker & Docker Compose – Local deployment