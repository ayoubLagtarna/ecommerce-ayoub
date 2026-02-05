
## Back-end
Java 21
SpringBoot 3.5.10


### Le Back end réalisé est une application micro-service
### Detail: micro service product-service 
product-service constitue une partie de l'application e-commerce Alten , il est developpé 
en repectant l'architecture hexagonal , principes SOLID et DRY 

l'objectif de cela est de favoriser la maintenabilité , la scalabilité , l'observabilité , deploiement facile à travers l'automatisation docker-compose.

OpenAPI 3.0 est mis dans product-service et authentication-service


###  Build and Run
Builder le projet et demarrer service par service , 
service-config est désactivé (pas besoin de le demarrer)

Point d'entrée : rest-api.http   (+ swagger-ui dispo aussi)

