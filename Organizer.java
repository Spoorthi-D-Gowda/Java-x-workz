
class Organizer {

    int organizerId;
    String type;
    String material;
    String color;
    String compartments;
    String size;
    String brand;
    double price;
    int usage;
    boolean isPortable;
    String manufacturer;
    String country;
    String design;
    String capacity;
    String durability;
    String shape;
    String model;
    String packType;
    String style;
    String rating;

    public Organizer(int organizerId, String type, String material, String color, String compartments, String size, String brand, double price, int usage, boolean isPortable, String manufacturer, String country, String design, String capacity, String durability, String shape, String model, String packType, String style, String rating) {
        this.organizerId=organizerId;
        this.type=type;
        this.material=material;
        this.color=color;
        this.compartments=compartments;
        this.size=size;
        this.brand=brand;
        this.price=price;
        this.usage=usage;
        this.isPortable=isPortable;
        this.manufacturer=manufacturer;
        this.country=country;
        this.design=design;
        this.capacity=capacity;
        this.durability=durability;
        this.shape=shape;
        this.model=model;
        this.packType=packType;
        this.style=style;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("organizerId: "+this.organizerId);
        System.out.println("type: "+this.type);
        System.out.println("material: "+this.material);
        System.out.println("color: "+this.color);
        System.out.println("compartments: "+this.compartments);
        System.out.println("size: "+this.size);
        System.out.println("brand: "+this.brand);
        System.out.println("price: "+this.price);
        System.out.println("usage: "+this.usage);
        System.out.println("isPortable: "+this.isPortable);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("design: "+this.design);
        System.out.println("capacity: "+this.capacity);
        System.out.println("durability: "+this.durability);
        System.out.println("shape: "+this.shape);
        System.out.println("model: "+this.model);
        System.out.println("packType: "+this.packType);
        System.out.println("style: "+this.style);
        System.out.println("rating: "+this.rating);
    }
}
