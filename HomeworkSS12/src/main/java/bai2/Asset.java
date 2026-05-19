package bai2;

public abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public String getAssetCode()  { return assetCode; }
    public String getName()       { return name; }
    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double price) { this.purchasePrice = price; }

    // Đa hình — mỗi loại tài sản tự tính giá trị hiện tại
    public abstract double getMarketValue();

    public void showInfo() {
        System.out.printf("%-10s | %-25s | Giá gốc: %,12.0f đ | Giá hiện tại: %,12.0f đ%n",
                assetCode, name, purchasePrice, getMarketValue());
    }
}
