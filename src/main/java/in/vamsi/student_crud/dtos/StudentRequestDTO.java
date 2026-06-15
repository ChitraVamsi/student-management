package in.vamsi.student_crud.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentRequestDTO {

    @NotBlank(message = "Name cannot be Blank")
    @Size(min = 3, max = 50, message = "Character limit not met")
    private String name;

    @Email(message = "Enter email properly")
    private String email;

    @NotNull
    private String course;

    public StudentRequestDTO() {
    }

    public StudentRequestDTO(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getCourse() {
//        return course;
//    }
//
//    public void setCourse(String course) {
//        this.course = course;
//    }
}
