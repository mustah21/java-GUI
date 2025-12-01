package java7_2.Dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java7_2.Datasource.MariaDbConnection;


public class CurrencyDao {

    public List<String> getAllAbbreviations() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT abbreviation FROM currencies";
        Connection conn = MariaDbConnection.getConnection();
        try (
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(rs.getString("abbreviation"));
            }
        } catch (SQLException e) {
            System.err.println("Database error");
        }
        return list;
    }


    public double getRate(String abbreviation) {
        String sql = "select rate from currencies where abbreviation = ?";
        Connection connection = MariaDbConnection.getConnection();

        try (PreparedStatement ps = connection.prepareStatement((sql))) {

            ps.setString(1, abbreviation);
            ResultSet resultSet = ps.executeQuery();
            if (resultSet.next()) {
                double rate = resultSet.getDouble("rate");
                System.out.println("Rate found for " + abbreviation + ": " + rate);
                return rate;
            } else {
                System.err.println("Currency not found in DB: " + abbreviation);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }


}
