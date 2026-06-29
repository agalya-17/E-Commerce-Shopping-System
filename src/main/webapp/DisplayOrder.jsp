<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Order</title>
</head>
<body>

<%
com.wipro.eshop.bean.EShopBean record =
        (com.wipro.eshop.bean.EShopBean) request.getAttribute("record");

if(record != null){
%>

<h2>Order Details</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>Order ID</th>
        <td><%= record.getOrderId() %></td>
    </tr>

    <tr>
        <th>Customer Name</th>
        <td><%= record.getCustomerName() %></td>
    </tr>

    <tr>
        <th>Product Name</th>
        <td><%= record.getProductName() %></td>
    </tr>

    <tr>
        <th>Order Date</th>
        <td><%= record.getOrderDate() %></td>
    </tr>

    <tr>
        <th>Quantity</th>
        <td><%= record.getQuantity() %></td>
    </tr>

    <tr>
        <th>Price</th>
        <td><%= record.getPrice() %></td>
    </tr>

    <tr>
        <th>Remarks</th>
        <td><%= record.getRemarks() %></td>
    </tr>
</table>

<%
}
else{
%>

<h3>No matching records found!</h3>

<%
}
%>

<br><br>

<a href="menu.html">Back to Menu</a>

</body>
</html>