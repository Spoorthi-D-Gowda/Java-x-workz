class Application {

    int applicationId;
    String name;
    String type;
    String origin;
    String brand;

    Application(int applicationId, String name, String type, String origin, String brand) {
        this.applicationId = applicationId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getApplicationDetails() {
        System.out.println("applicationId: " + applicationId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
