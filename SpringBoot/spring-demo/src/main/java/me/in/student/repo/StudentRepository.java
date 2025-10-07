package me.in.student.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import me.in.student.pojo.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
