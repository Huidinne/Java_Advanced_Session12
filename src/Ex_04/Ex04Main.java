package Ex_04;

import common.ConsoleInput;
import common.DatabaseConnector;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ex04Main {
    public static void main(String[] args) {
        ResultImportService service = new ResultImportService();

        try (Scanner scanner = new Scanner(System.in);
                Connection connection = DatabaseConnector.getConnection()) {

            int size = ConsoleInput.readInt(scanner, "Số kết quả cần nạp: ");
            List<TestResult> list = new ArrayList<>();
            for (int i = 1; i <= size; i++) {
                String data = "blood_result_" + i;
                list.add(new TestResult(data));
            }

            long startNaive = System.currentTimeMillis();
            service.importNaive(connection, list);
            long naiveMs = System.currentTimeMillis() - startNaive;

            long startOptimized = System.currentTimeMillis();
            service.importOptimized(connection, list);
            long optimizedMs = System.currentTimeMillis() - startOptimized;

            System.out.println("Thời gian cách cũ: " + naiveMs + " ms");
            System.out.println("Thời gian cách tối ưu: " + optimizedMs + " ms");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối hoặc truy vấn: " + e.getMessage());
        }
    }
}
