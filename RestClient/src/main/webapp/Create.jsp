<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Lägg till ny Kund</title>
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="JavaScript/client.js"></script>
  <link rel="stylesheet" href="css/style.css"> 
</head>
<body>
  <div id="formContainer">
    <h2>Skapa ny kund</h2>

  <label for="name" id="label-name">Namn: <span class="required">*</span></label>
<input type="text" id="name" name="name" placeholder="För- och efternamn">

    <label for="phone">Telefonnummer:</label>
    <input type="tel" id="phone" name="phone" placeholder="0701234567">

<label for="age" id="label-age">Ålder: <span class="required">*</span></label>
<select id="age" name="age">
  <option value="">Välj ålder</option>
</select>

    <label for="salary">Lön:</label>
    <input type="number" id="salary" name="salary" placeholder="Ex: 35000" min="0">
    

    <button type="button" id="createBtn">Skapa kund</button>
  </div>
</body>
</html>