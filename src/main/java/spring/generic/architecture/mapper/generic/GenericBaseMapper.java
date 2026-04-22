package spring.generic.architecture.mapper.generic;

import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Developer: Sanjeev Tamang
 * Generic Mapper implementation which maps all general type of entity to dto and vice versa.
 */
public class GenericBaseMapper<T, DTO> implements IGenericBaseMapper<T, DTO> {

    private ModelMapper modelMapper;
    private Class<T> entityClass;
    private Class<DTO> dtoClass;

    public GenericBaseMapper(ModelMapper modelMapper, Class<T> entityClass, Class<DTO> dtoClass) {
        this.modelMapper = modelMapper;
        this.entityClass = entityClass;
        this.dtoClass = dtoClass;
    }

    @Override
    public T mapToEntity(DTO dto) {
        return this.modelMapper.map(dto, entityClass);
    }

    @Override
    public DTO mapToDto(T t) {
        return this.modelMapper.map(t, dtoClass);
    }

    @Override
    public List<T> mapToEntity(List<DTO> list) {
        return list.stream().map(dto -> mapToEntity(dto)).collect(Collectors.toList());
    }

    @Override
    public List<DTO> mapToDto(List<T> list) {
        return list.stream().map(entity -> mapToDto(entity)).collect(Collectors.toList());
    }
}
