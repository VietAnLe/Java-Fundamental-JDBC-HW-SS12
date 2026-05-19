package bai2;

public class NetworkDevice extends Asset {
    private int numberOfPorts;
    private int yearsUsed;

    public NetworkDevice(String assetCode, String name, double purchasePrice,
                         int numberOfPorts, int yearsUsed) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
        this.yearsUsed = yearsUsed;
    }

    // Công thức: purchasePrice × (1 - 0.10)^yearsUsed
    @Override
    public double getMarketValue() {
        return purchasePrice * Math.pow(1 - 0.10, yearsUsed);
    }

    public int getNumberOfPorts() { return numberOfPorts; }
    public int getYearsUsed()     { return yearsUsed; }
    public void setYearsUsed(int y) { this.yearsUsed = y; }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("           Số cổng: %-5d | Năm SD: %d | Khấu hao: 10%%/năm%n",
                numberOfPorts, yearsUsed);
    }
}
