package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Staffmodel;

public class StaffService {

    String insert = "insert into stafftable(staffid,staffname,staffrole,staffpassword,staffemail)"
            + "value(?,?,?,?,?)";
    String check = "select * from stafftable where staffid=?";

    String login = "select * from stafftable where staffid=? and staffpassword=?";

    String details = "select * from stafftable where staffid=?";

    Dbconnection calldb = new Dbconnection();

    Connection conn = calldb.dbconnection();

    public String staffregisterlogic(Staffmodel staff) {

        String result = null;

        try {

            PreparedStatement checkps = conn.prepareStatement(check);

            checkps.setString(1, staff.getStaffid());

            ResultSet rs = checkps.executeQuery();

            if (rs.next()) {

                result = "Staff ID already exist, try another id";

            } else {

                PreparedStatement ps = conn.prepareStatement(insert);

                ps.setString(1, staff.getStaffid());
                ps.setString(2, staff.getStaffname());
                ps.setString(3, staff.getStaffrole());
                ps.setString(4, staff.getStaffpassword());
                ps.setString(5, staff.getStaffemail());

                int row = ps.executeUpdate();

                if (row == 1) {

                    System.out.println("Staff register successfull");

                    result = "Staff register successfull";
                }

            }

        } catch (SQLException e) {
             System.out.println(e.getMessage());

            result = e.getMessage();

        }

        return result;

    }

    public String stafflogiclogin(Staffmodel staff) {

        String response = null;

        try {

            PreparedStatement ps = conn.prepareStatement(login);

            ps.setString(1, staff.getStaffid());

            ps.setString(2, staff.getStaffpassword());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                response = "Login successful";

            } else {

                response = "Login failed";

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

            response = e.getMessage();

        }

        return response;

    }

    public Staffmodel staffdetailslogic(String id) {

        Staffmodel staff = null;

        try {

            PreparedStatement ps = conn.prepareStatement(details);

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                staff = new Staffmodel();
                staff.setStaffid(rs.getString("staffid"));
                staff.setStaffname(rs.getString("staffname"));
                staff.setStaffrole(rs.getString("staffrole"));
                staff.setStaffpassword(rs.getString("staffpassword"));
                staff.setStaffemail(rs.getString("staffemail"));
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return staff;

    }

}
