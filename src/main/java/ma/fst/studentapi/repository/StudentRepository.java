package ma.fst.studentapi.repository;

import ma.fst.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Provides CRUD access to Student entities using a Long primary key.
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Extra query methods derived automatically from method names.
    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);
}
