package Ex_03;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex03Main {
    public static void main(String[] args) {
        SurgeryFeeService service = new SurgeryFeeService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            int surgeryId = ConsoleInput.readInt(scanner, "Mã phẫu thuật: ");
            BigDecimal totalFee = service.getSurgeryFee(connection, surgeryId);
            System.out.println("Tổng chi phí phẫu thuật: " + totalFee);
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }
}
