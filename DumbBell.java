
class DumbBell {

    int dumbbellId;
    double weightKg;
    String material;
    String color;
    String gripType;
    String brand;
    double price;
    int usage;
    String coating;
    String length;
    String diameter;
    String pairIncluded;
    String gymType;
    String durability;
    String country;
    String manufacturer;
    String model;
    String adjustable;
    int storageType;
    String rating;

    public DumbBell(int dumbbellId, double weightKg, String material, String color, String gripType, String brand, double price, int usage, String coating, String length, String diameter, String pairIncluded, String gymType, String durability, String country, String manufacturer, String model, String adjustable, int storageType, String rating) {
        this.dumbbellId=dumbbellId;
        this.weightKg=weightKg;
        this.material=material;
        this.color=color;
        this.gripType=gripType;
        this.brand=brand;
        this.price=price;
        this.usage=usage;
        this.coating=coating;
        this.length=length;
        this.diameter=diameter;
        this.pairIncluded=pairIncluded;
        this.gymType=gymType;
        this.durability=durability;
        this.country=country;
        this.manufacturer=manufacturer;
        this.model=model;
        this.adjustable=adjustable;
        this.storageType=storageType;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("dumbbellId: "+this.dumbbellId);
        System.out.println("weightKg: "+this.weightKg);
        System.out.println("material: "+this.material);
        System.out.println("color: "+this.color);
        System.out.println("gripType: "+this.gripType);
        System.out.println("brand: "+this.brand);
        System.out.println("price: "+this.price);
        System.out.println("usage: "+this.usage);
        System.out.println("coating: "+this.coating);
        System.out.println("length: "+this.length);
        System.out.println("diameter: "+this.diameter);
        System.out.println("pairIncluded: "+this.pairIncluded);
        System.out.println("gymType: "+this.gymType);
        System.out.println("durability: "+this.durability);
        System.out.println("country: "+this.country);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("model: "+this.model);
        System.out.println("adjustable: "+this.adjustable);
        System.out.println("storageType: "+this.storageType);
        System.out.println("rating: "+this.rating);
    }
}
