package bai2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Asset> assets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu
        assets.add(new Computer("PC-001", "Dell Latitude 5540",  25_000_000, "16GB DDR5", "Intel Core i7-1365U", 2));
        assets.add(new Computer("PC-002", "MacBook Pro M3",      45_000_000, "18GB Unified", "Apple M3 Pro",     1));
        assets.add(new NetworkDevice("SW-001", "Cisco Catalyst 2960", 18_000_000, 24, 3));
        assets.add(new NetworkDevice("RT-001", "Cisco ASR 1001",      35_000_000,  8, 2));

        int choice;
        do {
            printMenu();
            choice = readInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> addAsset();
                case 2 -> showReport();
                case 3 -> searchMenu();
                case 4 -> updatePrice();
                case 5 -> System.out.println("Tạm biệt! 👋");
                default -> System.out.println("⚠ Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);

        sc.close();
    }

    // ─────────────────────────────
    // 1. NHẬP TÀI SẢN
    // ─────────────────────────────
    static void addAsset() {
        System.out.println("\n[NHẬP TÀI SẢN]");
        System.out.println("1. Máy tính (Computer)");
        System.out.println("2. Thiết bị mạng (NetworkDevice)");
        int type = readInt("Chọn loại: ");

        System.out.print("Mã tài sản   : "); String code = sc.nextLine().trim().toUpperCase();
        if (assets.stream().anyMatch(a -> a.getAssetCode().equals(code))) {
            System.out.println("⚠ Mã tài sản đã tồn tại!"); return;
        }
        System.out.print("Tên tài sản  : "); String name = sc.nextLine().trim();
        double price = readDouble("Giá mua (đ)  : ");
        int years    = readInt("Số năm SD    : ");

        if (type == 1) {
            System.out.print("RAM          : "); String ram = sc.nextLine().trim();
            System.out.print("CPU          : "); String cpu = sc.nextLine().trim();
            assets.add(new Computer(code, name, price, ram, cpu, years));
        } else if (type == 2) {
            int ports = readInt("Số cổng      : ");
            assets.add(new NetworkDevice(code, name, price, ports, years));
        } else {
            System.out.println("⚠ Loại không hợp lệ!"); return;
        }
        System.out.println("✅ Đã thêm tài sản " + code);
    }

    // ─────────────────────────────
    // 2. BÁO CÁO — dùng đa hình
    // ─────────────────────────────
    static void showReport() {
        System.out.println("\n[BÁO CÁO TÀI SẢN]");
        System.out.println("═".repeat(90));
        if (assets.isEmpty()) { System.out.println("(Danh sách trống)"); return; }

        for (Asset a : assets) {
            showValue(a);              // Đa hình: gọi qua tham số Asset
            System.out.println("─".repeat(90));
        }

        double totalPurchase = assets.stream().mapToDouble(Asset::getPurchasePrice).sum();
        double totalMarket   = assets.stream().mapToDouble(Asset::getMarketValue).sum();
        System.out.printf("Tổng giá gốc   : %,.0f đ%n", totalPurchase);
        System.out.printf("Tổng hiện tại  : %,.0f đ%n", totalMarket);
        System.out.printf("Tổng khấu hao  : %,.0f đ%n", totalPurchase - totalMarket);
    }

    // Đa hình — nhận bất kỳ Asset nào
    static void showValue(Asset a) {
        a.showInfo();
    }

    // ─────────────────────────────
    // 3. TÌM KIẾM — OVERLOADING
    // ─────────────────────────────
    static void searchMenu() {
        System.out.println("\n[TÌM KIẾM]");
        System.out.println("1. Tìm theo mã tài sản (String)");
        System.out.println("2. Tìm giá mua lớn hơn ngưỡng (double)");
        int choice = readInt("Chọn: ");

        if (choice == 1) {
            System.out.print("Nhập mã: "); String code = sc.nextLine().trim().toUpperCase();
            search(code);                    // Overloading — search(String)
        } else if (choice == 2) {
            double threshold = readDouble("Ngưỡng giá (đ): ");
            search(threshold);               // Overloading — search(double)
        }
    }

    // Overloading 1: tìm theo mã (String)
    static void search(String code) {
        System.out.println("\n→ Gọi search(String code):");
        boolean found = false;
        for (Asset a : assets) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                a.showInfo(); found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy mã: " + code);
    }

    // Overloading 2: tìm theo giá (double)
    static void search(double minPrice) {
        System.out.printf("%n→ Gọi search(double minPrice = %,.0f đ):%n", minPrice);
        boolean found = false;
        for (Asset a : assets) {
            if (a.getPurchasePrice() > minPrice) {
                a.showInfo(); found = true;
            }
        }
        if (!found) System.out.printf("Không có tài sản nào có giá mua > %,.0f đ%n", minPrice);
    }

    // ─────────────────────────────
    // 4. SỬA GIÁ MUA
    // ─────────────────────────────
    static void updatePrice() {
        System.out.println("\n[SỬA GIÁ MUA]");
        System.out.print("Nhập mã tài sản: "); String code = sc.nextLine().trim().toUpperCase();

        Asset target = assets.stream()
                .filter(a -> a.getAssetCode().equals(code))
                .findFirst().orElse(null);

        if (target == null) { System.out.println("⚠ Không tìm thấy mã " + code); return; }

        System.out.printf("Tìm thấy: %s — Giá hiện tại: %,.0f đ%n",
                target.getName(), target.getPurchasePrice());

        double newPrice = readDouble("Giá mua mới (đ): ");
        target.setPurchasePrice(newPrice);
        System.out.printf("✅ Đã cập nhật giá mua %s → %,.0f đ%n", code, newPrice);
    }

    // ─────────────────────────────
    // HELPERS
    // ─────────────────────────────
    static void printMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║     HỆ THỐNG TECHASSET       ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Nhập tài sản             ║");
        System.out.println("║  2. Xuất báo cáo             ║");
        System.out.println("║  3. Tìm kiếm (Overloading)   ║");
        System.out.println("║  4. Sửa giá mua              ║");
        System.out.println("║  5. Thoát                    ║");
        System.out.println("╚══════════════════════════════╝");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("⚠ Vui lòng nhập số nguyên!"); }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v < 0) { System.out.println("⚠ Giá trị phải >= 0!"); continue; }
                return v;
            } catch (NumberFormatException e) { System.out.println("⚠ Vui lòng nhập số hợp lệ!"); }
        }
    }
}
