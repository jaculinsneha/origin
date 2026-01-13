package com.springboot.Springbootcrudoperation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.Springbootcrudoperation.model.StudentModel;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<StudentModel, Integer> {
List<StudentModel>findBydept(String dept);
}
