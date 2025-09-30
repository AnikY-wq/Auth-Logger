# OAuth Login Backend Service

This is a modular Spring Boot service for OAuth2 authentication with Google and GitHub, storing user data in MongoDB
Atlas. It's designed to be easily integrated into other projects as a reusable authentication module.

## Features

- OAuth2 login with Google and GitHub
- User data storage in MongoDB with provider-specific details
- REST API endpoints for authentication status and user info
- Configurable via external properties/environment variables

## Prerequisites

- Java 17
- Maven
- MongoDB Atlas account (or local MongoDB)
- Google and GitHub OAuth app credentials

## Setup

1. Clone the repository.
2. Configure environment variables or `application.yml`:
    - `MONGODB_URI`: MongoDB connection string
    - `GOOGLE_CLIENT_ID` and `GOOGLE_CLIENT_SECRET`
    - `GITHUB_CLIENT_ID` and `GITHUB_CLIENT_SECRET`
3. Build and run: `mvn spring-boot:run`

## Endpoints

- **Login Endpoints**:
    - Google: `/oauth2/authorization/google`
    - GitHub: `/oauth2/authorization/github`
- **REST API**:
    - `GET /api/auth/status`: Returns `{ "authenticated": true/false }`
    - `GET /api/auth/user`: Returns user info (name, email) if authenticated

## Integration Guide

- **Frontend Integration**: Redirect users to the login endpoints. After callback, use session cookies to access
  protected APIs. For SPA (e.g., React), handle CORS if needed (add `@CrossOrigin` or global config).
- **Modular Reuse**: Include this as a dependency in your Spring Boot project. Import configurations or extend as
  needed.
- **Security Notes**: In production, enable CSRF, use HTTPS, and store secrets securely (e.g., via Vault or env).
- **Error Handling**: Default Spring error responses; customize via `@ExceptionHandler` if required.

## Design Notes

- **Repository Pattern**: Used via `MongoRepository` for user CRUD.
- **Builder Pattern**: In `User` for flexible object creation from providers.
- **Strategy Pattern**: For provider-specific data extraction in `CustomOAuth2UserService`.

For issues, check logs for OAuth errors (e.g., invalid credentials).