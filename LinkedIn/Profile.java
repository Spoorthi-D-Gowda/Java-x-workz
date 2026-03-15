class Profile {

    int profileId;
    String name;
    String type;
    String origin;
    String brand;

    Profile(int profileId, String name, String type, String origin, String brand) {
        this.profileId = profileId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getProfileDetails() {
        System.out.println("profileId: " + profileId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
