class Franchise {

    int franchiseId;
    String name;
    String type;
    String origin;
    String brand;

    Franchise(int franchiseId, String name, String type, String origin, String brand) {
        this.franchiseId = franchiseId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getFranchiseDetails() {
        System.out.println("franchiseId: " + franchiseId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
