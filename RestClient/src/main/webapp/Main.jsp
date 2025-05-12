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
    <h1>Admin Group</h1>
  </header>

  <div class="main-container">
    
    <aside class="sidebar">
      <a href="Main.jsp" class="home-link">🏠 Start</a>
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
    ©GarbageCollectors
  </footer>

</body>
</html>