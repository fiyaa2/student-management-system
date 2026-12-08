package com.example.studentmanager.repository;

import com.example.studentmanager.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {// this line represents that it tell spring thois
    // repo manages Student obj and the primary key type is long
    // and we get below methods

}
// Method What it does Related SQL idea
// save(student) Insert or update a student INSERT / UPDATE
// findAll() Retrieve all students SELECT *
// findById(1L) Find student with ID 1 SELECT ... WHERE id=1
// delete(student) Delete a student DELETE
// count() Count students SELECT COUNT(*)