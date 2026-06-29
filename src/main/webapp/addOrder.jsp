<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet"  method="post">
<input type="hidden" name="operation" value="newRecord">
Customer Name:
<input type="text" name="name"><br><br>
Product Name:
<input type="text" name="product"><br><br>
Order Date:
<input type="date" name="date"><br><br>
Quantity:
<input type="number" name="qty"><br><br>
Price:
<input type="number" name="price"><br><br>
Remarks:
<input type="text" name="remark"><br><br>
<button type="submit" name="newRecord">Add Record</button><br><br>
<a href="menu.html">Back to Menu</a>
</form>

</body>
</html>