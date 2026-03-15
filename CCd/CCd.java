class CCd {

    int ccdId;
    String name;
    String category;
    String location;
    Coffee coffee;

    CCd(int ccdId, String name, String category, String location, Coffee coffee) {
        this.ccdId = ccdId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.coffee = coffee;
    }

    void getCCdDetails() {
        System.out.println("ccdId: " + ccdId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Coffee Details ----");
        coffee.getCoffeeDetails();
    }
}
