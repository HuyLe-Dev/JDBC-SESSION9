package com.example.exercise03;

import java.util.Arrays;
import java.util.Scanner;

public class Product implements IShop {
    private String productId;
    private String productName;
    private float price;
    private String description;
    private int catalogId;
    private int productStatus;

    public Product() {
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public float getPrice() {
        return price;
    }

    public int getCatalogId() {
        return catalogId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProductStatus(int productStatus) {
        this.productStatus = productStatus;
    }

    public void inputData(Scanner scanner, Product[] arrProduct, int indexProduct, Categories[] arrCategories,
            int indexCatalog) {
        // 1. Validate Product ID (Regex)
        while (true) {
            System.out.print("Nhập mã sản phẩm (4 ký tự, bắt đầu bằng C/S/A): ");
            var inputId = scanner.nextLine().trim();
            if (inputId.matches("^[CSA].{3}$")) {
                boolean isExist = Arrays.stream(arrProduct).limit(indexProduct)
                        .anyMatch(p -> p.getProductId().equalsIgnoreCase(inputId));
                if (isExist) {
                    System.out.println("❌ Mã sản phẩm đã tồn tại!");
                } else {
                    this.productId = inputId;
                    break;
                }
            } else {
                System.out.println("❌ Mã không hợp lệ.");
            }
        }

        // 2. Validate Name
        while (true) {
            System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
            var inputName = scanner.nextLine().trim();
            if (inputName.length() >= 10 && inputName.length() <= 50) {
                boolean isExist = Arrays.stream(arrProduct).limit(indexProduct)
                        .anyMatch(p -> p.getProductName().equalsIgnoreCase(inputName));
                if (isExist) {
                    System.out.println("❌ Tên sản phẩm đã tồn tại!");
                } else {
                    this.productName = inputName;
                    break;
                }
            } else {
                System.out.println("❌ Tên phải từ 10-50 ký tự.");
            }
        }

        // 3. Validate Price
        while (true) {
            System.out.print("Nhập giá sản phẩm (> 0): ");
            try {
                var inputPrice = Float.parseFloat(scanner.nextLine().trim());
                if (inputPrice > 0) {
                    this.price = inputPrice;
                    break;
                }
                System.out.println("❌ Giá phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số hợp lệ.");
            }
        }

        System.out.print("Nhập mô tả sản phẩm: ");
        this.description = scanner.nextLine().trim();

        // 4. Chọn CatalogId
        if (indexCatalog == 0) {
            System.out.println("⚠️ Chưa có danh mục nào. Hệ thống gán tạm catalogId = 0.");
            this.catalogId = 0;
        } else {
            System.out.println("--- DANH SÁCH DANH MỤC ---");
            Arrays.stream(arrCategories).limit(indexCatalog).forEach(Categories::displayData);
            while (true) {
                System.out.print("Nhập Mã DM muốn gán cho sản phẩm: ");
                try {
                    int catId = Integer.parseInt(scanner.nextLine().trim());
                    boolean isValidCat = Arrays.stream(arrCategories).limit(indexCatalog)
                            .anyMatch(c -> c.getCatalogId() == catId);
                    if (isValidCat) {
                        this.catalogId = catId;
                        break;
                    }
                    System.out.println("❌ Mã DM không tồn tại trong danh sách.");
                } catch (NumberFormatException e) {
                    System.out.println("❌ Lỗi định dạng số.");
                }
            }
        }

        // 5. Product Status
        while (true) {
            System.out.print("Nhập trạng thái (0: Đang bán, 1: Hết hàng, 2: Không bán): ");
            try {
                var stt = Integer.parseInt(scanner.nextLine().trim());
                if (stt >= 0 && stt <= 2) {
                    this.productStatus = stt;
                    break;
                }
                System.out.println("❌ Chỉ nhận 0, 1 hoặc 2.");
            } catch (Exception e) {
                System.out.println("❌ Lỗi định dạng.");
            }
        }
    }

    @Override
    public void displayData() {
        String sttStr = switch (productStatus) {
            case 0 -> "Đang bán";
            case 1 -> "Hết hàng";
            case 2 -> "Không bán";
            default -> "N/A";
        };
        System.out.printf("Mã SP: %-5s | Tên: %-20s | Giá: %-8.2f | Mã DM: %-3d | Trạng thái: %s%n",
                productId, productName, price, catalogId, sttStr);
    }
}
