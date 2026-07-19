package ir.service;

import ir.exception.EntityNotFoundException;
import ir.exception.InvalidDataException;
import ir.model.Product;
import ir.repository.ProductRepositoryImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProductService implements GenericService<Product,Long> {
    ProductRepositoryImpl productRepository=new ProductRepositoryImpl();

    private void validateProduct(Product product){
        if (product.getName() == null || product.getName().isBlank())
            throw new InvalidDataException("Product name can not be empty or null");
        if (product.getPrice().compareTo(BigDecimal.ZERO) < 0)
            throw new InvalidDataException("product price must be positive");
        if (product.getQuantity() <0 )
            throw new InvalidDataException("Product quantity can not be negative");
    }
    @Override
    public void save(Product product) {
        try {
            validateProduct(product);
            Long id = productRepository.save(product);
            product.setId(id);
            System.out.println("Product added successfully");
        } catch (InvalidDataException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        Optional<Product> optional=Optional.empty();
        try {
            optional=productRepository.findById(id);
        }catch (EntityNotFoundException e){
            System.out.println("Product whit id:" +id + "not found");
        }
        return optional;
    }

    @Override
    public List<Product> findAll() {
            return productRepository.findAll();
    }

    @Override
    public void update(Product product) {
        try {
            validateProduct(product);
            productRepository.update(product);
            System.out.println("Product updated successfully");
        }catch (EntityNotFoundException e){
            System.out.println("Product whit id:" +product.getId() + "not found");
        }catch (InvalidDataException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        try {
            productRepository.delete(id);
            System.out.println("Product deleted successfully");
        }catch (EntityNotFoundException e){
            System.out.println("Product whit id:" +id + "not found");
        }
    }
}
