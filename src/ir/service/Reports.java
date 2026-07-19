package ir.service;

import ir.model.Product;
import ir.repository.ProductRepositoryImpl;

import java.util.Comparator;

public class Reports {
    ProductRepositoryImpl productRepository=new ProductRepositoryImpl();

    public void showReports(){
        System.out.println("Total number of products:");
       Long total= productRepository.findAll().
                stream().
                count();
        System.out.println(total);

        System.out.println("Average product price:");
       double avg= productRepository.findAll().
                stream().
                mapToDouble(product -> product.getPrice().doubleValue()).
                average().
                orElse(0);
        System.out.println(avg);

        System.out.println("Most expensive product:");
        System.out.println(productRepository.findAll().
                stream().
                max(Comparator.comparing(Product::getPrice)).orElse(null));
    }
}
