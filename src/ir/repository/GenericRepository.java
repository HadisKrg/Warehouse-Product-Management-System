package ir.repository;

import ir.exception.EntityNotFoundException;
import ir.model.BaseModel;

import java.util.List;
import java.util.Optional;

public interface GenericRepository <T extends BaseModel<ID>,ID>{
    ID save(T t);
    Optional<T> findById(ID id) throws EntityNotFoundException;
    List<T> findAll();
    void update(T t) throws EntityNotFoundException;
    void delete(ID id) throws EntityNotFoundException;
}
