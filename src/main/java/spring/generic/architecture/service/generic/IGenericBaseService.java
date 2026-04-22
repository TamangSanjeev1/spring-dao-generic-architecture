package spring.generic.architecture.service.generic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;


/**
 * Developer: Sanjeev Tamang
 * Generic service which provides the logic for all generic services and CRUD functionalities.
 */
public interface IGenericBaseService<T, ID extends Serializable> {

    T findById(ID id);

    List<T> findAll();

    void delete(T entity);

    void deleteById(ID id);

    T save(T entity);

    T safeDeleteById(ID id);

    Page<T> findAll(Pageable pageable);

    Page<T> searchWithPagination(Pageable pageable, String searchTerm);

    Long count();

    List<T> saveAll(List<T> entities, int batchSize);

    Long searchCount(String searchTerm);
}
