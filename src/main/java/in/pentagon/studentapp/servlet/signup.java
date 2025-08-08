package in.pentagon.studentapp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import in.pentagon.studentapp.dao.StudentDAO;
import in.pentagon.studentapp.dao.StudentDAOimplements;
import in.pentagon.studentapp.dto.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/signup")
public class signup extends HttpServlet{
	 @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//creating the object of POGO class
		 Student s=new Student();
		 //creating ref object of StudentDAO4
		 StudentDAO sdao=new StudentDAOimplements();
		 //Creating PrintWriter class object
		 PrintWriter out=resp.getWriter();
		 //collecting the data from the UI
		 //String name=req.getParameter("name");
		 //s.setName(name);
		 s.setNAME(req.getParameter("name"));
		 //String s_p=req.getParameter("phone");
		 //long phone=Long.parseLong(s_p);
		 //s.setPhone(phone);
		 s.setPHONE(Long.parseLong(req.getParameter("phone")));
		 s.setMAIL(req.getParameter("mail"));
		 s.setBRANCH(req.getParameter("branch"));
		 s.setLOC(req.getParameter("loc"));
		 
		 if(req.getParameter("password").equals(req.getParameter("confirm"))) {
			 s.setPASSWORD(req.getParameter("password"));
			 boolean res=sdao.insertStudent(s);
			 if(res) {
				 //out.println("<h1>Data added successfully!</h1>");
				 req.
			 }
			 else {
				 //out.println("<h1>Failed to signup!</h1>");
			 }
		 }
		 else {
			// out.println("<h1>Password mismatch!</h1");
		 }
	}

}