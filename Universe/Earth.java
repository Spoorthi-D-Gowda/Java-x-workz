class Earth {

    int earthId;
    String name;
    String type;
    String origin;
    String brand;

    Earth(int earthId, String name, String type, String origin, String brand) {
        this.earthId = earthId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getEarthDetails() {
        System.out.println("earthId: " + earthId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
