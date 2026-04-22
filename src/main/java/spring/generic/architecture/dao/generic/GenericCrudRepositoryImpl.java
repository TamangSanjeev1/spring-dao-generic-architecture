package spring.generic.architecture.dao.generic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.Table;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import spring.generic.architecture.constants.DBConstantsEnum;
import spring.generic.architecture.entity.generic.BaseEntity;
import spring.generic.architecture.exceptions.NotFoundExceptions;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Sanjeev.
 * Generic CRUD Repository Implementation which includes all generic DB CRUD functionalities.
 */
@Transactional
public class GenericCrudRepositoryImpl<T extends BaseEntity, ID extends Serializable> implements IGenericCrudRepository<T, ID> {

    @PersistenceContext
    protected EntityManager entityManager;

    private Class<T> classType;

    private String tableName;

    public GenericCrudRepositoryImpl(Class<T> classType) {
        this.classType = classType;
        this.tableName = this.classType.getSimpleName();
    }

    @Override
    public <S extends T> S save(S entity) {
        if(entity.getId() == null){
            entityManager.persist(entity);
        }else{
            entityManager.merge(entity);
        }
        return entity;
    }

    @Override
    public <S extends T> S update(S entity) {
        entityManager.merge(entity);
        return entity;
    }

    @Transactional(readOnly = true)
    @Override
    public boolean exists(ID id) {
        T entity = findById(id);
        return (entity != null);
    }

    @Transactional(readOnly = true)
    @Override
    public List<T> findAll() {
        String tableName = classType.getSimpleName();
        return entityManager.createQuery("SELECT t FROM " + tableName + " t where t.status =:status order by t.createdDate desc")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .getResultList();
    }

    @Transactional(readOnly = true)
    @Override
    public List<T> findAllById(ID id) {
        String tableName = classType.getSimpleName();
        return entityManager.createQuery("SELECT t FROM " + tableName + " t where t.id=:id AND t.status =:status")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .setParameter("id", id)
                .getResultList();
    }

    @Override
    public Page<T> findAll(Pageable pageable) {
        String tableName = classType.getSimpleName();
        Query q = entityManager.createQuery("SELECT t FROM " + tableName + " t where t.status =:status order by t.createdDate desc")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .setFirstResult(pageable.getPageNumber())
                .setMaxResults(pageable.getPageSize());
        List<T> list = q.getResultList();
        Page<T> page = new PageImpl<>(list, pageable, this.count());
        return page;

    }

    @Override
    public Page<T> searchWithPagination(Pageable pageable, String searchTerm) {
        String tableName = classType.getSimpleName();
        Query q = entityManager.createQuery("SELECT t FROM " + tableName + " t where t.status =:status AND t.name LIKE :name order by t.createdDate desc")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .setParameter("name", "%" + searchTerm + "%")
                .setFirstResult(pageable.getPageNumber())
                .setMaxResults(pageable.getPageSize());
        List<T> list = q.getResultList();
        Page<T> page = new PageImpl<>(list, pageable, this.searchCount(searchTerm));
        return page;
    }

    public Long searchCount(String searchTerm) {
        String tableName = classType.getSimpleName();
        return (Long) entityManager.createQuery("SELECT COUNT(t) FROM " + tableName + " t where t.status =:status AND t.name LIKE :name")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .setParameter("name", "%" + searchTerm + "%")
                .getSingleResult();
    }

    @Transactional(readOnly = true)
    @Override
    public Long count() {
        String tableName = classType.getSimpleName();
        return (Long) entityManager.createQuery("SELECT COUNT(t) FROM " + tableName + " t where t.status =:status")
                .setParameter("status", DBConstantsEnum.ACTIVE.getStatus())
                .getSingleResult();
    }

    @Override
    public Long count(String sqlQuery) {
        return (Long) entityManager.createQuery(sqlQuery)
                .getSingleResult();
    }

    @Transactional(readOnly = true)
    @Override
    public T findById(ID id) {
        return entityManager.find(this.classType, id);
    }


    @Override
    public boolean deleteById(ID id) {
        T entity = findById(id);
        return delete(entity);

    }


    @Override
    public T safeDeleteById(ID id) {
        T entity = findById(id);
        if (entity == null) {
            throw new NotFoundExceptions("Not Found");
        }

        entity.setStatus(DBConstantsEnum.DELETED.getStatus());

        return save(entity);
    }

    @Override
    public boolean delete(T entity) {
        entityManager.remove(entityManager.contains(entity) ? entity : entityManager.merge(entity));
        return true;
    }

    public String getTableName() {
        Table table = this.classType.getAnnotation(Table.class);
        return table.name();
    }

    @Override
    public List<T> saveAll(List<T> entities, int batchSize) {
       for (int i = 0; i < entities.size();  i++) {
           if (i > 0 && i % batchSize == 0) {
               entityManager.flush();
               entityManager.clear();
           }

           if (entities.get(i).getId() == null) {
               entityManager.persist(entities.get(i));
           } else {
               entityManager.merge(entities.get(i));
           }
       }

       return entities;
    }

    @Override
    public List<T> batchDelete(List<T> entities, int batchSize) {
        for (int i = 0; i < entities.size();  i++) {
            if (i > 0 && i % batchSize == 0) {
                entityManager.flush();
                entityManager.clear();
            }

            entityManager.remove(entityManager.contains(entities.get(i)) ? entities.get(i) : entityManager.merge(entities.get(i)));
        }

        return entities;
    }
}

