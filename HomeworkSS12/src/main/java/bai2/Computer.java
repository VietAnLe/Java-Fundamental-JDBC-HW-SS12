package bai2;

public class Computer extends Asset {
    private String ram;
    private String cpu;
    private int yearsUsed;

    public Computer(String assetCode, String name, double purchasePrice,
                    String ram, String cpu, int yearsUsed) {
        super(assetCode, name, purchasePrice); // gán thuộc tính chung qua super()
        this.ram = ram;
        this.cpu = cpu;
        this.yearsUsed = yearsUsed;
    }

    // Công thức: purchasePrice × (1 - 0.20)^yearsUsed
    @Override
    public double getMarketValue() {
        return purchasePrice * Math.pow(1 - 0.20, yearsUsed);
    }

    public String getRam()    { return ram; }
    public String getCpu()    { return cpu; }
    public int getYearsUsed() { return yearsUsed; }
    public void setYearsUsed(int y) { this.yearsUsed = y; }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("           RAM: %-15s | CPU: %-20s | Năm SD: %d | Khấu hao: 20%%/năm%n",
                ram, cpu, yearsUsed);
    }
}

