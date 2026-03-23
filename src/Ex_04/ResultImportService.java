package Ex_04;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class ResultImportService {
    public void importNaive(Connection connection, List<TestResult> list) throws SQLException {
        for (TestResult testResult : list) {
            String sql = "INSERT INTO Results(data) VALUES('" + testResult.getData().replace("'", "''") + "')";
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate(sql);
            }
        }
    }

    public void importOptimized(Connection connection, List<TestResult> list) throws SQLException {
        String sql = "INSERT INTO Results(data) VALUES(?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (TestResult testResult : list) {
                statement.setString(1, testResult.getData());
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }
}
