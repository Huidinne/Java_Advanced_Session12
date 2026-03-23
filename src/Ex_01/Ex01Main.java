package Ex_01;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Ex01Main {
    public static void main(String[] args) {
        DoctorAuthService authService = new DoctorAuthService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            String doctorCode = ConsoleInput.readRequired(scanner, "Mã bác sĩ: ");
            String password = ConsoleInput.readRequired(scanner, "Mật khẩu: ");

            boolean success = authService.login(connection, doctorCode, password);
            if (success) {
                System.out.println("Đăng nhập thành công.");
            } else {
                System.out.println("Sai mã bác sĩ hoặc mật khẩu.");
            }
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }
}
