class PlayStore {

    int playstoreId;
    String name;
    String category;
    String location;
    Application application;

    PlayStore(int playstoreId, String name, String category, String location, Application application) {
        this.playstoreId = playstoreId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.application = application;
    }

    void getPlayStoreDetails() {
        System.out.println("playstoreId: " + playstoreId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Application Details ----");
        application.getApplicationDetails();
    }
}
