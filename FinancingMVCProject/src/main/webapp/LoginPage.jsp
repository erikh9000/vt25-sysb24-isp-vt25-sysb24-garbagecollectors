<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sign in</title>
<link rel="stylesheet" type="text/css" href="css/login-style.css">
</head>
<body>
<!-- Header navigation bar -->
<header>
     <ul>
         <li><a href="index.jsp">Home</a></li>
         <li><a id="selectednav" href="LoginPage.jsp">Payments</a></li>
         <li><a href="FinancingMVCProject/MainServlet?operation=addcustomer">Contact</a></li>
         <li><a href="FinancingMVCProject/MainServlet?operation=updatecustomer">About</a></li>
     </ul>
</header>
<div id="container">
    <h1>Sign in</h1>
    <form action="FinancingMVCProject/MainServlet" method="post">
        <label for="username">Customer Number</label>
        <input type="text" id="username" name="username" id="username">
        <input type="submit" value="Submit" id="submit">
        <input name="operation" value="searchcustomer" type="hidden">
    </form>
</div>
</body>
</html>