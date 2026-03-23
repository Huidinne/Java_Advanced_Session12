package Ex_01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DoctorAuthService {
    public boolean login(Connection connection, String doctorCode, String password) throws SQLException {
        String sql = "SELECT 1 FROM Doctors WHERE code = ? AND pass = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, doctorCode);
            statement.setString(2, password);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }
}
