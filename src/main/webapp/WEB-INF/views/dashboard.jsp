<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>TravelAuth | Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css" />
  </head>
  <body>
    <div class="dashboard-shell">
      <div class="dashboard-card">
        <div class="dashboard-header">
          <div>
            <p class="eyebrow">Dashboard</p>
            <h1>Welcome, <c:out value="${sessionScope.userName}" /></h1>
          </div>
          <form action="${pageContext.request.contextPath}/logout" method="post">
            <button class="secondary-btn" type="submit">Logout</button>
          </form>
        </div>
        <p>Email: <c:out value="${sessionScope.userEmail}" /></p>
        <div class="summary-grid">
          <div class="stat-card"><p>Trips booked</p><strong>03</strong></div>
          <div class="stat-card"><p>Upcoming flights</p><strong>02</strong></div>
          <div class="stat-card"><p>Reward points</p><strong>1,200</strong></div>
        </div>
        <div class="dashboard-actions">
          <a class="primary-btn" href="${pageContext.request.contextPath}/">Home</a>
        </div>
      </div>
    </div>
  </body>
</html>