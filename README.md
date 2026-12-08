# Personalised Trip and Travel Management System

## Project status

This project includes the Phase 1-3 learning examples and a Phase 4 Servlet/JSP
travel authentication web application. Phase 4 handles registration and login on
the server, tracks users with `HttpSession`, protects the dashboard, and invalidates
the session on logout. See [PHASE_4_README.md](PHASE_4_README.md) for its routes and
deployment steps.

## Requirements

- JDK 17 or later
- Apache Maven 3.9 or later
- Apache Tomcat 10.1 for the Phase 4 web application
- Visual Studio Code with the Extension Pack for Java (recommended)
- PowerShell, Command Prompt, or a VS Code terminal

Check that Java is installed:

```powershell
java -version
javac -version
```

`javac` is the Java compiler and `java` runs the compiled application.

## Folder structure

```text
java project/
├── .vscode/
│   └── settings.json                 # VS Code source and output settings
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── app/
│   │   │   │   └── Main.java         # Starts the console application
│   │   │   ├── model/
│   │   │   │   ├── User.java         # User entity implementing UserOperations
│   │   │   │   └── UserOperations.java # Interface for user operations
│   │   │   └── utils/
│   │   │       ├── Validation.java   # Basic boolean validation (Phase 1)
│   │   │       ├── AuthenticationValidator.java # Exception-based validation (Phase 2)
│   │   │       └── ValidationException.java    # Custom exception for validation errors
│   │   └── resources/                # Reserved for future resources
│   └── test/
│       └── java/                     # Reserved for future tests
└── README.md
```

The package names match the folders:

- `app` contains the main application class.
- `model` contains data classes (User) and interfaces (UserOperations).
- `utils` contains validation logic and custom exceptions.
- `utils` contains reusable helper classes such as `Validation`.

## Phase 1 features

### User entity

`User.java` represents one user in the travel management system.

#### Attributes

The class has two private `String` attributes:

```java
private String username;
private String password;
```

- `username` stores the user's name for registration.
- `password` stores the user's password for registration.

Both attributes are private so that other classes cannot change them directly.

#### Constructors

The class contains two constructors.

The default constructor creates an empty `User` object:

```java
public User() {
}
```

Example:

```java
User user = new User();
```

The parameterized constructor creates a `User` object with a username and
password immediately:

```java
public User(String username, String password) {
	this.username = username;
	this.password = password;
}
```

It is used in `Main.java` as follows:

```java
User user = new User(username, password);
```

Here, `this.username` refers to the attribute inside the object, while
`username` refers to the constructor parameter. The same applies to password.

#### Methods

`User.java` provides:

- A default constructor
- A parameterized constructor
- `getUsername()` and `getPassword()` getter methods
- `setUsername()` and `setPassword()` setter methods
- `displayUser()` to show the entered details

#### Encapsulation

Encapsulation means keeping data protected inside a class and allowing access
through controlled public methods. This project implements encapsulation by
declaring the attributes as `private` and providing public getters and setters:

```java
    public String getUsername() {
	return username;
   }

  public void setUsername(String username) {
  this.username = username;
  }
```

`Main.java` does not access `user.username` or `user.password` directly. It
creates the object and calls its public methods instead. `displayUser()` can
read the private attributes because it belongs to the `User` class.

### Validation

`Validation.java` uses basic Java string handling:

- `username == null` checks whether no username value exists.
- `password == null` checks whether no password value exists.
- `trim()` removes spaces from the beginning and end of the username for checking.
- `isEmpty()` checks whether the trimmed username contains no characters.
- `length()` checks the username and password sizes.
- `charAt(index)` reads one password character at a time.
- `Character.isDigit()` checks whether a password character is a number.

#### String handling examples

The following examples show how the methods are used in `Validation.java`:

```java
if (username == null) {
	System.out.println("Username cannot be null.");
}
```

`== null` checks whether the variable has no `String` object assigned.

```java
if (username.trim().isEmpty()) {
	System.out.println("Username cannot be empty.");
}
```

`trim()` removes leading and trailing spaces for the check. `isEmpty()` returns
`true` when no characters remain. Therefore, a value such as `"   "` is treated
as empty.

```java
if (username.length() < 5) {
	System.out.println("Username should contain at least 5 characters.");
}
```

`length()` returns the number of characters in the string.

```java
for (int index = 0; index < password.length(); index++) {
	if (Character.isDigit(password.charAt(index))) {
		hasDigit = true;
		break;
	}
}
```

The loop checks each password character. `charAt(index)` gets one character,
and `Character.isDigit()` checks whether that character is a number. `break`
stops the loop as soon as a digit is found.

The validation rules are:

- A username cannot be null.
- A username cannot be empty or contain only spaces after `trim()`.
- A username must contain at least 5 characters.
- A password cannot be null.
- A password must contain at least 8 characters.
- A password must contain at least one digit.

The methods return `true` for valid input and `false` for invalid input. They
also print a clear message explaining why the input failed.

### Main application

`Main.java` uses the demo username `traveluser` and password `travel1234`.
It calls the validation methods, creates a `User` object when both values are
valid, and prints either registration success or registration failure.

## Phase 4: Build and deploy

Build the deployable WAR from the project root:

```powershell
mvn clean package
```

Copy `target\travel-auth.war` to Tomcat 10.1's `webapps` directory, start Tomcat,
and open `http://localhost:8080/travel-auth/`. The Phase 4 app is a Servlet/JSP
application and must run in a Jakarta-compatible servlet container.

## Run the console learning example

For the earlier console example only, compile from the project root:

```powershell
cd "C:\path\to\java project"
```

Compile the Phase 1/2 console classes (plain `javac` does not compile the Servlet classes):

```powershell
New-Item -ItemType Directory -Force out
javac -d out src\main\java\model\User.java src\main\java\exception\AuthenticationValidator.java src\main\java\exception\ValidationException.java src\main\java\service\UserOperations.java src\main\java\app\Main.java
```

Run the application:

```powershell
java -cp out app.Main
```

The `-d out` option places compiled package folders under `out`. The `-cp out`
option tells Java where to find those compiled classes. `app.Main` prints the
Phase 4 deployment hint; it does not start a web server.

To remove compiled files after running:

```powershell
Remove-Item out -Recurse -Force
```

## Sample valid run

The application uses these values automatically:

```text
Username: traveluser
Password: travel1234
```

Output:

```text
Registration Successful!

User Details
Username: traveluser
Password: travel1234
```

## Sample invalid runs

For a username shorter than five characters:

```text
Username should contain at least 5 characters.
Registration Failed.
```

For a password without a digit:

```text
Password must contain at least one digit.
Registration Failed.
```

For a password shorter than eight characters:

```text
Password should contain at least 8 characters.
Registration Failed.
```

## OOP concepts used

- **Class:** `User`, `Validation`, and `Main` are classes.
- **Object:** `new User(username, password)` creates a user object.
- **Constructor:** Constructors initialize a `User` object.
- **Encapsulation:** `User` fields are private and accessed through getters and setters.
- **Methods:** Validation and display actions are written as methods.
- **Decision making:** `if` statements decide whether registration succeeds.

## Scope boundary

The console examples remain available for the earlier phases. The Phase 4 web
application is the supported authentication deployment.
