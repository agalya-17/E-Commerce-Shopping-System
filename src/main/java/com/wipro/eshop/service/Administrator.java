package com.wipro.eshop.service;

import java.util.Date;
import java.util.*;

import org.eclipse.jdt.core.compiler.InvalidInputException;

import com.wipro.eshop.bean.EShopBean;
import com.wipro.eshop.dao.EShopDAO;

public class Administrator {
	EShopDAO eb=new EShopDAO();
	public String  addRecord(EShopBean  bean) throws InvalidInputException {
	
		if(bean.getCustomerName()!=null&&bean.getOrderDate()!=null) {
			if(bean.getCustomerName().length()>2) {
				if(bean.getQuantity()>=1 && bean.getPrice()>=0) {
					if(!(eb.recordExists(bean.getCustomerName(),bean.getOrderDate()))){
						return eb.createRecord(bean);
				}
					return  "ALREADY EXISTS";
							
				}
				
				return "INVALID ORDER DETAILS";
				
			}	

			return  "INVALID CUSTOMER NAME";
			}
		throw  new InvalidInputException();
		
	}
	
	
	public EShopBean viewRecord(String  customerName, Date orderDate) {
		
	    return eb.fetchRecord(customerName, orderDate);
		
	}
	
	public List<EShopBean>  viewAllRecords(){
		return eb.fetchAllRecords();
	}
			
	
	
}
