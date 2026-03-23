package com.example.exercise02;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetManagement {
    private static final List<Pet> pets = new ArrayList<>();

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var isRunning = true;

        while (isRunning) {
            displayMenu();
            try {
                var choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> displayPets();
                    case 2 -> addPet(scanner);
                    case 3 -> callSound();
                    case 4 -> deletePet(scanner);
                    case 5 -> searchPet(scanner);
                    case 6 -> {
                        isRunning = false;
                        System.out.println("👋 Đã thoát chương trình!");
                    }
                    default -> System.out.println("❌ Lựa chọn không hợp lệ (1-6).");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Lỗi: Vui lòng nhập một số hợp lệ.");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n******************** QUẢN LÝ THÚ CƯNG ********************");
        System.out.println("1. Hiển thị danh sách thú cưng");
        System.out.println("2. Thêm thú cưng");
        System.out.println("3. Gọi tiếng kêu");
        System.out.println("4. Xóa thú cưng");
        System.out.println("5. Tìm thú cưng theo tên");
        System.out.println("6. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static void displayPets() {
        if (pets.isEmpty()) {
            System.out.println("📭 Danh sách trống.");
            return;
        }
        // Method Reference: Rút gọn của `pet -> pet.displayData()`
        pets.forEach(Pet::displayData);
    }

    private static void addPet(Scanner scanner) {
        System.out.println("Chọn loại thú cưng muốn thêm: 1. Chó (Dog) | 2. Mèo (Cat)");
        var type = scanner.nextLine().trim();

        Pet newPet;
        if ("1".equals(type)) {
            newPet = new Dog();
        } else if ("2".equals(type)) {
            newPet = new Cat();
        } else {
            System.out.println("❌ Loại thú cưng không hợp lệ.");
            return;
        }

        // Lấy danh sách ID hiện tại để validate tính duy nhất (Map list Pet -> list ID)
        var existingIds = pets.stream().map(Pet::getId).toList();

        System.out.println("--- Nhập thông tin thú cưng ---");
        newPet.inputData(scanner, existingIds);
        pets.add(newPet);
        System.out.println("✅ Thêm thú cưng thành công!");
    }

    private static void callSound() {
        if (pets.isEmpty()) {
            System.out.println("📭 Không có thú cưng nào để gọi.");
            return;
        }
        // Đa hình thực chiến: Lặp qua mảng kiểu Pet, nhưng chó sẽ sủa và mèo sẽ kêu
        pets.forEach(Pet::speak);
    }

    private static void deletePet(Scanner scanner) {
        System.out.print("Nhập mã thú cưng cần xóa: ");
        var targetId = scanner.nextLine().trim();

        boolean isRemoved = pets.removeIf(pet -> pet.getId().equalsIgnoreCase(targetId));
        if (isRemoved) {
            System.out.println("✅ Đã xóa thú cưng mang mã: " + targetId);
        } else {
            System.out.println("❌ Không tìm thấy thú cưng với mã này.");
        }
    }

    private static void searchPet(Scanner scanner) {
        System.out.print("Nhập tên thú cưng cần tìm: ");
        var keyword = scanner.nextLine().trim().toLowerCase();

        // Sử dụng Stream API tương đương Array.prototype.filter()
        var results = pets.stream()
                .filter(pet -> pet.getName().toLowerCase().contains(keyword))
                .toList();

        if (results.isEmpty()) {
            System.out.println("❌ Không tìm thấy thú cưng nào khớp với tên: " + keyword);
        } else {
            System.out.println("🔍 Kết quả tìm kiếm:");
            results.forEach(Pet::displayData);
        }
    }
}
