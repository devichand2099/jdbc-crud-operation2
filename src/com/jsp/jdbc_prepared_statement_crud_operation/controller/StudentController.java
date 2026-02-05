package com.jsp.jdbc_prepared_statement_crud_operation.controller;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.Scanner;

import com.jsp.jdbc_prepared_statement_crud_operation.connection.StudentConnection;
import com.jsp.jdbc_prepared_statement_crud_operation.dao.StudentDao;
import com.jsp.jdbc_prepared_statement_crud_operation.dto.Student;

public class StudentController 
{
	public static void main(String[] args) 
	{
		Connection connection=StudentConnection.getStudentConnection();
		StudentDao dao=new StudentDao();
		Scanner scanner=new Scanner(System.in);
		while(true)
		{
			System.out.println("Enter Your Options:");
			System.out.println("1.Insert\n2.Display\n3.Update\n4.Delete\n5.Exit");
			int input=scanner.nextInt();

			switch(input)
			{
			case 1:
			{
				System.out.println("Enter the Name");
				String name=scanner.next();
				System.out.println("Enter the Email");
				String email=scanner.next();
				System.out.println("Enter the Dob");
				String dob=scanner.next();
				System.out.println("Enter the Mobile Number");
				long phone=scanner.nextLong();
				System.out.println("Enter the Gender");
				String gender=scanner.next();


				Student student=new Student(name, email,phone , LocalDate.parse(dob),gender);
				Student student2=dao.saveStudentDao(student);
				if(student2!=null)
				{
					System.out.println("Data Stored.....");

				}
				else
				{
					System.out.println("Data Not Stored Please Check Your Code");
				}
				break;
			}


			case 2:
			{
				dao.displayAllStudentDao();


				break;
			}
			case 3:
			{
				Scanner scanner2=new Scanner(System.in);
				System.out.println("Enter Your Options :");
				int option=scanner2.nextInt();
				System.out.println("1.Update Name\n2.upadte Email\n3.upadte Dob");

				switch(option)
				{
				case 1:
				{
					System.out.println("Enter Id to Update Name");
					String name=scanner2.next();
					dao.updateStudentDao();
					break;
				}


				case 2:
				{
					System.out.println("Enter Id to Update Email");
					String name=scanner2.next();
					dao.updateStudentDao();
				}
				break;

				case 3:
				{
					System.out.println("Enter Id to Update Dob");
					String name=scanner2.next();
					dao.updateStudentDao();
					break;
				}
				}


			};


			case 4:
			{
				dao.deleteStudentDao();

				break;
			}


			case 5:
			{
				System.out.println("You Are Exit");
				break;

			}


			}
		}
	}
}




