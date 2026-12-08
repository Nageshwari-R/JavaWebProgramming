<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>TravelAuth | Create Account</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css" />
  </head>
  <body>
    <div class="auth-shell">
      <div class="auth-card">
        <div class="auth-header">
          <p class="eyebrow">Start your trip</p>
          <h1>Create an account</h1>
          <p>Sign up to book and track your next getaway</p>
        </div>
        <c:if test="${not empty error}"><p class="form-message error-message"><c:out value="${error}" /></p></c:if>
        <form class="auth-form" action="${pageContext.request.contextPath}/register" method="post">
          <label>Full name
            <input type="text" name="name" value="<c:out value='${name}' />" placeholder="John Doe" required />
          </label>
          <label>Email address
            <input type="email" name="email" value="<c:out value='${email}' />" placeholder="you@example.com" required />
          </label>
          <label>Password
            <input type="password" name="password" placeholder="Create a password" required minlength="6" />
          </label>
          <label>Confirm password
            <input type="password" name="confirmPassword" placeholder="Re-enter your password" required minlength="6" />
          </label>
          <button type="submit" class="primary-btn full-width">Create account</button>
        </form>
        <p class="auth-link-row">Already have an account? <a class="auth-link" href="${pageContext.request.contextPath}/login">Login</a></p>
      </div>
    </div>
  </body>
</html>