class Government {

    int governmentId;
    String name;
    String category;
    String location;
    Policy policy;

    Government(int governmentId, String name, String category, String location, Policy policy) {
        this.governmentId = governmentId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.policy = policy;
    }

    void getGovernmentDetails() {
        System.out.println("governmentId: " + governmentId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Policy Details ----");
        policy.getPolicyDetails();
    }
}
