package bai1;

public abstract class Staff implements ICapability {
    protected int id;
    protected String name;
    protected double baseSalary;

    public Staff(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract double calculateTotalSalary();

    public void showInfo() {
        System.out.printf("ID: %-4d | Tên: %-20s | Loại: %-12s | Tổng lương: %,.0f đ%n",
                id, name, getClass().getSimpleName(), calculateTotalSalary());
    }
}
