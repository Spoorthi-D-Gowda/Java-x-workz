class Boggy {

    int boggyNumber;
    String type;
    int capacity;
    String color;
    String manufacturer;

    Boggy(int boggyNumber, String type, int capacity, String color, String manufacturer) {
        this.boggyNumber = boggyNumber;
        this.type = type;
        this.capacity = capacity;
        this.color = color;
        this.manufacturer = manufacturer;
    }

    void getBoggyDetails() {
        System.out.println("Boggy Number: " + boggyNumber);
        System.out.println("Type: " + type);
        System.out.println("Capacity: " + capacity);
        System.out.println("Color: " + color);
        System.out.println("Manufacturer: " + manufacturer);
    }
}