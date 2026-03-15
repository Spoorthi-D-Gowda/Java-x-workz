class Diamond {

    int diamondId;
    String name;
    String type;
    String origin;
    String brand;

    Diamond(int diamondId, String name, String type, String origin, String brand) {
        this.diamondId = diamondId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getDiamondDetails() {
        System.out.println("diamondId: " + diamondId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
