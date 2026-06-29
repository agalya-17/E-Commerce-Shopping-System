<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>View All Orders</title>
</head>
<body>
   
    <form action="MainServlet" method="post">
      
        <input type="hidden" name="operation" value="viewAllRecords">
       
        <button type="submit">Load All Orders</button><br><br>
        <a href="menu.html">Back to Menu</a>
    </form>
</body>
</html>
