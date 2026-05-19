package bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Staff> staffList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        // Dữ liệu mẫu
        staffList.add(new Lecturer(nextId++, "Trần Thị Lan",    10_000_000, 80));
        staffList.add(new AdminStaff(nextId++, "Nguyễn Văn Bình", 9_000_000, 2_000_000));
        staffList.add(new Lecturer(nextId++, "Lê Minh Khoa",    12_000_000, 60));

        int choice;
        do {
            printMenu();
            choice = readInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> addStaff();
                case 2 -> displayAll();
                case 3 -> updateStaff();
                case 4 -> deleteStaff();
                case 5 -> System.out.println("Tạm biệt! 👋");
                default -> System.out.println("⚠ Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);

        sc.close();
    }

    // ────────────────────────────────
    // 1. THÊM MỚI
    // ────────────────────────────────
    static void addStaff() {
        System.out.println("\n[THÊM MỚI]");
        System.out.println("1. Giảng viên (Lecturer)");
        System.out.println("2. Nhân viên hành chính (AdminStaff)");
        int type = readInt("Chọn loại: ");

        System.out.print("Họ tên     : ");
        String name = sc.nextLine().trim();
        double base = readDouble("Lương cơ bản: ");

        if (type == 1) {
            int hours = readInt("Số giờ dạy : ");
            staffList.add(new Lecturer(nextId++, name, base, hours));
        } else if (type == 2) {
            double bonus = readDouble("Thưởng thêm: ");
            staffList.add(new AdminStaff(nextId++, name, base, bonus));
        } else {
            System.out.println("⚠ Loại không hợp lệ, hủy thao tác.");
            return;
        }
        System.out.println("✅ Đã thêm nhân sự ID #" + (nextId - 1));
    }

    // ────────────────────────────────
    // 2. HIỂN THỊ
    // ────────────────────────────────
    static void displayAll() {
        System.out.println("\n[DANH SÁCH NHÂN SỰ]");
        if (staffList.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        System.out.println("─".repeat(70));
        for (Staff s : staffList) {
            s.showInfo();               // Runtime Polymorphism
            s.checkPerformance();       // ICapability
            System.out.println("─".repeat(70));
        }
    }

    // ────────────────────────────────
    // 3. CẬP NHẬT
    // ────────────────────────────────
    static void updateStaff() {
        System.out.println("\n[CẬP NHẬT]");
        int id = readInt("Nhập ID cần sửa: ");
        Staff target = findById(id);

        if (target == null) {
            System.out.println("⚠ Không tìm thấy ID " + id);
            return;
        }

        System.out.println("Tìm thấy: " + target.getName() + " — nhập thông tin mới (Enter để giữ nguyên):");

        System.out.print("Họ tên [" + target.name + "]: ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) target.name = newName;

        System.out.print("Lương cơ bản [" + (long)target.baseSalary + "]: ");
        String baseInput = sc.nextLine().trim();
        if (!baseInput.isEmpty()) {
            try { target.baseSalary = Double.parseDouble(baseInput); }
            catch (NumberFormatException e) { System.out.println("⚠ Giá trị không hợp lệ, giữ nguyên."); }
        }

        if (target instanceof Lecturer lec) {
            System.out.print("Số giờ dạy [" + lec.getTeachingHours() + "]: ");
            String hoursInput = sc.nextLine().trim();
            if (!hoursInput.isEmpty()) {
                try { lec.setTeachingHours(Integer.parseInt(hoursInput)); }
                catch (NumberFormatException e) { System.out.println("⚠ Giá trị không hợp lệ, giữ nguyên."); }
            }
        } else if (target instanceof AdminStaff adm) {
            System.out.print("Thưởng thêm [" + (long)adm.getBonus() + "]: ");
            String bonusInput = sc.nextLine().trim();
            if (!bonusInput.isEmpty()) {
                try { adm.setBonus(Double.parseDouble(bonusInput)); }
                catch (NumberFormatException e) { System.out.println("⚠ Giá trị không hợp lệ, giữ nguyên."); }
            }
        }
        System.out.println("✅ Đã cập nhật thông tin ID #" + id);
    }

    // ────────────────────────────────
    // 4. XÓA
    // ────────────────────────────────
    static void deleteStaff() {
        System.out.println("\n[XÓA]");
        int id = readInt("Nhập ID cần xóa: ");
        Staff target = findById(id);

        if (target == null) {
            System.out.println("⚠ Không tìm thấy ID " + id);
            return;
        }

        System.out.print("Xác nhận xóa \"" + target.getName() + "\"? (y/n): ");
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("y")) {
            staffList.remove(target);
            System.out.println("🗑️ Đã xóa nhân sự ID #" + id);
        } else {
            System.out.println("Hủy thao tác xóa.");
        }
    }

    // ────────────────────────────────
    // HELPERS
    // ────────────────────────────────
    static void printMenu() {
        System.out.println("\n╔══════════════════════════╗");
        System.out.println("║   HỆ THỐNG EDUCAREER     ║");
        System.out.println("╠══════════════════════════╣");
        System.out.println("║  1. Thêm nhân sự         ║");
        System.out.println("║  2. Hiển thị danh sách   ║");
        System.out.println("║  3. Cập nhật             ║");
        System.out.println("║  4. Xóa                  ║");
        System.out.println("║  5. Thoát                ║");
        System.out.println("╚══════════════════════════╝");
    }

    static Staff findById(int id) {
        for (Staff s : staffList)
            if (s.getId() == id) return s;
        return null;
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
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val < 0) { System.out.println("⚠ Giá trị phải >= 0!"); continue; }
                return val;
            } catch (NumberFormatException e) { System.out.println("⚠ Vui lòng nhập số hợp lệ!"); }
        }
    }
}
