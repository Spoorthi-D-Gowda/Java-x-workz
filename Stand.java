
class Stand {

    int standId;
    String type;
    String material;
    String color;
    String height;
    String width;
    double weight;
    String brand;
    double price;
    int usage;
    boolean isFoldable;
    String capacity;
    String manufacturer;
    String country;
    String durability;
    String design;
    String adjustable;
    String baseType;
    String model;
    String rating;

    public Stand(int standId, String type, String material, String color, String height, String width, double weight, String brand, double price, int usage, boolean isFoldable, String capacity, String manufacturer, String country, String durability, String design, String adjustable, String baseType, String model, String rating) {
        this.standId=standId;
        this.type=type;
        this.material=material;
        this.color=color;
        this.height=height;
        this.width=width;
        this.weight=weight;
        this.brand=brand;
        this.price=price;
        this.usage=usage;
        this.isFoldable=isFoldable;
        this.capacity=capacity;
        this.manufacturer=manufacturer;
        this.country=country;
        this.durability=durability;
        this.design=design;
        this.adjustable=adjustable;
        this.baseType=baseType;
        this.model=model;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("standId: "+this.standId);
        System.out.println("type: "+this.type);
        System.out.println("material: "+this.material);
        System.out.println("color: "+this.color);
        System.out.println("height: "+this.height);
        System.out.println("width: "+this.width);
        System.out.println("weight: "+this.weight);
        System.out.println("brand: "+this.brand);
        System.out.println("price: "+this.price);
        System.out.println("usage: "+this.usage);
        System.out.println("isFoldable: "+this.isFoldable);
        System.out.println("capacity: "+this.capacity);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("durability: "+this.durability);
        System.out.println("design: "+this.design);
        System.out.println("adjustable: "+this.adjustable);
        System.out.println("baseType: "+this.baseType);
        System.out.println("model: "+this.model);
        System.out.println("rating: "+this.rating);
    }
}
