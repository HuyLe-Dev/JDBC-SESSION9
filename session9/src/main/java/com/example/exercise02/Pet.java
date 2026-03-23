package com.example.exercise02;

import java.util.List;
import java.util.Scanner;

public abstract class Pet {
    private String id;
    private String name;
    private int age;

    public Pet() {
    }

    public Pet(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Phương thức trừu tượng: Không có thân hàm, ép buộc lớp con phải ghi đè
    // (@Override)
    public abstract void speak();


    public void inputData(Scanner scanner, List<String> existingIds) {
        // Validate ID
        while (true) {
            System.out.print("Nhập mã thú cưng (Bắt đầu bằng C/D + 3 số): ");
            var inputId = scanner.nextLine().trim();
            if (inputId.matches("^[CD]\\d{3}$")) {
                if (existingIds != null && existingIds.contains(inputId)) {
                    System.out.println("❌ Lỗi: Mã thú cưng đã tồn tại!");
                } else {
                    this.id = inputId;
                    break;
                }
            } else {
                System.out.println("❌ Lỗi: Định dạng không hợp lệ (Ví dụ: C123, D001).");
            }
        }

        // Validate Name
        while (true) {
            System.out.print("Nhập tên thú cưng (20-50 ký tự): ");
            var inputName = scanner.nextLine().trim();
            if (inputName.length() >= 20 && inputName.length() <= 50) {
                this.name = inputName;
                break;
            }
            System.out.println("❌ Lỗi: Tên phải có độ dài từ 20 đến 50 ký tự.");
        }

        // Validate Age
        while (true) {
            System.out.print("Nhập tuổi: ");
            try {
                var inputAge = Integer.parseInt(scanner.nextLine().trim());
                if (inputAge > 0) {
                    this.age = inputAge;
                    break;
                }
                System.out.println("❌ Lỗi: Tuổi phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Lỗi: Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    public void displayData() {
        System.out.printf("Mã: %-6s | Tên: %-25s | Tuổi: %d%n", id, name, age);
    }
}