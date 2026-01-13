package com.springboot.Springbootcrudoperation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.Springbootcrudoperation.model.StudentModel;
import com.springboot.Springbootcrudoperation.repository.Repository;

@Service
public class Studentservice {
@Autowired
public Repository rep;
public StudentModel insert(StudentModel st) {
	StudentModel saved = rep.save(st);
	return saved;
}
public StudentModel update(StudentModel st1) {
	StudentModel update = rep.save(st1);
	return update;
}
public StudentModel delete(StudentModel st2) {
	rep.delete(st2);
	return st2;
}
public StudentModel viewbyid(int id) {
	return rep.findById(id).orElse(null);
	
	
}
public List<StudentModel>view(){
	return rep.findAll();
	
}
public List<StudentModel>viewByplace(String dept){
	    List<StudentModel> bydept = rep.findBydept(dept);
	return bydept;
	
}
}
