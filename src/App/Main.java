
package app;

import service.StudentManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Xem danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> manager.addStudent();
                case 2 -> manager.updateStudent();
                case 3 -> manager.deleteStudent();
                case 4 -> manager.showStudents();
                case 5 -> System.out.println("Thoát...");
                default -> System.out.println("Sai lựa chọn!");
            }
        } while (choice != 5);
    }
}

