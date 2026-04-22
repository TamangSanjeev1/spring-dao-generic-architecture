package spring.generic.architecture.service.generic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import spring.generic.architecture.dao.generic.IGenericCrudRepository;

import java.io.Serializable;
import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Generic service implementation which provides the logic for all generic services and CRUD functionalities.
 */
public class GenericBaseService<T, ID extends Serializable> implements IGenericBaseService<T, ID> {
    @PersistenceContext
    protected EntityManager entityManager;
    private IGenericCrudRepository<T, ID> repository;

    public GenericBaseService(IGenericCrudRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public T findById(ID id) {
        return this.repository.findById(id);
    }

    @Override
    public List<T> findAll() {
        return (List<T>) this.repository.findAll();
    }

    @Override
    public void delete(T entity) {
        this.repository.delete(entity);
    }

    @Override
    public void deleteById(ID id) {
        this.repository.deleteById(id);
    }

    @Override
    public T save(T entity) {
        return this.repository.save(entity);
    }

    @Override
    public T safeDeleteById(ID id) {
        return this.repository.safeDeleteById(id);
    }

    @Override
    public Page<T> findAll(Pageable pageable) {
        return this.repository.findAll(pageable);
    }

    @Override
    public Long count() {
        return this.repository.count();
    }

    @Override
    public List<T> saveAll(List<T> entities, int batchSize) {
        return this.repository.saveAll(entities, batchSize);
    }

    @Override
    public Page<T> searchWithPagination(Pageable pageable, String searchTerm) {
        return this.repository.searchWithPagination(pageable, searchTerm);
    }

    @Override
    public Long searchCount(String searchTerm) {
        return this.repository.searchCount(searchTerm);
    }
}
