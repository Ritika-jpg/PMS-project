package com.tka.controller;

import java.util.List;

import com.tka.entity.Product;
import com.tka.service.ProductService;

public class ProductController {

	private static final String PriceLimit = null;
	private static Product[] startsWithM;

	public static void main(String[] args) {
		ProductService service = new ProductService();
		
	
		
		List<Product> allproducts=service.getAllProducts();
		
		System.out.println(" Products:");
        for (Product p : allproducts) {
            System.out.println(p);
        }
		System.out.println();
		
//        Get products by price category
        int priceCategory=2000;
        List<Product>chotuList = service.getProductsByPriceCategory(priceCategory);
        System.out.println("Chotu List(Products<= "+priceCategory+"):");
        for(Product p:chotuList) {
        	System.out.println(p);
        }
        System.out.println();
        
//        products by exact price
        int searchPrice = 2000;
        	List<Product>exactPriceProducts = service.getProductsByExactPrice(searchPrice);
        	System.out.println("Products with exact price: "+searchPrice+" :");
        	for(Product p:exactPriceProducts) {
        		System.out.println(p);
        	}
        	System.out.println();

//        	Products starting with "M"
        	String prefix="M";
        	List<Product>startWithM = service.getProductsStartingWith(prefix);
        	System.out.println("Products starting with "+prefix +" :");
        	if(startWithM !=null && !startWithM.isEmpty()) {
        	    for(Product p:startWithM) {
        		    System.out.println(p);
        	    }
        	}else {
        		System.out.println("No products found starting with "+prefix);
        	}
        	System.out.println();
//        	  product containing letter "a"
              String prefix1 = "a";
              	List<Product>containingletter = service.getProductscontainingletter(prefix1);
              	System.out.println("Products with containing letter: "+prefix1+" :");
              	for(Product p:containingletter) {
              		System.out.println(p);
              	}
              	System.out.println();
              	
//              	 product costlier
               List<Product>costliestProducts = service.getCostliestProducts();
               
               System.out.println("Costliest Product(s):");
               if(costliestProducts !=null && !costliestProducts.isEmpty()) {
            	   for(Product p: costliestProducts) {
            	   System.out.println(p);
                    }
	           }else {
	        	   System.out.println("No products found!");
	           }
               
//        	 product cheap
         List<Product>cheapestProducts = service.getCheapestProducts();
         
         System.out.println("Cheapest Product(s):");
         if(cheapestProducts !=null && !cheapestProducts.isEmpty()) {
      	   for(Product p: cheapestProducts) {
      	   System.out.println(p);
              }
         }else {
      	   System.out.println("No products found!");
         }
         System.out.println();
         
//   	  product greater than price

       int priceLimit = 10000;
       List<Product> greaterProducts = service.getProductsGreaterThan(priceLimit);
       	System.out.println("Products with greater than : "+PriceLimit+" :");
       	if(greaterProducts !=null && !greaterProducts.isEmpty()) {
          	for(Product p:greaterProducts) {
       		    System.out.println(p);
          	}
       	}else {
       		System.out.println("No Products found greater than "+priceLimit);
       	}
       	System.out.println();
       	
     // 2Average price 
       	double avgPrice = service.getAveragePrice();
       	System.out.println("Average Price of all products: " + avgPrice);
        	
	}

}
