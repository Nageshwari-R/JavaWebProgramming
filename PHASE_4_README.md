# Phase 4 - Server-Side Integration and Execution

## Overview

The Personalised Trip and Travel Management System now handles account
registration and login using Jakarta Servlets, renders its authenticated travel
dashboard with JSP, and runs as a WAR on Apache Tomcat 10.1.

## Authentication routes

| Request | Behavior |
| --- | --- |
| `GET /login` | Displays the login JSP. |
| `POST /login` | Validates the email and password on the server, then creates an `HttpSession`. |
| `GET /register` | Displays the registration JSP. |
| `POST /register` | Validates and saves the account, then creates an `HttpSession`. |
| `GET /dashboard` | Forwards to the dashboard JSP only when the session is authenticated; otherwise redirects to login. |
| `POST /logout` | Invalidates the session and redirects to login. |

The JSP views are stored below `WEB-INF`, so clients cannot bypass the
`DashboardServlet` by requesting the dashboard view directly. Session tracking
uses an HTTP-only cookie with a 30-minute idle timeout. The login flow replaces
any pre-authentication session to reduce session-fixation risk.

## Account storage

Registration input is validated server-side for name, email format, password
length, duplicate email, and matching confirmation. Passwords are stored using
PBKDF2-HMAC-SHA256 with a random salt in `~/.travel-auth/users.json`. The
Phase 3 demo accounts from `data.json` are imported and hashed on first startup;
that seed file is packaged under `WEB-INF`, not served as a public static file.
The public `trips.json` contains only travel catalog data.

To choose another writable account-store path, configure Tomcat's JVM options:

```text
-Dtravel.auth.data=C:/path/to/travel-users.json
```

## Build and run

Requirements: JDK 17 or later, Maven 3.9 or later, and Apache Tomcat 10.1.

Build from the project root:

```powershell
mvn clean package
```

Copy `target\travel-auth.war` into Tomcat's `webapps` folder and start Tomcat:

```powershell
Copy-Item target\travel-auth.war C:\path\to\apache-tomcat-10.1\webapps\
C:\path\to\apache-tomcat-10.1\bin\startup.bat
```

Open `http://localhost:8080/travel-auth/`. Tomcat deploys the WAR as the
`/travel-auth` application. On first deployment, the seeded demo accounts are:

| Email | Password |
| --- | --- |
| `admin@gmail.com` | `travel123` |
| `testuser@gmail.com` | `test123` |

Use the registration page for additional accounts. Maven builds the WAR in this
workspace; a Tomcat installation is needed to execute JSPs and Servlets.