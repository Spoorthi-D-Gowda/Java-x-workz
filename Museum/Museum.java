class Museum {

    int museumId;
    String name;
    String category;
    String location;
    Diamond diamond;

    Museum(int museumId, String name, String category, String location, Diamond diamond) {
        this.museumId = museumId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.diamond = diamond;
    }

    void getMuseumDetails() {
        System.out.println("museumId: " + museumId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Diamond Details ----");
        diamond.getDiamondDetails();
    }
}
