package com.springboot.Springbootcrudoperation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.springboot.Springbootcrudoperation.model.StudentModel;
import com.springboot.Springbootcrudoperation.service.Studentservice;

@Controller
public class Studentcontroller {
@Autowired
public Studentservice service;
@PostMapping("/insert")
@ResponseBody
public StudentModel insert(@RequestBody StudentModel st) {
	StudentModel savedstudent = service.insert(st);
	return savedstudent;
	
}
@PostMapping("/update")
@ResponseBody
public StudentModel updae(@RequestParam String id,@RequestParam String name,@RequestParam String dept) {
	int id1=Integer.parseInt(id);
	StudentModel st1=new StudentModel(id1,name, dept);
   StudentModel update=service.update(st1);
   return update;
//	StudentModel st1=new StudentModel();
//	st1.setId(id1);
//	st1.setName(name);
//	st1.setDept(dept);
//return service.update(st1);

}
@PostMapping("/delete/{id}")
@ResponseBody
public String delete(@PathVariable String id) {
	
	int id1=Integer.parseInt(id);
	StudentModel st2=new StudentModel(id1);
	service.delete(st2);
	return "deleted sucessfully";
}
@PostMapping("/viewbyid/{id}")
@ResponseBody
public StudentModel viewbyid(@PathVariable String id) {
	int id1=Integer.parseInt(id);
	StudentModel st3=new StudentModel(id1);
	return service.viewbyid(id1);
	
}
@PostMapping("/view")
@ResponseBody
public List<StudentModel> view(){
	return service.view();
	
}
@PostMapping("/dept/{dept}")
@ResponseBody
public List<StudentModel> deptview(@PathVariable String dept){
	List<StudentModel> viewByplace = service.viewByplace(dept);
	return viewByplace;
	
}

//@PostMapping("/dept/{dept}")
//@ResponseBody
//public List<StudentModel> deptview(@PathVariable String dept){
//	List<StudentModel> viewByplace = service.viewByplace(dept);
//	return viewByplace;
//	
//}

@PostMapping("/department/{dept}")
@ResponseBody
public  ResponseEntity <List<StudentModel>> deptviews(@PathVariable String dept){
	List<StudentModel> viewByplace = service.viewByplace(dept);
	if(viewByplace!=null) {
		return ResponseEntity.ok(viewByplace);
	}
	else {
		
	}
	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	
}
}