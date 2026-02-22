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

        while (true) {
            System.out.println("\n===== Order Management =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. View By ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Place Order");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    scanner.nextLine();
                    Product product = new Product();
                    System.out.print("Enter Product Name: ");
                    product.setProdName(scanner.nextLine());
                    System.out.print("Enter Product Description: ");
                    product.setProdDesc(scanner.nextLine());
                    System.out.print("Enter Product Price: ");
                    product.setPrice(scanner.nextDouble());
                    System.out.print("Enter Initial Stock Quantity: ");
                    product.setStock(scanner.nextInt());
                    productDao.addProduct(product);
                    System.out.println("Product added successfully.");
                    break;

                case 2:
                    List<Product> list = productDao.getAllProducts();
                    System.out.println("\nID   Name             Price     Stock");
                    System.out.println("----------------------------------------");
                    list.forEach(prod ->
                        System.out.printf("%-5d%-17s%-9.2f%d%n",
                            prod.getProdId(),
                            prod.getProdName(),
                            prod.getPrice(),
                            prod.getStock())
                    );
                    System.out.println("----------------------------------------");
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    long id = scanner.nextLong();
                    Product prod = productDao.getProductById(id);
                    System.out.println(prod);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    long updateId = scanner.nextLong();
                    System.out.print("Enter New Price: ");
                    double newPrice = scanner.nextDouble();
                    productDao.updateProduct(updateId, newPrice);
                    System.out.println("Product updated successfully.");
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    long deleteId = scanner.nextLong();
                    productDao.delete(deleteId);
                    System.out.println("Product deleted successfully.");
                    break;

                case 6:
                    System.out.print("Enter Product ID: ");
                    long prodId = scanner.nextLong();
                    System.out.print("Enter Quantity: ");
                    int quantity = scanner.nextInt();
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        break;
                    }
                    ordersDao.placeOrder(prodId, quantity);
                    System.out.println("Order placed successfully.");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}