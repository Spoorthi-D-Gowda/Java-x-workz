class LazyPool {

    int lazypoolId;
    String name;
    String type;
    String origin;
    String brand;

    LazyPool(int lazypoolId, String name, String type, String origin, String brand) {
        this.lazypoolId = lazypoolId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getLazyPoolDetails() {
        System.out.println("lazypoolId: " + lazypoolId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
