package com.sd.lms.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.sd.lms.dao.BookDao;
import com.sd.lms.dao.StudentDao;
import com.sd.lms.dto.Book;
import com.sd.lms.dto.BookingDetails;

public class BookService {
	Scanner sc = new Scanner(System.in);
	
	public void searchBySrNo(Connection conn) throws SQLException {
		System.out.println("Enter Serial No of Book:");
		int srNo = sc.nextInt();
		
		BookDao dao = new BookDao();
		Book book = dao.getBooksBySrno(conn, srNo);
		
		if(book != null) {
			System.out.println("===== Book Details =====");
			System.out.println("Sr No : "+ book.getSrNo()+" Book Name : "+book.getBookName()+" Author Name : "+book.getAuthorName());
		}else {
			System.out.println("No Book for Serial No "+ srNo+" Found.");
		}
	}
	
	public void searchByAuthorName(Connection conn) throws SQLException {
		System.out.println("Enter Author Name : ");
		String  author_name = sc.nextLine();
		
		BookDao dao = new BookDao();
		Book book = dao.getBooksByAuthorName(conn, author_name);
		
		if(book != null) {
			System.out.println("===== Book Details =====");
			System.out.println("Sr No : "+ book.getSrNo()+" Book Name : "+book.getBookName()+" Author Name : "+book.getAuthorName());
		}else {
			System.out.println("No Book for Author Name "+ author_name+" Found.");
		}
	}
	
	public void addBook(Connection conn) throws SQLException {
		System.out.println("Enter Serial No of Book : ");
		int srNo = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Book Name : ");
		String bookName = sc.nextLine();
		
		System.out.println("Enter Author Name : ");
		String authorName = sc.nextLine();
		
		System.out.println("Enter Quantity of Books : ");
		int qty = sc.nextInt();
		
		BookDao dao = new BookDao();
		Book book = dao.getBooksByAuthorNameorSrno(conn, authorName, srNo);
		
		if(book !=null) {
			System.out.println("Book details exist into our system. Please save with other book. ");
			return;
		}
		
		Book input = new Book();
		input.setAuthorName(authorName);
		input.setBookName(bookName);
		input.setSrNo(srNo);
		input.setBookQty(qty);
		
		dao.saveBook(conn, input);
		
	}
	public void getAllBooks(Connection conn) throws SQLException {
		BookDao dao = new BookDao();
		List<Book> listbooks = dao.getAllBooks(conn);
		
		System.out.println("+--------------+--------------+--------------------+--------------+");
		System.out.println("| Boook Sr NO  |  Name        | Auth Name          | Quantity     |");
		System.out.println("+--------------+--------------+--------------------+--------------+");
		
		
		for(Book book : listbooks)   {
		
			System.out.printf("| %-12s | %-12s | %-18s | %-12s | \n",book.getSrNo(), book.getBookName(), book.getAuthorName(), book.getBookQty());
			System.out.println("+--------------+--------------+--------------------+--------------+");

		}
	}
		
		public void updateBookQty(Connection conn) throws SQLException {
			System.out.println("Enter Serial No of Book : ");
			int srNo = sc.nextInt();
			sc.nextLine();
			
			
			
			BookDao dao = new BookDao();
			Book book = dao.getBooksBySrno(conn, srNo);
			
			if(book == null) {
				System.out.println("Book not available");
				return;
			}
			System.out.println("Enter Quantity of Books : ");
			int qty = sc.nextInt();
			
			Book input = new Book();
			input.setSrNo(srNo);
			input.setBookQty(book.getBookQty()+qty);
			
			dao.updateBookQty(conn, input);	
	}
		public void checkOutBook(Connection conn) throws SQLException {
			StudentDao dao = new StudentDao();
			
			System.out.println("Enter Reg Number : ");
			String regNum = sc.nextLine();
			
			boolean isExist = dao.getStudentByRegNo(conn, regNum);
			
			if(!isExist) {
				System.out.println("Student is not Registered. Get Registered First.");
				return;
			}
			
			getAllBooks(conn);
			
			System.out.println("Enter Serial No of Book to be Checked Out.");
			int srNo = sc.nextInt();
			
			BookDao bookDao = new BookDao();
			Book book = bookDao.getBooksBySrno(conn, srNo);
			
			
			if(book == null) {
				System.out.println("Book is NOT AVAILABLE");
				return;
			}
			
			book.setBookQty(book.getBookQty() - 1);
			
			int id = dao.getStudentByRegNo_(conn, regNum);
			
			dao.saveBookingDetails(conn, id, book.getId(), 1);
			
			bookDao.updateBookQty(conn, book);
				
		}
		
		public void checkInBook(Connection conn) throws SQLException {
			StudentDao dao = new StudentDao();
			
			System.out.println("Enter Reg Number : ");
			String regNum = sc.nextLine();
			
			boolean isExist = dao.getStudentByRegNo(conn, regNum);
			
			if(!isExist) {
				System.out.println("Student is not Registered. Get Registered First.");
				return;
			}
			
			int id = dao.getStudentByRegNo_(conn, regNum);
			List<BookingDetails> bookingDetails =dao.getBookDetailsId(conn, id);
			
			bookingDetails.stream().forEach(b -> System.out.println(b.srNo + "\t\t\t" + b.bookName + "\t\t\t" + b.authorName));
			
			System.out.println("Enter Serial Number of Book to be Checked In : ");
			int srNo = sc.nextInt();
			
			BookingDetails filterDetails = bookingDetails.stream().filter(b -> b.getSrNo() == srNo).findAny().orElse(null);
			
			BookDao bookDao = new BookDao();
			Book book = bookDao.getBooksBySrno(conn, srNo);
			book.setBookQty(book.getBookQty() + 1);
			
			bookDao.updateBookQty(conn, book);
			
			dao.deleteBookingDetails(conn, filterDetails.getId());
			
			
			
		}


}
