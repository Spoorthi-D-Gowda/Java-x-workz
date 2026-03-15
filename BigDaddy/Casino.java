class Casino {

    int casinoId;
    String name;
    String type;
    String origin;
    String brand;

    Casino(int casinoId, String name, String type, String origin, String brand) {
        this.casinoId = casinoId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getCasinoDetails() {
        System.out.println("casinoId: " + casinoId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
