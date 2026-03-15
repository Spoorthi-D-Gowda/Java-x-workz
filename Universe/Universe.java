class Universe {

    int universeId;
    String name;
    String category;
    String location;
    Earth earth;

    Universe(int universeId, String name, String category, String location, Earth earth) {
        this.universeId = universeId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.earth = earth;
    }

    void getUniverseDetails() {
        System.out.println("universeId: " + universeId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Earth Details ----");
        earth.getEarthDetails();
    }
}
