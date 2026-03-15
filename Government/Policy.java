class Policy {

    int policyId;
    String name;
    String type;
    String origin;
    String brand;

    Policy(int policyId, String name, String type, String origin, String brand) {
        this.policyId = policyId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getPolicyDetails() {
        System.out.println("policyId: " + policyId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
