package Ex_03;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class SurgeryFeeService {
    public BigDecimal getSurgeryFee(Connection connection, int surgeryId) throws SQLException {
        String callSql = "{call GET_SURGERY_FEE(?, ?)}";

        try (CallableStatement callableStatement = connection.prepareCall(callSql)) {
            callableStatement.setInt(1, surgeryId);
            callableStatement.registerOutParameter(2, Types.DECIMAL);
            callableStatement.execute();
            return callableStatement.getBigDecimal(2);
        }
    }
}
