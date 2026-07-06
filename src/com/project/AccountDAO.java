package com.project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    // Login using PIN
    public ResultSet login(int pin) {

        ResultSet rs = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM account WHERE pin=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, pin);

            rs = ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    // Update Balance
    public void updateBalance(double balance, int pin) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE account SET balance=? WHERE pin=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setDouble(1, balance);
            ps.setInt(2, pin);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance Updated Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Change PIN
    public void changePin(int oldPin, int newPin) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE account SET pin=? WHERE pin=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, newPin);
            ps.setInt(2, oldPin);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("PIN Changed Successfully");
            } else {
                System.out.println("Old PIN Incorrect");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}