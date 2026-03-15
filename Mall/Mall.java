class Mall {

    int mallId;
    String name;
    String category;
    String location;
    Shop shop;

    Mall(int mallId, String name, String category, String location, Shop shop) {
        this.mallId = mallId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.shop = shop;
    }

    void getMallDetails() {
        System.out.println("mallId: " + mallId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Shop Details ----");
        shop.getShopDetails();
    }
}
