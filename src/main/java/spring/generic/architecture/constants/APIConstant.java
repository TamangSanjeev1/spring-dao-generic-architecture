package spring.generic.architecture.constants;

/**
 * Developer: Sanjeev Tamang
 * All Api end points are set in this class.
 */
public interface APIConstant {
    String API = "/api";

    // Generic
    String FINDALL = "/findAll";
    String FINDBYID = "/{id}";
    String DELETEBYENTITY = "/delete";
    String DELTEBYID = "/delete/{id}";
    String SAFEDELTEBYID = "/safeDelete/{id}";
    String FINDALLPAGINATION = "/findAllPagination";
    String SAVEALL = "/saveAll";

    // Product
    String USER = API + "/user";
    String FINDBYAGE = "/findByAge/{age}";
}

