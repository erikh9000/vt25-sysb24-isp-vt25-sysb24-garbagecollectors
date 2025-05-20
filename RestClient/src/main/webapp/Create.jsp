<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Skapa ny kund</title>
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
        <h2>Skapa ny kund</h2>

        <label for="name">Namn: <span class="required">*</span></label>
        <input type="text" id="name" name="name" placeholder="För- och efternamn">

        <label for="phone">Telefonnummer:</label>
        <input type="tel" id="phone" name="phone" placeholder="0701234567">

        <label for="age">Ålder: <span class="required">*</span></label>
        <select id="age" name="age">
          <option value="">Välj ålder</option>
        </select>

        <label for="salary">Lön ($):</label>
        <input type="number" id="salary" name="salary" placeholder="Ex: 35000" min="0">

        <button type="button" id="createBtn">Skapa kund</button>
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