class Coffee {

    String brand;
    int price;

    // Default Constructor
    Coffee() {
        System.out.println("Default constructor called");
    }

    // Parameterized Constructor
    Coffee(String brand, int price) {
        this.brand = brand;
        this.price = price;
    }
}