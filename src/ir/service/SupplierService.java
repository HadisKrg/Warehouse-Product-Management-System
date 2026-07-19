package ir.service;

import ir.exception.EntityNotFoundException;
import ir.exception.InvalidDataException;
import ir.model.Supplier;
import ir.repository.SupplierRepositoryImpl;

import java.util.List;
import java.util.Optional;

public class SupplierService implements GenericService<Supplier,Long>{
    SupplierRepositoryImpl supplierRepository=new SupplierRepositoryImpl();
    private void supplierValidation(Supplier supplier){
        if (supplier.getCompanyName() == null || supplier.getCompanyName().isBlank())
        throw new InvalidDataException("Compony name can not be null or empty");
        if (supplier.getPhone().isBlank())
            throw new InvalidDataException("Phone can not be empty");
    }
    @Override
    public void save(Supplier supplier) {
        try {
            supplierValidation(supplier);
            supplierRepository.save(supplier);
            System.out.println("Supplier added successfully");
        }catch (InvalidDataException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Optional<Supplier> findById(Long id){
        Optional<Supplier> optional=Optional.empty();
        try {
            return optional=supplierRepository.findById(id);
        }catch (EntityNotFoundException e){
            System.out.println("Supplier whit id:" +id + "not found");
        }
        return optional;
    }

    @Override
    public List<Supplier> findAll() {
        return supplierRepository.findAll();
    }

    @Override
    public void update(Supplier supplier) {
        try {
            supplierValidation(supplier);
            supplierRepository.update(supplier);
            System.out.println("Supplier updated successfully");
        }catch (InvalidDataException e){
            System.out.println(e.getMessage());
        }catch (EntityNotFoundException e){
            System.out.println("Supplier whit id:" +supplier.getId() + "not found");
        }
    }

    @Override
    public void delete(Long id) {
        try {
            supplierRepository.delete(id);
            System.out.println("Supplier deleted successfully");
        }catch (EntityNotFoundException e){
            System.out.println("Supplier whit id:" + id + "not found");
        }
    }
}
