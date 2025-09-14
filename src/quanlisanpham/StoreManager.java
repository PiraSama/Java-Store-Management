package quanlisanpham;

import java.util.*;

public class StoreManager {
    private static List<Product> products = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        products.add(new Product(1, "Áo thun", "Thời trang", 100.0, 50, "Áo cotton"));
        products.add(new Product(2, "Quần jeans", "Thời trang", 250.0, 30, "Quần xanh"));
        products.add(new Product(3, "Laptop", "Điện tử", 15000.0, 10, "Dell i5"));
        products.add(new Product(4, "Tai nghe", "Điện tử", 500.0, 40, "Bluetooth"));

        while (true) {
            System.out.println("\n=== Quản Lý Sản Phẩm ===");
            System.out.println("1. Cập nhật sản phẩm");
            System.out.println("2. Hiển thị sản phẩm theo giá/danh mục");
            System.out.println("3. Tính tổng giá trị hàng tồn kho theo danh mục");
            System.out.println("4. Giảm giá sản phẩm");
            System.out.println("5. Đặt hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> updateProduct();
                case 2 -> displayProducts();
                case 3 -> calcInventoryValue();
                case 4 -> applyDiscount();
                case 5 -> orderProduct();
                case 0 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void updateProduct() {
        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
        int id = sc.nextInt(); sc.nextLine();
        for (Product p : products) {
            if (p.getId() == id) {
                System.out.print("Nhập giá mới: ");
                double price = sc.nextDouble(); sc.nextLine();
                System.out.print("Nhập số lượng mới: ");
                int qty = sc.nextInt(); sc.nextLine();
                System.out.print("Nhập mô tả mới: ");
                String desc = sc.nextLine();

                p.setPrice(price);
                p.setQuantity(qty);
                p.setDescription(desc);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    private static void displayProducts() {
        System.out.println("1. Sắp xếp theo giá tăng dần");
        System.out.println("2. Theo danh mục");
        int opt = sc.nextInt(); sc.nextLine();

        if (opt == 1) {
            products.stream()
                    .sorted(Comparator.comparingDouble(Product::getPrice))
                    .forEach(System.out::println);
        } else if (opt == 2) {
            System.out.print("Nhập tên danh mục: ");
            String cat = sc.nextLine();
            products.stream()
                    .filter(p -> p.getCategory().equalsIgnoreCase(cat))
                    .forEach(System.out::println);
        }
    }

    private static void calcInventoryValue() {
        Map<String, Double> categoryValue = new HashMap<>();
        for (Product p : products) {
            categoryValue.put(
                    p.getCategory(),
                    categoryValue.getOrDefault(p.getCategory(), 0.0) + p.getPrice() * p.getQuantity()
            );
        }
        for (var entry : categoryValue.entrySet()) {
            System.out.printf("Danh mục: %s | Tổng giá trị: %.2f\n", entry.getKey(), entry.getValue());
        }
    }

    private static void applyDiscount() {
        System.out.print("Nhập ID sản phẩm muốn giảm giá: ");
        int id = sc.nextInt(); sc.nextLine();
        for (Product p : products) {
            if (p.getId() == id) {
                System.out.print("Nhập % giảm giá: ");
                double percent = sc.nextDouble(); sc.nextLine();
                p.applyDiscount(percent);
                System.out.println("Đã giảm giá thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    private static void orderProduct() {
        System.out.print("Nhập ID sản phẩm muốn mua: ");
        int id = sc.nextInt(); sc.nextLine();
        for (Product p : products) {
            if (p.getId() == id) {
                System.out.print("Nhập số lượng cần mua: ");
                int qty = sc.nextInt(); sc.nextLine();
                if (qty <= p.getQuantity()) {
                    double total = qty * p.getPrice();
                    p.setQuantity(p.getQuantity() - qty);
                    System.out.printf("Đặt hàng thành công! Tổng tiền: %.2f\n", total);
                } else {
                    System.out.println("Không đủ hàng trong kho!");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }
}
