<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Kunddetaljer</title>
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="JavaScript/client.js"></script>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>

  <header class="top-header">
    <h1>Välkommen till MyClient</h1>
  </header>

  <div class="main-container">
    
    <aside class="sidebar">
      <a href="Main.jsp" class="home-link">🏠 Start</a>
    </aside>

    <section class="content">
      <div id="formContainer">
        <h2>KundInfo – ID: <span id="displayCustomerId"></span></h2>

        <label for="name">Namn:</label>
        <input type="text" id="name">

        <label for="phone">Telefonnummer:</label>
        <input type="tel" id="phone">

        <label for="salary">Lön:</label>
        <input type="number" id="salary">

        <label for="age">Ålder:</label>
        <input type="text" id="age">

        <label for="debt">Aktuell skuld (kr):</label>
        <input type="text" id="debt" disabled class="readonly">

        <input type="hidden" id="custId" />

        <div class="button-group">
          <button type="button" id="deleteBtn">Ta bort kund</button>
          <button type="button" id="updateBtn">Uppdatera</button>
        </div>
      </div>
    </section>

  </div>

  <footer class="bottom-footer">
    ©GarbageCollectors
  </footer>

</body>
</html>