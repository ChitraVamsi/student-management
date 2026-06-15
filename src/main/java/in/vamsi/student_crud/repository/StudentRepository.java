package in.vamsi.student_crud.repository;

import in.vamsi.student_crud.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
