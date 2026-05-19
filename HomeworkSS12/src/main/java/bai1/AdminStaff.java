package bai1;

public class AdminStaff extends Staff {
    private double bonus;

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        double salary = calculateTotalSalary();
        if (salary >= 20_000_000)
            System.out.println(name + " → Hiệu suất: Xuất sắc ⭐");
        else if (salary >= 13_000_000)
            System.out.println(name + " → Hiệu suất: Tốt ✅");
        else
            System.out.println(name + " → Hiệu suất: Trung bình 📋");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("         Lương cơ bản: %,.0f đ | Thưởng: %,.0f đ%n",
                baseSalary, bonus);
    }
}
