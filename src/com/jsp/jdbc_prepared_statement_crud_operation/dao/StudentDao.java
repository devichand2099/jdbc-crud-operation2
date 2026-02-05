package com.jsp.jdbc_prepared_statement_crud_operation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.jsp.jdbc_prepared_statement_crud_operation.connection.StudentConnection;
import com.jsp.jdbc_prepared_statement_crud_operation.dto.Student;

public class StudentDao {
	Connection connection = StudentConnection.getStudentConnection();
	private final String INSERTSTUDENTQUERY = "insert into student(name,email,phone,dob,gender) values(?,?,?,?,?)";
	private final String DISPLAYSTUDENTQUERY = "select * from student";
	private final String DELETEDSTUDENTQUERY = "delete from student where id=?";
	Scanner scanner = new Scanner(System.in);

	public Student saveStudentDao(Student student) {
		try {
			PreparedStatement ps = connection.prepareStatement(INSERTSTUDENTQUERY);
			ps.setString(1, student.getName());
			ps.setString(2, student.getEmail());
			ps.setLong(3, student.getPhone());
			ps.setObject(4, student.getDob());
			ps.setString(5, student.getGender());
			ps.execute();
			return student;

		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	public void displayAllStudentDao() {
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(DISPLAYSTUDENTQUERY);
			ResultSet resultSet = preparedStatement.executeQuery();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String name = resultSet.getString("name");
				long phone = resultSet.getLong("phone");
				String email = resultSet.getString("email");
				LocalDate dob = resultSet.getDate("dob").toLocalDate();
				String gender = resultSet.getString("gender");
				// 1- Way
				// System.out.println("======================================");
				// System.out.println("The Id Is :"+id);
				// System.out.println("The Name Is :"+name);
				// System.out.println("The Phone Is :"+phone);
				// System.out.println("The Emai Is :"+email);
				// System.out.println("The Dob Is :"+dob);
				// System.out.println("The Gender Is :"+gender);

				// 2-way
				Student student = new Student(id, name, email, phone, dob, gender);
				System.out.println(student);
			}
		} catch (SQLException e) {
			e.printStackTrace();

		}

	}

	public void deleteStudentDao() {

		try {
			PreparedStatement preparedStatement = connection.prepareStatement(DELETEDSTUDENTQUERY);
			System.out.println("Enter Student id to delete");
			int id = scanner.nextInt();
			preparedStatement.setInt(1, id);
			int b = preparedStatement.executeUpdate();
			if (b == 1) {
				System.out.println("Data Deleted");
			} else {
				System.out.println("Data Not Deleted");

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void updateStudentDao() {

		System.out.println("Enter the Id which you want to update");
		int id = scanner.nextInt();
		System.out.println("Enter The Name which you want to update");
		scanner.nextLine();
		String string2 = scanner.nextLine();
		String query = "update student set name=? where id=?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(2, id);
			preparedStatement.setString(1, string2);
			int a = preparedStatement.executeUpdate();

			if (a == 1) {
				System.out.println("Data Updated");
			} else {
				System.out.println("Data not Updated");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
//	public List<Student> saveMultipleStudent(List<Student> students)
//	{
//		for(Student student:students)
//		{
//			
//		}
//		
//	}

}
