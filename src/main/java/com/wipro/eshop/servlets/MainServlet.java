package com.wipro.eshop.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;

import com.wipro.eshop.bean.EShopBean;
import com.wipro.eshop.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    Administrator ad = new Administrator();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher rd;
        String operation = request.getParameter("operation");
        
        if (operation != null) {
            if (operation.equalsIgnoreCase("newRecord")) {
                String result = addRecord(request);
                
                
                if (result.equalsIgnoreCase("FAIL") || 
                    result.equalsIgnoreCase("INVALID CUSTOMER NAME") || 
                    result.equalsIgnoreCase("INVALID ORDER DETAILS") || 
                    result.equalsIgnoreCase("ALREADY EXISTS")) {
                 
                    request.setAttribute("errorMessage", result);
                    rd = request.getRequestDispatcher("error.html");
                    rd.forward(request, response);
                } else {
                    rd = request.getRequestDispatcher("success.html");
                    rd.forward(request, response);
                }
            } 
            else if (operation.equalsIgnoreCase("viewRecord")) { 
                EShopBean result = viewRecord(request);
                if (result != null) {
                    request.setAttribute("record", result);
                    rd = request.getRequestDispatcher("DisplayOrder.jsp");
                    rd.forward(request, response);
                } else {
                    rd = request.getRequestDispatcher("DisplayOrder.jsp");
                    rd.forward(request, response);
                }
            } 
            else if (operation.equalsIgnoreCase("viewAllRecords")) { 
                List<EShopBean> list = viewAllRecords(request); 
                request.setAttribute("allRecords", list);
                rd = request.getRequestDispatcher("displayAllOrders.jsp"); 
                rd.forward(request, response);
            }
        }
    }

    public String addRecord(HttpServletRequest request) {
        try {
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd"); 
            EShopBean _eshopbean = new EShopBean();
            _eshopbean.setCustomerName(request.getParameter("name"));
            
            String date = request.getParameter("date"); 
            if (date != null && !date.trim().isEmpty()) {
                Date orderDate = df.parse(date);
                _eshopbean.setOrderDate(orderDate);
            }
            
            _eshopbean.setPrice(Double.parseDouble(request.getParameter("price")));
            _eshopbean.setProductName(request.getParameter("product")); 
            _eshopbean.setQuantity(Integer.parseInt(request.getParameter("qty")));
            _eshopbean.setRemarks(request.getParameter("remark"));
            
            return ad.addRecord(_eshopbean);
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
    
    public EShopBean viewRecord(HttpServletRequest request) {
        try {
            String name = request.getParameter("name");
            String date = request.getParameter("date");
            DateFormat df = new SimpleDateFormat("yyyy-MM-dd"); 
            Date orderDate = df.parse(date);
            return ad.viewRecord(name, orderDate);
        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public List<EShopBean> viewAllRecords(HttpServletRequest request) {
        return ad.viewAllRecords();
    }
}
