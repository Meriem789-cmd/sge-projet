# SGE - Système de Gestion des Étudiants

Projet Spring Boot réalisé dans le cadre du mini projet Atelier Environnement de Développement.

## Fonctionnalités

### Partie 1
- Gestion des étudiants
- Gestion des filières
- Gestion des modules
- Gestion des notes
- API REST avec Spring Boot

### Partie 2
- Génération des bulletins de notes avec Thymeleaf
- Calcul de la moyenne générale
- Affichage des mentions
- Interface web dynamique

### Partie 3
- Sécurité avec Spring Security et JWT
- Gestion des rôles ADMIN / USER
- Authentification et autorisation
- Déconnexion sécurisée

---

## Technologies utilisées

- Java 17
- Spring Boot
- Spring Security
- JWT
- Thymeleaf
- Maven
- MySQL

---

## Configuration de la base de données

Créer une base de données MySQL :

```sql
CREATE DATABASE sge;
```

Modifier le fichier `application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sge
spring.datasource.username=root
spring.datasource.password=
```

---

## Lancer le projet

```bash
mvn spring-boot:run
```

Ou lancer la classe principale depuis IntelliJ.

---

## Comptes de test

### ADMIN
- username : admin
- password : admin

### USER
- username : user
- password : user

---

## Captures d’écran
- page bulletins
- page login
- page notes
- sécurité JWT

---

## Auteur

- Meriem