package com.cart;
import java.util.*;

public class Demo {
	public static void main(String[] args) {
		Cart cartObj = new Cart();
		
		Product productObj1 = new Product(1,"Shoe",1000);
		Product ProductObj2 = new Product(2,"Shirt",3033); 
		Product ProductObj3 = new Product(3,"Pant",500);
		
		cartObj.addProduct(productObj1); 
		cartObj.addProduct(ProductObj2);
		cartObj.addProduct(ProductObj3);
		cartObj.addProduct(ProductObj3);
		
		System.out.println("Items in cart : " + cartObj.showItems());
		System.out.println("Total amount in cart is : " + cartObj.totalAmount());
		Map<Product,Integer> map = cartObj.showItems();
		for(Product product : map.keySet()) {
			System.out.println(product.productName+map.get(product)); 
		}
	}
	
	
}
