class Hardware {

    int hardwareId;
    String name;
    String type;
    String origin;
    String brand;

    Hardware(int hardwareId, String name, String type, String origin, String brand) {
        this.hardwareId = hardwareId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getHardwareDetails() {
        System.out.println("hardwareId: " + hardwareId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
