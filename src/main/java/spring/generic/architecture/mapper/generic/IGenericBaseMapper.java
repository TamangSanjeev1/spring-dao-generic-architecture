package spring.generic.architecture.mapper.generic;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Generic Mapper which maps all general type of entity to dto and vice versa.
 */
public interface IGenericBaseMapper<T, DTO> {

    T mapToEntity(DTO dto);

    DTO mapToDto(T t);

    List<T> mapToEntity(List<DTO> dtoList);

    List<DTO> mapToDto(List<T> tList);
}
