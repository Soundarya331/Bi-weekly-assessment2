package com.training.ordermanagement;

import java.util.List;
import java.util.Scanner;

import com.training.ordermanagement.dao.OrdersDAO;
import com.training.ordermanagement.dao.ProductDAO;
import com.training.ordermanagement.entity.Product;

public class DriverClass {
	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		
		ProductDAO productDao = new ProductDAO();
		OrdersDAO ordersDao = new OrdersDAO();

		while(true) {
			
			 System.out.println("1. Add Product");
	            System.out.println("2. View All Products");
	            System.out.println("3. View By ID");
	            System.out.println("4. Update Product");
	            System.out.println("5. Delete Product");
	            System.out.println("6. Place Order");
	            System.out.println("7. Exit");

	            
	            int choice = scanner.nextInt();
	            
	            switch(choice) {
	            case 1:
	            	scanner.nextLine();
	            	Product product = new Product();
	            	System.out.print("Enter Product Name : ");
	            	String name = scanner.nextLine();
	            	product.setProdName(name);
	            	System.out.print("Enter Product description : ");
	            	String description = scanner.nextLine();
	            	product.setProdDesc(description);
	            	System.out.print("Enter Product Price : ");
	            	double price = scanner.nextDouble();
	            	product.setPrice(price);

	                System.out.print("Enter Initial Stock Quantity : ");
	                int stock = scanner.nextInt();
	                product.setStock(stock);
	            	productDao.addProduct(product);
	            	
	            	break;
	            	
	            case 2:
	                List<Product> list = productDao.getAllProducts();
	                list.forEach(prod -> 
	                    System.out.println(prod.getProdId() + " " 
	                    + prod.getProdName() + " " 
	                    + prod.getPrice()
	                    + prod.getStock()));
	                break;	
	                
	                
	            case 3:
	                System.out.println("Enter ID:");
	                long id = scanner.nextLong();
	                Product prod =  productDao.getProductById(id);
	                System.out.println(prod);
	                break;
	                
	            case 4:
	                System.out.println("Enter ID:");
	                long updateId = scanner.nextLong();
	                System.out.println("Enter New Price:");
	                double newPrice = scanner.nextDouble();
	                productDao.updateProduct(updateId, newPrice);
	                break;    
	                
	            case 5:
	                System.out.println("Enter ID:");
	                long deleteId = scanner.nextLong();
	                productDao.delete(deleteId);
	                break;

	            case 6:
	                System.out.println("Enter Product ID:");
	                long prodId = scanner.nextLong();

	                System.out.println("Enter Quantity:");
	                int quantity = scanner.nextInt();

	                if (quantity <= 0) {
	                    System.out.println("Quantity must be greater than 0.");
	                    break;
	                }

	                ordersDao.placeOrder(prodId, quantity);
	                break;
	                
	            case 7:
	                System.exit(0);  
	            }
	            
	            
	            
	            
		}
	}

}
