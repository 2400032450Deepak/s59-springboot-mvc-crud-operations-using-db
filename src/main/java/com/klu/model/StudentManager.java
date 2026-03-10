package com.klu.model;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import com.klu.entity.Student;
import com.klu.reopository.StudentRepository;

@Service
@Repository
public class StudentManager 
{
	@Autowired
	StudentRepository sr;
	public String insertData(Student s) 
	{
		sr.save(s);
		return "Data of student inserted successfully";
	}
	public List<Student> getData() 
	{
		return sr.findAll();
	}
	
	public Student getDataById(Long sid) {
		Optional<Student> s1=  sr.findById(sid);
		if(s1.isPresent()) {
			return s1.get();
		}
		else {
			throw new RuntimeException("Student data is not found with provided id is:"+ sid);
		}
	}
	
	public String updateData(Long sid, Student s2) {
		Optional<Student> s3 = sr.findById(sid);
		if(s3.isPresent()) {
			Student s4 = s3.get();
			s4.setSname(s2.getSname());
			s4.setSdept(s2.getSdept());
			sr.save(s4);
			return "Updation was done successfully";
		}
		else {
			throw new RuntimeException("Student not found");
		}
	}

	public String updateByName(Long sid, String sname) {
		Optional<Student> s2 =sr.findById(sid);
		if(s2.isPresent()) {
			Student s3 = s2.get();
			s3.setSname(sname);
			sr.save(s3);
			return "Name updated successfully";
		}
		else {
			throw new RuntimeException("Student not found");
		}
	}
	
	public String updateByDept(Long sid, String sdept) {
	    Optional<Student> s2 = sr.findById(sid);

	    if(s2.isPresent()) {
	        Student s3 = s2.get();
	        s3.setSdept(sdept);
	        sr.save(s3);
	        return "Department updated successfully";
	    } else {
	        throw new RuntimeException("Student not found");
	    }
	}
   
	public String deleteData(Long sid) {
		Optional<Student> s1 = sr.findById(sid);
		if(s1.isPresent()) {
			sr.deleteById(sid);
			return "deletion was done succesfully";
		}
		else {
			 throw new RuntimeException("Student not found");
		}
	}

}
