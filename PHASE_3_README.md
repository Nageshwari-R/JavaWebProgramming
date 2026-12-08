# Phase 3 - Travel Authentication System

> Historical phase guide: the Phase 3 `HttpServer` implementation has been
> replaced by the Phase 4 Servlet/JSP application. Use
> [PHASE_4_README.md](PHASE_4_README.md) for the current routes and deployment
> instructions. The source and commands below describe the earlier design.


## Overview

Phase 3 focuses on building a simple web-based authentication flow for the travel management system. It adds a Java HTTP backend, HTML5 login and signup pages, CSS3 styling, and JSON-based storage for user accounts.

This phase introduces the following features:

- Java backend server using `HttpServer`
- User registration and login endpoints
- JSON file storage for user accounts
- HTML5 forms for signup and login
- CSS3 responsive styling
- Dashboard redirect after successful login
- Validation rules for email format and password length

## Project Structure

```text
java project/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── app/
│   │   │       ├── Main.java
│   │   │       └── TravelAuthServer.java
│   │   └── resources/
│   │       └── web/
│   │           ├── index.html
│   │           ├── login.html
│   │           ├── signup.html
│   │           ├── dashboard.html
│   │           ├── styles.css
│   │           ├── script.js
│   │           ├── data.json
│   │           └── users.json
│   └── test/
│       └── java/
├── README.md
├── PHASE_3_README.md
└── out/
```

## Backend Features

The Java backend file `TravelAuthServer.java` starts a local HTTP server at:

```text
http://localhost:8080
```

### Endpoints

- `POST /api/register` - creates a new account
- `POST /api/login` - checks the entered email and password
- `GET /api/health` - returns server status

### JSON Storage

User data is saved in the file:

```text
src/resources/web/data.json
```

Each user record stores:

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "abc123"
}
```

## Frontend Features

### HTML5 pages

- `login.html` for user login
- `signup.html` for account creation
- `dashboard.html` for the user dashboard
- `index.html` for the landing page

### CSS3 styling

The stylesheet defines:

- page layout
- buttons and forms
- card-based layout
- responsive design
- authentication page styling

## Validation Rules

The frontend enforces the following rules:

- Email must be in a valid format, e.g. `name@example.com`
- Password must be at least 6 characters long
- Confirm password must match during signup
- All required fields must be filled before submission

## How to Run

The Phase 3 standalone server is no longer included. Build and deploy the
current application with Maven and Tomcat by following
[PHASE_4_README.md](PHASE_4_README.md).

## Example User Accounts

The application can use accounts such as:

```json
{
  "name": "anuska",
  "email": "anuska@gmail.com",
  "password": "anuska123"
}
```

```json
{
  "name": "Admin User",
  "email": "admin@gmail.com",
  "password": "travel123"
}
```

## Phase 3 Goal

This phase demonstrates how a Java backend can work with frontend HTML/CSS and JSON data to create a complete authentication system for a travel application.

## Future Phases

Later phases may include:

- database integration
- booking management
- payments
- trip recommendations
- admin dashboard
- user session management
