package in.vamsi.student_crud.service;

import in.vamsi.student_crud.dtos.StudentRequestDTO;
import in.vamsi.student_crud.dtos.StudentResponseDTO;
import in.vamsi.student_crud.entities.Student;
import in.vamsi.student_crud.exceptions.ResourceNotFoundException;
import in.vamsi.student_crud.mapper.StudentMapper;
import in.vamsi.student_crud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    public StudentService(StudentRepository repository, StudentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // CREATE
    public StudentResponseDTO create(StudentRequestDTO dto){

        Student student = mapper.toEntity(dto);
        Student savedStudent = repository.save(student);

        //manaku vachindhi entity manam ResponseDto ga marchali by the help of mapper
        StudentResponseDTO studentResponseDTO = mapper.toResponseDto(savedStudent);

        return studentResponseDTO;
    }

    //READ ALL
    public List<StudentResponseDTO> readAll(){
        // repository lo anni Entity type lo untayi.. and findall() returns manaku entities.
        // manam aa entities anni stream loki marchi and entity -> responseDto ga marchi list loki add chestham.
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .toList();
    }

    // READ BY ID
    public StudentResponseDTO readById(Long id){

        // repository lo entity student unte return lekpothe run time exception
        Student student = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not Found"));

        //manaku vachindhi entity manam ResponseDto ga marchali by the help of mapper
        return mapper.toResponseDto(student);
    }

    // UPDATE
    public StudentResponseDTO update(Long id, StudentRequestDTO dto){

        Student existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not Found"));
                                                                                        //ResourceNotFoundException anedhi CustomException manam create chesnam see the package exceptions
        mapper.updateStudentFromDto(dto, existing);
        Student updated = repository.save(existing);

        return mapper.toResponseDto(updated);
    }

    // DELETE
    public void delete(Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
        }else {
            throw new ResourceNotFoundException("Student not found");
        }
    }



}
