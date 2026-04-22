package spring.generic.architecture.controller.generic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import spring.generic.architecture.constants.APIConstant;
import spring.generic.architecture.dto.generic.BaseDto;
import spring.generic.architecture.dto.generic.ResponseDto;
import spring.generic.architecture.entity.generic.BaseEntity;
import spring.generic.architecture.exceptions.NotFoundExceptions;
import spring.generic.architecture.mapper.generic.IGenericBaseMapper;
import spring.generic.architecture.service.generic.IGenericBaseService;

import java.util.ArrayList;
import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Generic Controller implementation. Implementing this class with custom Controller provides all the generic CRUD functionalities.
 */
public class GenericBaseController<T extends BaseEntity, DTO extends BaseDto> {

    IGenericBaseService baseService;

    IGenericBaseMapper<T,DTO> customBaseMapper;

    public GenericBaseController(IGenericBaseService baseService, IGenericBaseMapper<T, DTO> customBaseMapper) {
        this.baseService = baseService;
        this.customBaseMapper = customBaseMapper;
    }

    @GetMapping(APIConstant.FINDBYID)
    public ResponseEntity<DTO> findById(@PathVariable("id") Long id) {
        T type = (T) this.baseService.findById(id);
        if (type == null){
            throw new NotFoundExceptions("id: " + id);
        }
        return new ResponseEntity<DTO>(this.customBaseMapper.mapToDto(type), HttpStatus.OK);
    }

    @GetMapping(APIConstant.FINDALL)
    public ResponseEntity<List<DTO>> findAll() {
        List<DTO> list = this.customBaseMapper.mapToDto(this.baseService.findAll());
        if (list == null){
            throw new NotFoundExceptions("List is empty");
        }

        List<DTO> resourceList = new ArrayList<DTO>();
        list.stream().forEach(t -> {
            WebMvcLinkBuilder webMvcLinkBuilder = WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(this.getClass()).findById(Long.valueOf(t.getId())));
            t.setResourceLink(webMvcLinkBuilder.toString());
            resourceList.add(t);
        });

        return new ResponseEntity(resourceList , HttpStatus.OK);

    }

    @PostMapping(APIConstant.DELETEBYENTITY)
    public ResponseEntity<DTO> delete(@RequestBody @Validated DTO dto) {
         T t = this.customBaseMapper.mapToEntity(dto);
         if (t == null){
             throw new NotFoundExceptions(dto + " Not found");
         }
         this.baseService.delete(t);
        return new ResponseEntity(new Message("Successfully Deleted!") , HttpStatus.OK);
    }

    @DeleteMapping(APIConstant.DELTEBYID)
    public ResponseEntity<DTO> deleteById(@PathVariable("id") Long id) {
        T type = (T) this.baseService.findById(id);
        if (type == null){
            throw new NotFoundExceptions("id " + id + " not found");
        }

        this.baseService.deleteById(id);
        return new ResponseEntity(new Message("Successfully deleted!"), HttpStatus.OK);
    }

    @GetMapping(APIConstant.SAFEDELTEBYID)
    public ResponseEntity<DTO> safeDeleteById(@PathVariable("id") Long id) {
        T type = (T) this.baseService.findById(id);
        if (type == null){
            throw new NotFoundExceptions("id " + id + " not found");
        }

        this.baseService.safeDeleteById(id);
        return new ResponseEntity(new Message("Successfully deleted!"), HttpStatus.OK);
    }
    public record Message(String message) {}

    @PostMapping
    public ResponseEntity<DTO> save(@RequestBody @Validated DTO dto) {
        T t = this.customBaseMapper.mapToEntity(dto);
        return new ResponseEntity(new ResponseDto("Successfully Created", this.baseService.save(t), true), HttpStatus.CREATED);
    }

    @PostMapping(APIConstant.SAVEALL)
    public ResponseEntity<DTO> saveAll(@RequestBody @Validated List<DTO> dto) {
        List<T> t = this.customBaseMapper.mapToEntity(dto);
        return new ResponseEntity(new ResponseDto("Successfully saved " + dto.size() + " records", this.baseService.saveAll(t, 20)), HttpStatus.CREATED);
    }

    @RequestMapping(
            value = APIConstant.FINDALLPAGINATION,
            params = { "page", "size", "search" },
            method = RequestMethod.GET
    )
    public ResponseEntity<DTO> findAllByPagination(@RequestParam("page") Integer page,
                                                   @RequestParam("size") Integer size, @RequestParam(name = "search", required = false) String param){
        Pageable pageable = PageRequest.of(page, size);
        Page<T> resultPage;
        long count = 0;
        if (param == null || param.isEmpty()) {
            resultPage = this.baseService.findAll(pageable);
            count = baseService.count();
        } else {
            resultPage = this.baseService.searchWithPagination(pageable, param);
            count = this.baseService.searchCount(param);
        }
        if (page > resultPage.getTotalPages()) {
            throw new NotFoundExceptions("No record available");
        }

        List<DTO> list = this.customBaseMapper.mapToDto(resultPage.getContent());
        return new ResponseEntity(new ResponseDto("Successfully Get Record", list,
                count, resultPage.getTotalPages()), HttpStatus.OK);
    }
}
