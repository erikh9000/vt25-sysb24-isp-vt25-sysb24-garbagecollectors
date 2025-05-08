<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
  <div id="formContainer">
    <h2>Uppdatering av kunddata</h2>

    <label for="customerSelect">Välj kund-ID:</label><br>
    <select id="customerSelect" name="customerId">
      <option value="">-- Välj en kund --</option>
      <option value="1">1</option>
      <option value="2">2</option>
      <option value="3">3</option>
      <!-- Fylls dynamiskt med Java/JSP eller REST senare -->
    </select>

    <br><br>
    <input type="button" name="submitBtn" value="Sök" id="FindBtn">
    <input type="button" name="submitBtn" value="Skapa ny kund" id="AddBtn">
  </div>
</body>
</html>