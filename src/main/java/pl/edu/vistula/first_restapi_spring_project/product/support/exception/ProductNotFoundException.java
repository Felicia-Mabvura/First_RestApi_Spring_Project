package pl.edu.vistula.first_restapi_spring_project.product.support.exception;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(Long id){
        super(String.format("Product with id %d not found", id));
    }
}
