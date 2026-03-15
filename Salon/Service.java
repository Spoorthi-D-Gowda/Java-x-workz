class Service {

    int serviceId;
    String name;
    String type;
    String origin;
    String brand;

    Service(int serviceId, String name, String type, String origin, String brand) {
        this.serviceId = serviceId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getServiceDetails() {
        System.out.println("serviceId: " + serviceId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
