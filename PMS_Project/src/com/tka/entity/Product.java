package com.tka.entity;

public class Product {
	private int pid;
	private String pname;
	private String cat;
	private int qty;
	private int price;
	
	public Product(){}
	
	public Product(int pid, String pname,String cat,int qty,int price){
		this.pid=pid;
		this.pname=pname;
		this.cat=cat;
		this.qty=qty;
		this.price=price;	
	}
	
	 public int getId() {
	        return pid;
	    }
	    public void setId(int pid) {
	        this.pid = pid;
	    }
	
	    public String getName() {
	        return pname;
	    }
	    public void setName(String pname) {
	        this.pname = pname;
	    }
	    
	    public String getCat() {
	        return cat;
	    }
	    public void setCat(String cat) {
	        this.cat = cat;
	    }
	    
	    public int getQTY() {
	        return qty;
	    }
	    public void setQTY(int qty) {
	        this.qty = qty;
	    }
	    
	    public int getprice() {
	        return price;
	    }
	    public void setprice(int price) {
	        this.price = price;
	    }
	    
	    @Override
	    public String toString() {
	        return "Product [pid=" + pid + 
	               ", name=" + pname + 
	               ", cat=" + cat + 
	               ", qty=" + qty + 
	                ", price=" + price + "]";
	
	
	    }
	    }
