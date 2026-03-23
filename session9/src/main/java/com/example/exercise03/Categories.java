package com.example.exercise03;

import java.util.Arrays;
import java.util.Scanner;

public class Categories implements IShop {
    private int catalogId;
    private String catalogName;
    private String descriptions;
    private boolean catalogStatus;

    public Categories() {
    }

    public Categories(int catalogId, String catalogName, String descriptions, boolean catalogStatus) {
        this.catalogId = catalogId;
        this.catalogName = catalogName;
        this.descriptions = descriptions;
        this.catalogStatus = catalogStatus;
    }

    // Getters & Setters
    public int getCatalogId() {
        return catalogId;
    }

    public void setCatalogId(int catalogId) {
        this.catalogId = catalogId;
    }

    public String getCatalogName() {
        return catalogName;
    }

    public void setCatalogName(String catalogName) {
        this.catalogName = catalogName;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public boolean isCatalogStatus() {
        return catalogStatus;
    }

    public void setCatalogStatus(boolean catalogStatus) {
        this.catalogStatus = catalogStatus;
    }

    /**
     * @param index Số lượng danh mục HIỆN CÓ trong mảng (dùng để limit stream,
     *              tránh NullPointerException)
     */
    public void inputData(Scanner scanner, Categories[] arrCategories, int index) {
        // 1. Tự tăng ID: Lấy max ID trong mảng hiện tại + 1. Tương đương
        // arr.reduce((max, c) => max > c.id ? max : c.id, 0)
        this.catalogId = Arrays.stream(arrCategories)
                .limit(index)
                .mapToInt(Categories::getCatalogId)
                .max()
                .orElse(0) + 1;

        // 2. Validate Name
        while (true) {
            System.out.print("Nhập tên danh mục (tối đa 50 ký tự): ");
            var inputName = scanner.nextLine().trim();
            if (inputName.isEmpty() || inputName.length() > 50) {
                System.out.println("❌ Tên không được rỗng và tối đa 50 ký tự.");
                continue;
            }
            // Check Unique: Giống array.some(c => c.name === inputName)
            boolean isExist = Arrays.stream(arrCategories)
                    .limit(index)
                    .anyMatch(c -> c.getCatalogName().equalsIgnoreCase(inputName));
            if (isExist) {
                System.out.println("❌ Tên danh mục đã tồn tại!");
            } else {
                this.catalogName = inputName;
                break;
            }
        }

        // 3. Description
        System.out.print("Nhập mô tả danh mục: ");
        this.descriptions = scanner.nextLine().trim();

        // 4. Status
        while (true) {
            System.out.print("Nhập trạng thái (true - Hoạt động / false - Không hoạt động): ");
            var inputStatus = scanner.nextLine().trim().toLowerCase();
            if (inputStatus.equals("true") || inputStatus.equals("false")) {
                this.catalogStatus = Boolean.parseBoolean(inputStatus);
                break;
            }
            System.out.println("❌ Chỉ nhận 'true' hoặc 'false'.");
        }
    }

    @Override
    public void displayData() {
        System.out.printf("Mã DM: %-5d | Tên: %-20s | Mô tả: %-25s | Trạng thái: %s%n",
                catalogId, catalogName, descriptions, catalogStatus ? "Hoạt động" : "Không HĐ");
    }
}
