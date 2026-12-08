package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Staffmodel;
import service.StaffService;

@WebServlet("/StaffDetails")
public class StaffDetailsController extends HttpServlet {

    StaffService staffservice = new StaffService();

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String id = request.getParameter("id");

        Staffmodel staff = staffservice.staffdetailslogic(id);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if (staff != null) {

            System.out.println("<h1>Staff Details</h1>");
            System.out.println("<h3>Staff ID: " + staff.getStaffid() + "</h3>");
            System.out.println("<h3>Staff Name: " + staff.getStaffname() + "</h3>");
            System.out.println("<h3>Staff Role: " + staff.getStaffrole() + "</h3>");
            System.out.println("<h3>Staff Email: " + staff.getStaffemail() + "</h3>");

        } else {

            System.out.println("<h1>Staff Details Not Found</h1>");

        }
    }
}
