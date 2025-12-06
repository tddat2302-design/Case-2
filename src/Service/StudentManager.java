package service;

import model.Student;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(scanner.nextLine());

        students.add(new Student(id, name, age));
        System.out.println(">>> Thêm thành công!");
    }

    public void updateStudent() {
        System.out.print("Nhập ID cần sửa: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                System.out.print("Tên mới: ");
                s.name = scanner.nextLine();
                System.out.print("Tuổi mới: ");
                s.age = Integer.parseInt(scanner.nextLine());
                System.out.println(">>> Sửa thành công!");
                return;
            }
        }
        System.out.println(">>> Không tìm thấy ID!");
    }

    public void deleteStudent() {
        System.out.print("Nhập ID cần xóa: ");
        String id = scanner.nextLine();

        for (Student s : students) {
            if (s.id.equals(id)) {
                students.remove(s);
                System.out.println(">>> Xóa thành công!");
                return;
            }
        }
        System.out.println(">>> Không tìm thấy ID!");
    }

    public void showStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
