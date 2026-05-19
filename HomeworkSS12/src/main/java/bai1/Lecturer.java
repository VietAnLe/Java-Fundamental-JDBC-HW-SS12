package bai1;

public class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public int getTeachingHours() { return teachingHours; }
    public void setTeachingHours(int teachingHours) { this.teachingHours = teachingHours; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200_000);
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
        System.out.printf("         Lương cơ bản: %,.0f đ | Giờ dạy: %d × 200.000 = %,.0f đ%n",
                baseSalary, teachingHours, teachingHours * 200_000.0);
    }
}
