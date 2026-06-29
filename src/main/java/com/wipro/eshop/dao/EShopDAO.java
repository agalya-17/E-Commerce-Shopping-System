package com.wipro.eshop.dao;
import java.util.*;
import java.util.Date;
import java.text.*;
import com.wipro.eshop.bean.EShopBean;
import com.wipro.eshop.util.DBUtil;
import java.sql.*;

public class EShopDAO {
	
	int row=0;
	public String createRecord(EShopBean bean) {
		Connection con = null;
		PreparedStatement ps = null;
		
		try {
			
			String generatedId = generateOrderID(bean.getCustomerName(), bean.getOrderDate());
			bean.setOrderId(generatedId);
			
			con=DBUtil.getDBConnection();
			ps=con.prepareStatement("INSERT INTO ESHOP_TB VALUES(?,?,?,?,?,?,?)");
			ps.setString(1,bean.getOrderId());
			ps.setString(2,bean.getCustomerName());
			ps.setString(3,bean.getProductName());
			ps.setDate(4,new java.sql.Date(bean.getOrderDate().getTime()));
			ps.setInt(5,bean.getQuantity());
			ps.setDouble(6,bean.getPrice());
			ps.setString(7,bean.getRemarks());
			row=ps.executeUpdate();
			
			
			if(row==1) {
				return generatedId;
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return "FAIL";
	}
	
	public EShopBean fetchRecord(String customerName, Date orderDate) {

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        con = DBUtil.getDBConnection();

	        ps = con.prepareStatement(
	            "SELECT * FROM ESHOP_TB WHERE CUSTOMERNAME=? AND ORDER_DATE=?"
	        );

	        ps.setString(1, customerName);
	        ps.setDate(2, new java.sql.Date(orderDate.getTime()));

	        rs = ps.executeQuery();

	        if(rs.next()) {

	            System.out.println("Record Found");

	            EShopBean bean = new EShopBean();

	            bean.setOrderId(rs.getString(1));
	            bean.setCustomerName(rs.getString(2));
	            bean.setProductName(rs.getString(3));
	            bean.setOrderDate(rs.getDate(4));
	            bean.setQuantity(rs.getInt(5));
	            bean.setPrice(rs.getDouble(6));
	            bean.setRemarks(rs.getString(7));

	            return bean;
	        }
	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return null;
	}
		

	public String generateOrderID(String CustomerName,Date orderDate) {
		String temp="";
		String seq="";
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs=null;
		try {
			con=DBUtil.getDBConnection();
			ps=con.prepareStatement("SELECT ESHOP_SEQ.NEXTVAL FROM DUAL");
			rs=ps.executeQuery();
			if(rs.next())
				seq=rs.getString(1);
			DateFormat df=new SimpleDateFormat("yyyyMMdd"); 
			temp = df.format(orderDate);
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return temp+(CustomerName.substring(0,2).toUpperCase())+seq;
	}
	
	public boolean recordExists(String customerName, Date orderDate) {
		EShopBean _eshopbean=fetchRecord(customerName,orderDate);
		if(_eshopbean!=null)
			return true;
		return false;
	}

	public List<EShopBean>fetchAllRecords(){
		List<EShopBean> beanList=new ArrayList<EShopBean>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			con=DBUtil.getDBConnection();
			ps=con.prepareStatement("SELECT * FROM ESHOP_TB");
			rs=ps.executeQuery();
			while(rs.next()) {
				EShopBean _eshopbean=new EShopBean();
				_eshopbean.setOrderId(rs.getString(1));
				_eshopbean.setCustomerName(rs.getString(2));
				_eshopbean.setProductName(rs.getString(3));
				_eshopbean.setOrderDate(rs.getDate(4));
				_eshopbean.setQuantity(rs.getInt(5));
				_eshopbean.setPrice(rs.getDouble(6));
				_eshopbean.setRemarks(rs.getString(7));
			
				beanList.add(_eshopbean);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return beanList;
	}
}
