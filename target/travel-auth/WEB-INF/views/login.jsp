<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>TravelAuth | Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css" />
  </head>
  <body>
    <div class="auth-shell">
      <div class="auth-card">
        <div class="auth-header">
          <p class="eyebrow">Welcome back</p>
          <h1>Login to your account</h1>
          <p>Manage your travel plans and bookings</p>
        </div>
        <c:if test="${param.required eq '1'}"><p class="form-message">Please log in to view your dashboard.</p></c:if>
        <c:if test="${param.loggedOut eq '1'}"><p class="form-message">You have been logged out.</p></c:if>
        <c:if test="${not empty error}"><p class="form-message error-message"><c:out value="${error}" /></p></c:if>
        <form class="auth-form" action="${pageContext.request.contextPath}/login" method="post">
          <label>Email address
            <input type="email" name="email" value="<c:out value='${email}' />" placeholder="you@example.com" required />
          </label>
          <label>Password
            <input type="password" name="password" placeholder="Enter your password" required minlength="6" />
          </label>
          <button type="submit" class="primary-btn full-width">Login</button>
        </form>
        <p class="auth-link-row">Don’t have an account? <a class="auth-link" href="${pageContext.request.contextPath}/register">Create one</a></p>
      </div>
    </div>
  </body>
</html>