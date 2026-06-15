package in.vamsi.student_crud.mapper;

import in.vamsi.student_crud.dtos.StudentRequestDTO;
import in.vamsi.student_crud.dtos.StudentResponseDTO;
import in.vamsi.student_crud.entities.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentRequestDTO dto);

    StudentResponseDTO toResponseDto(Student student);

    //update kosam
    void updateStudentFromDto(StudentRequestDTO dto,
                              @MappingTarget Student student);
}
