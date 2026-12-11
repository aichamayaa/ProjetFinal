# Clinique médicale / Medical Clinic

**[🇫🇷 Français](#-français) · [🇬🇧 English](#-english)**

---

## 🇫🇷 Français

API REST de gestion d'une clinique médicale, sécurisée par rôles (administrateur, médecin, patient), documentée avec Swagger, avec rappels automatiques de rendez-vous et une interface Web intégrée. Conteneurisée avec Docker et déployée sur Render.

### Comptes de démonstration

| Rôle | Courriel | Mot de passe |
|---|---|---|
| Administrateur | `admin@clinique.com` | `admin123` |
| Médecin | `dr.martin@clinique.com` | `medecin123` |
| Patient | s'inscrire depuis la page de connexion | |

### Technologies

Java 17, Spring Boot 3, Spring Security, JPA / Hibernate, JWT, Swagger (springdoc), Docker.

### Bilinguisme (français / anglais)

Un sélecteur **FR | EN** est offert sur la page de connexion et dans la barre de navigation. Le choix est mémorisé, et la langue du navigateur est détectée à la première visite.

- **Interface Web** (`static/index.html`) : les textes sont traduits à l'écran. Pour ajouter un texte, l'ajouter au dictionnaire `EN`.
- **API** : si la requête envoie `Accept-Language: en`, les messages de réponse et les erreurs de validation sont traduits (`MessageTranslator`, appliqué par `LocalizedResponseAdvice`). Sans cet en-tête, l'API répond en français.

---

## 🇬🇧 English

REST API for managing a medical clinic, secured by role (administrator, doctor, patient), documented with Swagger, with automatic appointment reminders and a built-in web interface. Containerized with Docker and deployed on Render.

### Demo accounts

| Role | Email | Password |
|---|---|---|
| Administrator | `admin@clinique.com` | `admin123` |
| Doctor | `dr.martin@clinique.com` | `medecin123` |
| Patient | sign up from the sign-in page | |

### Technologies

Java 17, Spring Boot 3, Spring Security, JPA / Hibernate, JWT, Swagger (springdoc), Docker.

### Bilingual support (French / English)

An **FR | EN** switch is available on the sign-in page and in the navigation bar. The choice is remembered, and the browser language is detected on the first visit.

- **Web interface** (`static/index.html`): texts are translated on screen. To add a text, add it to the `EN` dictionary.
- **API**: when the request sends `Accept-Language: en`, response messages and validation errors are translated (`MessageTranslator`, applied by `LocalizedResponseAdvice`). Without this header, the API answers in French.
