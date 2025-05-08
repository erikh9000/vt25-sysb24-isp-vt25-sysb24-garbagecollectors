<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
  <h2>KundInfo – ID: <span id="displayCustomerId">123</span></h2>

  <div id="formContainer">
    <label for="name">Namn:</label>
    <input type="text" id="name" value="Anna Andersson">

    <label for="phone">Telefonnummer:</label>
    <input type="tel" id="phone" value="0701234567">

    <label for="salary">Lön:</label>
    <input type="number" id="salary" value="34000">

    <label for="age">Ålder:</label>
    <input type="text" id="age" disabled class="readonly" value="34">

    <label for="debt">Aktuell skuld (kr):</label>
    <input type="text" id="debt" disabled class="readonly" value="12500">

    <label for="monthsLeft">Månader kvar:</label>
    <input type="text" id="monthsLeft" disabled class="readonly" value="6">

    <div class="button-group">
      <button type="button" id="deleteBtn">Ta bort kund</button>
      <button type="button" id="updateBtn">Uppdatera</button>
    </div>
  </div>
</body>
</html>