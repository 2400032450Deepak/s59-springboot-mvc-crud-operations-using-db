package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.klu.entity.Student;
import com.klu.model.StudentManager;

@RestController
@RequestMapping("/crud")
@ResponseBody
public class StudentController 
{
@Autowired
StudentManager sm;
@PostMapping("/insert")
@ResponseBody
public String insert(@RequestBody Student s2) 
{
	return sm.insertData(s2);
}
@GetMapping("/alldata")
@ResponseBody
public List<Student> getAllData(){
	return sm.getData();
}

@GetMapping("/getbyid/{sid}")
public Student getbyId(@PathVariable Long sid) {
	return sm.getDataById(sid);
}
@PutMapping("/updateall/{sid}")
public String updateAllData(@PathVariable Long sid,@RequestBody Student s1) {
	return sm.updateData(sid, s1);
}

//http://localhost:8080/crud/updatebyname/1?sname=cheeru
@PatchMapping("/updatebyname/{sid}")
@ResponseBody
public String updateByName(@PathVariable Long sid,@RequestParam String sname ) {
	return sm.updateByName(sid, sname);
}

@PatchMapping("/updatebydept/{sid}")
public String updateByDept(@PathVariable Long sid,
                           @RequestParam String sdept ) {
    return sm.updateByDept(sid, sdept);
}
//http://localhost:8080/crud/delete/1
@DeleteMapping("/delete/{sid}")
@ResponseBody
public String deleteData(@PathVariable Long sid) {
	return sm.deleteData(sid);
}

}
