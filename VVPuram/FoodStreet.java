class FoodStreet {

    int foodstreetId;
    String name;
    String type;
    String origin;
    String brand;

    FoodStreet(int foodstreetId, String name, String type, String origin, String brand) {
        this.foodstreetId = foodstreetId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getFoodStreetDetails() {
        System.out.println("foodstreetId: " + foodstreetId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
