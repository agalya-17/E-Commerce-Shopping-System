<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.wipro.eshop.bean.EShopBean" %>
<!DOCTYPE html>
<html>
<head>
    <title>Display All Orders</title>
</head>
<body>
    <%
        List<EShopBean> list = (List<EShopBean>) request.getAttribute("allRecords");
        if (list != null && !list.isEmpty()) {
    %>
            <h1>All Registered Orders</h1>
            <table border="1">
                <tr>
                     <th>Order ID</th>
                    <th>Customer Name</th>
                    <th>Order Date</th>
                    <th>Product</th>
                     <th>Quantity</th>
                    <th>Price</th>
                     <th>Remarks</th>
                </tr>
                <% for(EShopBean bean : list) { %>
                    <tr>
                        <td><%= bean.getOrderId() %></td>
                        <td><%= bean.getCustomerName() %></td>
                        <td><%= bean.getOrderDate() %></td>
                        <td><%= bean.getProductName() %></td>
                        <td><%= bean.getQuantity() %></td>
                
                        <td><%= bean.getPrice() %></td>
                        <td><%= bean.getRemarks() %></td>
                    </tr>
                <% } %>
            </table>
    <% } else { %>
            No records available!
    <% } %>
    <br><br>
    <a href="menu.html">Back to Menu</a>
</body>
</html>
