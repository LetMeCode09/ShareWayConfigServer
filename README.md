# ShareWay Config Server

Este repositorio contiene el servidor de configuración centralizada de ShareWay 2.0, desarrollado con Spring Cloud Config Server.

Su función principal es proporcionar la configuración externa que necesita la API de ShareWay 2.0, separando la configuración del código fuente.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Cloud Config Server
- Maven
- Docker

## Funcionamiento

El Config Server se conecta al repositorio de configuración:

ShareWayConfigRepo --> https://github.com/LetMeCode09/ShareWayConfigRepo

Desde ese repositorio obtiene los archivos de configuración de la aplicación, por ejemplo:

- shareway-backend-dev.properties
- shareway-backend-prod.properties

El servidor se ejecuta por defecto en el puerto:

```bash
http://localhost:8888
```
Ejecución local

Para ejecutar el Config Server localmente:

```bash
mvn spring-boot:run
```

Ejecución con Docker

- Este proyecto incluye un Dockerfile para poder construir la imagen del Config Server.

```bash
 docker compose up --build -d
```

Ese docker-compose.yml levanta:

* MariaDB
* ShareWay Config Server
* ShareWay API
  
Relación con el resto del proyecto

Este repositorio forma parte de la arquitectura de ShareWay 2.0 junto con:

ShareWay2.0: backend y frontend de la aplicación --> https://github.com/LetMeCode09/ShareWay2.0
ShareWayConfigRepo: repositorio externo con los archivos .properties --> https://github.com/LetMeCode09/ShareWayConfigRepo

docker-compose.yml principal: encargado de levantar BBDD, servidor de configuración y API
