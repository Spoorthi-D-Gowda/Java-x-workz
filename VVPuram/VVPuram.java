class VVPuram {

    int vvpuramId;
    String name;
    String category;
    String location;
    FoodStreet foodstreet;

    VVPuram(int vvpuramId, String name, String category, String location, FoodStreet foodstreet) {
        this.vvpuramId = vvpuramId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.foodstreet = foodstreet;
    }

    void getVVPuramDetails() {
        System.out.println("vvpuramId: " + vvpuramId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- FoodStreet Details ----");
        foodstreet.getFoodStreetDetails();
    }
}
