class Shop {

    int shopId;
    String name;
    String type;
    String origin;
    String brand;

    Shop(int shopId, String name, String type, String origin, String brand) {
        this.shopId = shopId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getShopDetails() {
        System.out.println("shopId: " + shopId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
