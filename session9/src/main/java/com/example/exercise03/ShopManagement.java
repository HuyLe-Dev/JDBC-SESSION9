package com.example.exercise03;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class ShopManagement {
    private static final Categories[] arrCategories = new Categories[100];
    private static final Product[] arrProduct = new Product[100];

    // Track pointer của mảng (tương đương arr.length trong JS nếu là mảng động)
    private static int indexCategories = 0;
    private static int indexProducts = 0;

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var isRunning = true;

        while (isRunning) {
            System.out.println("\n******************** SHOP MENU ********************");
            System.out.println("1. Quản lý danh mục sản phẩm");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> manageCategories(scanner);
                    case 2 -> manageProducts(scanner);
                    case 3 -> {
                        System.out.println("👋 Tạm biệt!");
                        isRunning = false;
                    }
                    default -> System.out.println("❌ Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số.");
            }
        }
        scanner.close();
    }

    // ================= CATEGORIES MANAGEMENT =================
    private static void manageCategories(Scanner scanner) {
        var isBack = false;
        while (!isBack) {
            System.out.println("\n******************** CATEGORIES MENU ********************");
            System.out.println("1. Nhập thông tin các danh mục");
            System.out.println("2. Hiển thị thông tin các danh mục");
            System.out.println("3. Cập nhật thông tin danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Cập nhật trạng thái danh mục");
            System.out.println("6. Quay lại");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> {
                        System.out.print("Nhập số danh mục muốn thêm: ");
                        int n = Integer.parseInt(scanner.nextLine().trim());
                        for (int i = 0; i < n; i++) {
                            if (indexCategories >= 100) {
                                System.out.println("⚠️ Bộ nhớ đầy (100). Không thể thêm.");
                                break;
                            }
                            System.out.println("--- Nhập danh mục thứ " + (i + 1) + " ---");
                            Categories cat = new Categories();
                            cat.inputData(scanner, arrCategories, indexCategories);
                            arrCategories[indexCategories++] = cat;
                        }
                    }
                    case 2 -> Arrays.stream(arrCategories).limit(indexCategories).forEach(Categories::displayData);
                    case 3 -> {
                        System.out.print("Nhập mã Danh mục cần cập nhật: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        var target = Arrays.stream(arrCategories).limit(indexCategories)
                                .filter(c -> c.getCatalogId() == id).findFirst();
                        if (target.isPresent()) {
                            System.out.println("Nhập dữ liệu mới (ID sẽ được giữ nguyên):");
                            target.get().inputData(scanner, arrCategories, indexCategories);
                            target.get().setCatalogId(id); // Ép giữ lại ID cũ
                        } else {
                            System.out.println("❌ Không tìm thấy danh mục.");
                        }
                    }
                    case 4 -> {
                        System.out.print("Nhập mã Danh mục cần xóa: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        int foundIdx = -1;
                        for (int i = 0; i < indexCategories; i++) {
                            if (arrCategories[i].getCatalogId() == id) {
                                foundIdx = i;
                                break;
                            }
                        }

                        if (foundIdx != -1) {
                            // Check Ràng buộc: Có product nào thuộc về Category này không?
                            boolean isUsed = Arrays.stream(arrProduct).limit(indexProducts)
                                    .anyMatch(p -> p.getCatalogId() == id);

                            if (isUsed) {
                                System.out.println("❌ KHÔNG THỂ XÓA: Danh mục này đang chứa sản phẩm!");
                            } else {
                                // Logic xóa mảng tĩnh: Dịch trái (Shift Left)
                                for (int i = foundIdx; i < indexCategories - 1; i++) {
                                    arrCategories[i] = arrCategories[i + 1];
                                }
                                arrCategories[--indexCategories] = null;
                                System.out.println("✅ Xóa thành công.");
                            }
                        } else {
                            System.out.println("❌ Không tìm thấy danh mục.");
                        }
                    }
                    case 5 -> {
                        System.out.print("Nhập mã Danh mục cần cập nhật trạng thái: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        Arrays.stream(arrCategories).limit(indexCategories)
                                .filter(c -> c.getCatalogId() == id)
                                .findFirst()
                                .ifPresentOrElse(
                                        c -> {
                                            c.setCatalogStatus(!c.isCatalogStatus());
                                            System.out.println("✅ Đã đảo trạng thái.");
                                        },
                                        () -> System.out.println("❌ Không tìm thấy mã."));
                    }
                    case 6 -> isBack = true;
                }
            } catch (Exception e) {
                System.out.println("❌ Lỗi dữ liệu nhập.");
            }
        }
    }

    // ================= PRODUCTS MANAGEMENT =================
    private static void manageProducts(Scanner scanner) {
        var isBack = false;
        while (!isBack) {
            System.out.println("\n******************** PRODUCT MANAGEMENT ********************");
            System.out.println("1. Nhập thông tin các sản phẩm");
            System.out.println("2. Hiển thị thông tin các sản phẩm");
            System.out.println("3. Sắp xếp các sản phẩm theo giá");
            System.out.println("4. Cập nhật thông tin sản phẩm theo mã");
            System.out.println("5. Xóa sản phẩm theo mã");
            System.out.println("6. Tìm kiếm sản phẩm theo tên");
            System.out.println("7. Tìm kiếm sản phẩm trong khoảng giá");
            System.out.println("8. Quay lại");
            System.out.print("Lựa chọn: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> {
                        System.out.print("Nhập số sản phẩm muốn thêm: ");
                        int n = Integer.parseInt(scanner.nextLine().trim());
                        for (int i = 0; i < n; i++) {
                            if (indexProducts >= 100)
                                break;
                            System.out.println("--- Nhập sản phẩm thứ " + (i + 1) + " ---");
                            Product p = new Product();
                            p.inputData(scanner, arrProduct, indexProducts, arrCategories, indexCategories);
                            arrProduct[indexProducts++] = p;
                        }
                    }
                    case 2 -> Arrays.stream(arrProduct).limit(indexProducts).forEach(Product::displayData);
                    case 3 -> {
                        // Sắp xếp mảng tĩnh một phần (từ 0 đến indexProducts) bằng Comparator
                        Arrays.sort(arrProduct, 0, indexProducts, Comparator.comparingDouble(Product::getPrice));
                        System.out.println("✅ Đã sắp xếp tăng dần theo giá.");
                        Arrays.stream(arrProduct).limit(indexProducts).forEach(Product::displayData);
                    }
                    case 4 -> {
                        System.out.print("Nhập mã SP cần cập nhật: ");
                        var id = scanner.nextLine().trim();
                        var target = Arrays.stream(arrProduct).limit(indexProducts)
                                .filter(p -> p.getProductId().equalsIgnoreCase(id)).findFirst();
                        if (target.isPresent()) {
                            // Bài không yêu cầu form update riêng, dùng tạm inputData (đúng ra update không
                            // nên hỏi lại mã SP)
                            System.out.println("Cập nhật (Bạn cần nhập lại toàn bộ thông tin mới):");
                            target.get().inputData(scanner, arrProduct, indexProducts, arrCategories, indexCategories);
                        } else {
                            System.out.println("❌ Không tìm thấy mã SP.");
                        }
                    }
                    case 5 -> {
                        System.out.print("Nhập mã SP cần xóa: ");
                        var id = scanner.nextLine().trim();
                        int foundIdx = -1;
                        for (int i = 0; i < indexProducts; i++) {
                            if (arrProduct[i].getProductId().equalsIgnoreCase(id)) {
                                foundIdx = i;
                                break;
                            }
                        }
                        if (foundIdx != -1) {
                            for (int i = foundIdx; i < indexProducts - 1; i++) {
                                arrProduct[i] = arrProduct[i + 1];
                            }
                            arrProduct[--indexProducts] = null;
                            System.out.println("✅ Xóa thành công.");
                        } else {
                            System.out.println("❌ Không tìm thấy SP.");
                        }
                    }
                    case 6 -> {
                        System.out.print("Nhập tên SP cần tìm: ");
                        var name = scanner.nextLine().trim().toLowerCase();
                        Arrays.stream(arrProduct).limit(indexProducts)
                                .filter(p -> p.getProductName().toLowerCase().contains(name))
                                .forEach(Product::displayData);
                    }
                    case 7 -> {
                        System.out.print("Nhập giá từ (a): ");
                        float a = Float.parseFloat(scanner.nextLine().trim());
                        System.out.print("Nhập giá đến (b): ");
                        float b = Float.parseFloat(scanner.nextLine().trim());
                        Arrays.stream(arrProduct).limit(indexProducts)
                                .filter(p -> p.getPrice() >= a && p.getPrice() <= b)
                                .forEach(Product::displayData);
                    }
                    case 8 -> isBack = true;
                }
            } catch (Exception e) {
                System.out.println("❌ Lỗi thao tác.");
            }
        }
    }
}
