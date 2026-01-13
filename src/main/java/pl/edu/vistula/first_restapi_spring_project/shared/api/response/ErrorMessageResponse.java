package pl.edu.vistula.first_restapi_spring_project.shared.api.response;

public class ErrorMessageResponse {

    private final String message;

    public ErrorMessageResponse(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
