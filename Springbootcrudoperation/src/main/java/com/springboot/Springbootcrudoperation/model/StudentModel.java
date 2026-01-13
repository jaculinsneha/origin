package com.springboot.Springbootcrudoperation.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class StudentModel {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
int id;
String name;
String dept;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getDept() {
	return dept;
}
public void setDept(String dept) {
	this.dept = dept;
}
public StudentModel(int id, String name, String dept) {
	super();
	this.id = id;
	this.name = name;
	this.dept = dept;
}
public StudentModel(String name, String dept) {
	super();
	this.name = name;
	this.dept = dept;
}
public StudentModel() {
	super();
}
@Override
public String toString() {
	return "StudentModel [id=" + id + ", name=" + name + ", dept=" + dept + "]";
}
public StudentModel(int id) {
	super();
	this.id = id;
}

}
