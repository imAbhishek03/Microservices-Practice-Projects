package me.in.student.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import me.in.student.dto.StudentDTO;
import me.in.student.pojo.Student;
import me.in.student.repo.StudentRepository;
import me.in.student.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	StudentRepository repo;
	
	@Override
	public boolean saveStudent(StudentDTO student) {
		try {
			Student st = new Student();
			
			st.setRoll(student.getRoll());
			st.setName(student.getName());
			st.setStream(student.getStream());
			
			repo.save(st);
			return true;
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
}
