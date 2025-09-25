package com.sd.lms.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.sd.lms.dao.BookDao;
import com.sd.lms.dao.StudentDao;
import com.sd.lms.dto.Book;

public class StudentService {
	Scanner sc = new Scanner(System.in);
	
	
	public void addStudent(Connection conn) throws SQLException {
	
		System.out.println("Enter Student Name : ");
		String stdname = sc.nextLine();
		
		System.out.println("Enter Registration Number : ");
		String regno = sc.nextLine();
		
		StudentDao dao = new StudentDao();
		Boolean isStudExist = dao.getStudentByRegNo(conn, regno);
		
		if(isStudExist) {
			System.out.println("Student details exist into our system.");
			return;
		}
		
		
		
		dao.saveStudent(conn, stdname,regno);
		
	}
	public void getAllStudents(Connection conn) throws SQLException {
		StudentDao dao = new StudentDao();
		dao.getAllStudent(conn);
	}
		


}
