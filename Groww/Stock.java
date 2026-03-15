class Stock {

    int stockId;
    String name;
    String type;
    String origin;
    String brand;

    Stock(int stockId, String name, String type, String origin, String brand) {
        this.stockId = stockId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getStockDetails() {
        System.out.println("stockId: " + stockId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
