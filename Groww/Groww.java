class Groww {

    int growwId;
    String name;
    String category;
    String location;
    Stock stock;

    Groww(int growwId, String name, String category, String location, Stock stock) {
        this.growwId = growwId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.stock = stock;
    }

    void getGrowwDetails() {
        System.out.println("growwId: " + growwId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Stock Details ----");
        stock.getStockDetails();
    }
}
