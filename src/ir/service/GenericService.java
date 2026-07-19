package ir.service;

import ir.exception.EntityNotFoundException;
import ir.model.BaseModel;

import java.util.List;
import java.util.Optional;

public interface GenericService <T extends BaseModel<ID>,ID>{
    void save(T t);
    Optional<T> findById(ID id) throws EntityNotFoundException;
    List<T> findAll();
    void update(T t) ;
    void delete(ID id) ;
}
