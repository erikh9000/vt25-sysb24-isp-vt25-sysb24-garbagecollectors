<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Uppdatering av kunddata</title>
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="JavaScript/client.js"></script>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>

  <header class="top-header">
  <div class="header-left">
    <img src="Images/logo.png" alt="Logotyp" class="logo">
  </div>
  <div class="header-text">
    <h1>Customer Management</h1>
    <p class="subtitle">Effektiv hantering av kunddata</p>
  </div>
</header>

  <div class="main-container">
    
    <aside class="sidebar">
      <a href="Main.jsp" class="home-link">Start</a>
      <a href="About.jsp" class="home-link">Om klienten</a>
    </aside>

    <section class="content">
      <div class="form-box">
        <h2>Uppdatering av kunddata</h2>

        <label for="customerSelect">Välj kund-ID:</label><br>
        <select id="customerSelect" name="customerId">
          <option value="">-- Välj en kund --</option>
        </select>

        <br><br>
        <input type="button" name="submitBtn" value="Sök" id="FindBtn">
        <input type="button" name="submitBtn" value="Skapa ny kund" id="AddBtn">
      </div>
    </section>

  </div>

 <footer class="bottom-footer">
  <div class="footer-content">
    <div>
      © 2025 GarbageCollectors | Adminsystem v1.0
    </div>
    <div>
      Kontakt: <a href="mailto:support@garbagecollectors.se">support@garbagecollectors.se</a>
    </div>
  </div>
</footer>

</body>
</html>