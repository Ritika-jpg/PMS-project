package com.tka.service;

import java.util.List;

import com.tka.dao.ProductDao;
import com.tka.entity.Product;

public class ProductService {
	private ProductDao dao = new ProductDao();


	public List<Product> getAllProducts() {
//		list<Product>chotu_list=service.getproductbypricecategory(cat);
		
		return dao.getAllProducts();
	}
	public List<Product>getProductsByPriceCategory(int maxPrice){
		return dao.getProductByPriceCategory(maxPrice);
	}
	public List<Product>getProductsByExactPrice(int price){
		return dao.getProductByExactPrice(price);
	}
	public List<Product>getProductsStartingWith(String prefix){
		return dao.getProductsStartingWith(prefix);
	}
	public List<Product>getProductscontainingletter(String prefix){
		return dao.getProductscontainingletter(prefix);
	}
	public List<Product>getCostliestProducts(){
		return dao.getCostliestProducts();
	}
	public List<Product>getCheapestProducts(){
		return dao.getCheapestProducts();
	}
	public List<Product> getProductsGreaterThan(int priceLimit) {
	    return dao.getProductsGreaterThan(priceLimit);
	}

	public double getAveragePrice() {
	    return dao.getAveragePrice();
	}

}


