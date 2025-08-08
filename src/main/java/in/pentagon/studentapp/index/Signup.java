package in.pentagon.studentapp.index;

import java.util.Scanner;

import in.pentagon.studentapp.dao.StudentDAO;
import in.pentagon.studentapp.dao.StudentDAOimplements;
import in.pentagon.studentapp.dto.Student;

public class Signup {

	public static void signup() {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		StudentDAO sdao=new StudentDAOimplements();
		//creation of POJO class object
		Student s=new Student();
		System.out.println("<--Student Signup-->");
		System.out.println("Enter the name:");
		//String name=sc.next();
		//s.setName(name);
		s.setNAME(sc.next());
		System.out.println("Enter the Phone:");
		s.setPHONE(sc.nextLong());
		System.out.println("Enter the mail ID:");
		s.setMAIL(sc.next());
		System.out.println("Enter the Branch:");
		s.setBRANCH(sc.next());		
		System.out.println("Enter the Location:");
		s.setLOC(sc.next());	
		System.out.println("Set a new Password:");
		String password=sc.next();
		System.out.println("Confirm the Password:");
		String confirmPassword=sc.next();
		
		if(password.equals(confirmPassword)) {
			s.setPASSWORD(confirmPassword);
			boolean res=sdao.insertStudent(s);
			if(res) {
				System.out.println("Data added successfully");
			}else
			{
				System.out.println("Failed to create an account");
			}
		}else {
			System.out.println("Password mismatch");
		}
		
		

	}

}
