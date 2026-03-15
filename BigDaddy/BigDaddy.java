class BigDaddy {

    int bigdaddyId;
    String name;
    String category;
    String location;
    Casino casino;

    BigDaddy(int bigdaddyId, String name, String category, String location, Casino casino) {
        this.bigdaddyId = bigdaddyId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.casino = casino;
    }

    void getBigDaddyDetails() {
        System.out.println("bigdaddyId: " + bigdaddyId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Casino Details ----");
        casino.getCasinoDetails();
    }
}
