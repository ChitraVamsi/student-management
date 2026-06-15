package in.vamsi.student_crud.controller;

import in.vamsi.student_crud.dtos.StudentRequestDTO;
import in.vamsi.student_crud.dtos.StudentResponseDTO;
import in.vamsi.student_crud.service.StudentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    //Logging logger
   // private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public StudentResponseDTO create(@Valid @RequestBody StudentRequestDTO dto){
        log.info("Creating User");

        return service.create(dto);
    }

    //read ALL
    @GetMapping
    public List<StudentResponseDTO> getAll(){

        return service.readAll();
    }
    //read BY ID
    @GetMapping("/{id}")  //try catch block responseentites ===> ivi anni server side nundi internal server error rakunda ===" SEE VIDEO USER MANAGEMENT
    public ResponseEntity<StudentResponseDTO> getById(@PathVariable Long id){
        try {
            StudentResponseDTO studById = service.readById(id);
            return ResponseEntity.status(HttpStatus.OK).body(studById);

        } catch (RuntimeException e){
            if(e.getMessage().equals("Student not Found")){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        }
        throw new RuntimeException();
    }

    // UPDATE
    @PutMapping("/{id}")
    public StudentResponseDTO update(@Valid @PathVariable Long id,
                                    @RequestBody StudentRequestDTO dto){

        return service.update(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){

        service.delete(id);
    }

}
