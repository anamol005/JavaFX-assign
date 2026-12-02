package assign_7_2.dao;

import assign_7_2.datasource.MariaDbConnection;
import java.sql.*;

public class CurrencyDao {

    public double getRate(String abbreviation) throws SQLException {
        Connection conn = MariaDbConnection.getConnection();

        if (conn == null) {
            throw new SQLException("Database connection failed.");
        }

        String sql = "SELECT rate FROM Currency WHERE abbreviation=?";
        double rate = 0.0;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, abbreviation);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            rate = rs.getDouble(1);
        } else {
            throw new SQLException("Currency not found.");
        }

        rs.close();
        ps.close();

        return rate;
    }
}
