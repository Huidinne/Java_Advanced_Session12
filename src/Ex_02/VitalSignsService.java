package Ex_02;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VitalSignsService {
    public int updateVitals(Connection connection, int patientId, double temperature, int heartRate)
            throws SQLException {
        String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, temperature);
            statement.setInt(2, heartRate);
            statement.setInt(3, patientId);
            return statement.executeUpdate();
        }
    }
}
