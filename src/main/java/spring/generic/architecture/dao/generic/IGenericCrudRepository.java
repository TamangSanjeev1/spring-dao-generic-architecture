package spring.generic.architecture.dao.generic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

/**
 * Created By: Sanjeev Tamang.
 * Generic CRUD Interface.
 */
public interface IGenericCrudRepository<T, ID extends Serializable> {
    /**
     * Saves a given entity. Use the returned instance for further operations as the save operation might have changed the
     * entity instance completely.
     *
     * @param entity
     * @return the saved entity
     */
    <S extends T> S save(S entity);

    <S extends T> S update(S entity);


    /**
     * Retrieves an entity by its id.
     *
     * @param id must not be {@literal null}.
     * @return the entity with the given id or {@literal null} if none found
     * @throws IllegalArgumentException if {@code id} is {@literal null}
     */
    T findById(ID id);

    /**
     * Returns whether an entity with the given id exists.
     *
     * @param id must not be {@literal null}.
     * @return true if an entity with the given id exists, {@literal false} otherwise
     * @throws IllegalArgumentException if {@code id} is {@literal null}
     */
    boolean exists(ID id);

    /**
     * Returns all instances of the type.
     *
     * @return all entities
     */
    List<T> findAll();

    /**
     * Returns all instances of the type with the given IDs.
     *
     * @param id
     * @return
     */
    List<T> findAllById(ID id);

    Page<T> findAll(Pageable pageModel);

    Long count();

    Long count(String name);

    /**
     * Deletes the entity with the given id.
     *
     * @param id must not be {@literal null}.
     * @throws IllegalArgumentException in case the given {@code id} is {@literal null}
     */
    boolean deleteById(ID id);

    /**
     * Safe Delete By id
     */
    T safeDeleteById(ID id);

    /**
     * Deletes a given entity.
     *
     * @param entity
     * @throws IllegalArgumentException in case the given entity is {@literal null}.
     */
    boolean delete(T entity);

    /**
     * Batch Inserts
     */
    List<T> saveAll(List<T> entities, int batchSize);

    /**
     * Batch delete
     * @param entities
     * @param batchSize
     * @return
     */
    List<T> batchDelete(List<T> entities, int batchSize);

    Page<T> searchWithPagination(Pageable pageable,  String searchTerm);

    Long searchCount(String searchTerm);
}

