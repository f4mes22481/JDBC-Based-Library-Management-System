package com.sd.lms;

import java.sql.SQLException;

import com.sd.lms.login.LoginService;

public class LibraryManagementSystem {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("******************** Welcome to College Library! ******************");
		
		System.out.println("Please do login first for accessing menu");
		
		LoginService loginservice = new LoginService();
		loginservice.doLogin();
	
		
	}

}
