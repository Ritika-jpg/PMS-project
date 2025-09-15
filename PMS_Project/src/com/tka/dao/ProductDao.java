package com.tka.dao;

import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Product;

public class ProductDao {
	public List<Product>getAllProducts(){
		List<Product>list=new ArrayList<>();
		
		list.add(new Product(101,"Laptop","Electronics",10,40000));
		list.add(new Product(102,"TV","Electronics",20,20000));
		list.add(new Product(103,"Mouse","Electronics",50,600));
		list.add(new Product(104,"Tshirt","Clothing",8,500));
		list.add(new Product(105,"jeans","Clothing",5,2000));
		list.add(new Product(106,"chair","furniture",4,1000));
		list.add(new Product(107,"Bangles","Jewelly",10,500));
		list.add(new Product(108,"earrings","jewelly",7,200));
		
		

		
		return list;
	}
	 // Get products by max price (<= 2000)
	public List<Product>getProductByPriceCategory(int maxPrice){
		List<Product>all = getAllProducts();
		List<Product>filtered = new ArrayList<>();
		
		for(Product p:all) {
			if(p.getprice()<=maxPrice) {
				filtered.add(p);
			}
		}
		return filtered;
	}
//	Get products by exact exact price
	public List<Product>getProductByExactPrice(int price){
		List<Product> all =getAllProducts();
		List<Product>filtered =new ArrayList<>();
		
		for(Product p:all) {
			if(p.getprice()==price) {
				filtered.add(p);
			}
		}
		return filtered;
	}
//	filter productsby name starting letter
	public List<Product>getProductsStartingWith(String prefix){
		List<Product>all=getAllProducts();
		List<Product>filtered=new ArrayList<>();
		
		for(Product p: all) {
			if(p.getName().toLowerCase().startsWith(prefix.toLowerCase())) {
				filtered.add(p);
			}
		}
		return filtered;
	}
	
//	filter productsby name containing letter
	public List<Product>getProductscontainingletter(String prefix){
		List<Product>all=getAllProducts();
		List<Product>filtered=new ArrayList<>();
		
		for(Product p: all) {
			if(p.getName().toLowerCase().contains(prefix.toLowerCase())) {
				filtered.add(p);
			}
		}
		return filtered;
	}
	
//	filter productsby cost
	public List<Product>getCostliestProducts(){
		List<Product>all=getAllProducts();
		List<Product>filtered=new ArrayList<>();
		
		
		if(all.isEmpty()) return filtered;
//		max price
		int maxPrice = 0;
		for(Product p:all) {
			if(p.getprice()>maxPrice) {
				maxPrice=p.getprice();
			}
			}
//		getting max value product
		for(Product p: all) {
			if(p.getprice()==maxPrice) {
				filtered.add(p);
			}
		}
		return filtered;
		}
	
///	filter productsby cost
	public List<Product>getCheapestProducts(){
		List<Product>all=getAllProducts();
		List<Product>filtered=new ArrayList<>();
		
		
		if(all.isEmpty()) return filtered;
//		min price
		int minPrice = 0;
		for(Product p:all) {
			if(p.getprice()>minPrice) {
				minPrice=p.getprice();
			}
			}
//		getting max value product
		for(Product p: all) {
			if(p.getprice()==minPrice) {
				filtered.add(p);
			}
		}
		return filtered;
		}
//	product greater than price
	public List<Product> getProductsGreaterThan(int priceLimit) {
	    List<Product> all = getAllProducts();
	    List<Product> result = new ArrayList<>();

	    for (Product p : all) {
	        if (p.getprice() > priceLimit) {
	            result.add(p);
	        }
	    }
	    return result;
	}
//   avg
	public double getAveragePrice() {
	    List<Product> all = getAllProducts();
	    if (all.isEmpty()) return 0;

	    int sum = 0;
	    for (Product p : all) {
	        sum += p.getprice();
	    }

	    return (double) sum / all.size();
	}


}
