package in.vamsi.student_crud.exceptions;

public class ResourceNotFoundException
                        extends RuntimeException{

    public ResourceNotFoundException(String message) {
        super(message);
    }

}
