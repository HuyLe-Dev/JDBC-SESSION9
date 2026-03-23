package com.example.exercise01;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManagement {
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var isRunning = true;

        while (isRunning) {
            displayMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                // Enhanced Switch Expression (Java 14+) - Cú pháp ngắn gọn, không cần 'break'
                switch (choice) {
                    case 1 -> displayStudents();
                    case 2 -> addStudents(scanner);
                    case 3 -> updateStudent(scanner);
                    case 4 -> deleteStudent(scanner);
                    case 5 -> searchStudent(scanner);
                    case 6 -> {
                        isRunning = false;
                        System.out.println("Đã thoát chương trình.");
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi định dạng: Vui lòng nhập một số hợp lệ.");
            }
        }
        scanner.close(); 
    }

    private static void displayMenu() {
        System.out.println("\n********************QUẢN LÝ SINH VIÊN********************");
        System.out.println("1. Hiển thị danh sách sinh viên");
        System.out.println("2. Thêm sinh viên");
        System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
        System.out.println("4. Xóa sinh viên theo mã sinh viên");
        System.out.println("5. Tìm sinh viên theo tên sinh viên");
        System.out.println("6. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }
        // Method Reference (giống truyền hàm callback ẩn danh trong JS)
        students.forEach(Student::displayData);
    }

    private static void addStudents(Scanner scanner) {
        System.out.print("Nhập số lượng sinh viên muốn thêm: ");
        int count = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("--- Nhập thông tin cho sinh viên thứ " + (i + 1) + " ---");
            var student = new Student();
            student.inputData(scanner);
            students.add(student);
        }
        System.out.println("Đã thêm thành công " + count + " sinh viên.");
    }

    private static void updateStudent(Scanner scanner) {
        System.out.print("Nhập mã sinh viên cần cập nhật: ");
        var targetId = scanner.nextLine();

        // Sử dụng Optional để xử lý null an toàn
        findById(targetId).ifPresentOrElse(
                student -> {
                    System.out.println("Tìm thấy sinh viên. Nhập thông tin cập nhật mới:");
                    student.inputData(scanner);
                    // Ghi đè lại mã sinh viên bằng mã cũ trong trường hợp user vô tình nhập sai lúc update
                    student.setStudentId(targetId); 
                    System.out.println("Cập nhật thành công!");
                },
                () -> System.out.println("Mã sinh viên không tồn tại.")
        );
    }

    private static void deleteStudent(Scanner scanner) {
        System.out.print("Nhập mã sinh viên cần xóa: ");
        var targetId = scanner.nextLine();

        // Xóa phần tử thỏa mãn điều kiện, trả về true nếu xóa thành công
        boolean isRemoved = students.removeIf(s -> s.getStudentId().equals(targetId));
        
        if (isRemoved) {
            System.out.println("Xóa thành công.");
        } else {
            System.out.println("Mã sinh viên không tồn tại.");
        }
    }

    private static void searchStudent(Scanner scanner) {
        System.out.print("Nhập tên sinh viên cần tìm: ");
        var keyword = scanner.nextLine().toLowerCase();

        // Sử dụng Stream API (Java 8+) kết hợp với toList() (Java 16+)
        var results = students.stream()
                .filter(s -> s.getStudentName().toLowerCase().contains(keyword))
                .toList();

        if (results.isEmpty()) {
            System.out.println("Không tìm thấy sinh viên nào phù hợp.");
        } else {
            results.forEach(Student::displayData);
            System.out.println("=> Tổng số lượng tìm thấy: " + results.size());
        }
    }

    // Tách riêng logic tìm kiếm thành Helper method trả về Optional
    private static Optional<Student> findById(String id) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst();
    }
}