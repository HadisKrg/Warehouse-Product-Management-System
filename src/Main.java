import ir.model.Product;
import ir.model.Supplier;
import ir.service.Reports;
import ir.service.ProductService;
import ir.service.SupplierService;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        ProductService productService=new ProductService();
        SupplierService supplierService=new SupplierService();

        while (true){
            System.out.println("1. Add Product \n" +
                    "2. Show All Products \n" +
                    "3. Update Product \n" +
                    "4. Delete Product \n" +
                    "5. Add Supplier \n" +
                    "6. Show All Suppliers \n" +
                    "7. Update Supplier \n" +
                    "8. Delete Supplier \n" +
                    "9. Reports \n" +
                    "10. Thread Simulation \n" +
                    "11. Exit ");
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number");
                scanner.nextLine();
                continue;
            }
            switch (choice){
                case 1:{
                    System.out.println("Name:");
                    String name=scanner.nextLine();
                    System.out.println("Price:");
                    BigDecimal price=scanner.nextBigDecimal();
                    System.out.println("Quantity:");
                    int quantity=scanner.nextInt();
                    Product product=new Product(name,price,quantity);
                    productService.save(product);
                    break;
                }
                case 2:{
                    System.out.println(productService.findAll());
                    break;
                }
                case 3:{
                    System.out.println("Id:");
                    Long id=scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Name:");
                    String name=scanner.nextLine();
                    System.out.println("Price:");
                    BigDecimal price=scanner.nextBigDecimal();
                    System.out.println("Quantity:");
                    int quantity=scanner.nextInt();
                    Product product=new Product(id,name,price,quantity);
                    productService.update(product);
                    break;
                }
                case 4:{
                    System.out.println("Id:");
                    Long id= scanner.nextLong();
                    scanner.nextLine();
                    productService.delete(id);
                    break;
                }
                case 5:{
                    System.out.println("Compony name:");
                    String componyName=scanner.nextLine();
                    System.out.println("Phone number:");
                    String phone=scanner.nextLine();
                    Supplier supplier=new Supplier(componyName,phone);
                    supplierService.save(supplier);
                    break;
                }
                case 6:{
                    System.out.println(supplierService.findAll());
                    break;
                }
                case 7:{
                    System.out.println("Id:");
                    Long id=scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Compony name:");
                    String componyName=scanner.nextLine();
                    System.out.println("Phone number:");
                    String phone=scanner.nextLine();
                    Supplier supplier=new Supplier(id,componyName,phone);
                    supplierService.update(supplier);
                    break;
                }
                case 8:{
                    System.out.println("Id:");
                    Long id=scanner.nextLong();
                    scanner.nextLine();
                    supplierService.delete(id);
                    break;
                }
                case 9:{
                    new Reports().showReports();
                    break;
                }
                case 10:{
                    Runnable employee1 = () -> {
                        try {
                            System.out.println("Employee 1 is registering products...");
                            Thread.sleep(2000);

                            Product product = new Product(
                                    "Keyboard",
                                    new BigDecimal("500"),
                                    10
                            );

                            productService.save(product);

                            System.out.println("Employee 1 finished");
                        } catch (InterruptedException e) {
                            System.out.println(e.getMessage());
                        }
                    };

                    Runnable employee2=() -> {
                        try {
                            System.out.println("Employee 2 is registering products... ");
                            Thread.sleep(1000);

                            Product product = new Product(
                                    "Keyboard",
                                    new BigDecimal("500"),
                                    10
                            );

                            productService.save(product);
                            System.out.println("Employee 2 finished");
                        } catch (InterruptedException e) {
                            System.out.println(e.getMessage());
                        }

                    };

                    Thread thread1=new Thread(employee1);
                    Thread thread2=new Thread(employee2);

                    thread1.start();
                    try {
                        thread1.join();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }

                    thread2.start();
                    try {
                        thread2.join();
                    } catch (InterruptedException e) {
                        System.out.println(e.getMessage());
                    }

                    System.out.println("All products have been registered");
                    break;
                }
                case 11:
                    System.out.println("Exit...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}