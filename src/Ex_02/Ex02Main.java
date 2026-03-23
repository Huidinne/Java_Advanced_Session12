package Ex_02;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex02Main {
    public static void main(String[] args) {
        VitalSignsService service = new VitalSignsService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            int patientId = ConsoleInput.readInt(scanner, "Mã bệnh nhân: ");
            double temperature = ConsoleInput.readDouble(scanner, "Nhiệt độ: ");
            int heartRate = ConsoleInput.readInt(scanner, "Nhịp tim: ");

            int affected = service.updateVitals(connection, patientId, temperature, heartRate);
            if (affected > 0) {
                System.out.println("Cập nhật thành công.");
            } else {
                System.out.println("Không tìm thấy bệnh nhân cần cập nhật.");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }
}
