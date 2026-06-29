<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Search Order</title>
</head>
<body>
    <h2>Search Order Record</h2>
    <form action="MainServlet" method="post">
       
        <input type="hidden" name="operation" value="viewRecord">
        
        Customer Name:
        <input type="text" name="name" required><br><br>
        
        Order Date:
        <input type="date" name="date" required><br><br>
        
        <button type="submit">View Order</button><br><br>
        <a href="menu.html">Back to Menu</a>
    </form>
</body>
</html>
