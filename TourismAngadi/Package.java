class Package {

    int packageId;
    String name;
    String type;
    String origin;
    String brand;

    Package(int packageId, String name, String type, String origin, String brand) {
        this.packageId = packageId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getPackageDetails() {
        System.out.println("packageId: " + packageId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
