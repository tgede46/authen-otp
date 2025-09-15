# Authen OTP

Ce projet est une application d'authentification basée sur Spring Boot, utilisant un système de double authentification (mot de passe + OTP envoyé par email).

## Fonctionnalités principales
- Authentification par nom d'utilisateur et mot de passe
- Génération et envoi d'un code OTP par email
- Validation de l'OTP pour finaliser la connexion

## Structure du projet
- `Controller/` : Contrôleur REST pour la gestion de l'authentification
- `DTO/` : Objets de transfert de données (LoginRequest, OtpRequest)
- `entite/` : Entité JPA représentant l'utilisateur
- `repository/` : Accès aux données (UserRepository)
- `service/` : Logique métier (génération OTP, envoi email)
- `security/` : Configuration de la sécurité Spring

## Prérequis
- Java 21
- Maven 3.9+
- Accès à une base de données compatible JPA (ex : H2, MySQL, PostgreSQL)
- Serveur SMTP pour l'envoi des emails

## Installation
1. Clonez le dépôt :
   ```bash
   git clone <url-du-repo>
   cd authen-otp
   ```
2. Configurez le fichier `src/main/resources/application.properties` avec vos paramètres de base de données et d'email.
3. Compilez et lancez l'application :
   ```bash
   ./mvnw spring-boot:run
   ```

## API
- `POST /auth/login` :
  - Body : `{ "username": "...", "password": "..." }`
  - Réponse : "OTP envoyé à votre email."
- `POST /auth/verify-otp` :
  - Body : `{ "username": "...", "otp": "..." }`
  - Réponse : "Authentification réussie" ou erreur

## Tests
Lancez les tests avec :
```bash
./mvnw test
```

## Auteurs
- Gedeon Kp

## Licence
Ce projet est open-source, sous licence Apache 2.0.
