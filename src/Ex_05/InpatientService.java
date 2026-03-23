package Ex_05;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class InpatientService {
    public List<Patient> getAllPatients(Connection connection) throws SQLException {
        String sql = "SELECT id, name, age, department FROM Inpatients ORDER BY id";
        List<Patient> list = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                list.add(new Patient(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("age"),
                        resultSet.getString("department")));
            }
        }
        return list;
    }

    public int addPatient(Connection connection, String name, int age, String department, String disease,
            int admissionDays) throws SQLException {
        String sql = "INSERT INTO Inpatients(name, age, department, disease, admission_days) VALUES(?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, age);
            statement.setString(3, department);
            statement.setString(4, disease);
            statement.setInt(5, admissionDays);
            return statement.executeUpdate();
        }
    }

    public int updateDiseaseById(Connection connection, int patientId, String disease) throws SQLException {
        String sql = "UPDATE Inpatients SET disease = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, disease);
            statement.setInt(2, patientId);
            return statement.executeUpdate();
        }
    }

    public BigDecimal calculateDischargeFee(Connection connection, int patientId) throws SQLException {
        String callSql = "{call CALCULATE_DISCHARGE_FEE(?, ?)}";

        try (CallableStatement callableStatement = connection.prepareCall(callSql)) {
            callableStatement.setInt(1, patientId);
            callableStatement.registerOutParameter(2, Types.DECIMAL);
            callableStatement.execute();
            return callableStatement.getBigDecimal(2);
        }
    }
}
