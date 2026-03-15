class Coffee {

    int coffeeId;
    String name;
    String type;
    String origin;
    String brand;

    Coffee(int coffeeId, String name, String type, String origin, String brand) {
        this.coffeeId = coffeeId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getCoffeeDetails() {
        System.out.println("coffeeId: " + coffeeId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
