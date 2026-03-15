
class Conditioner {

    int conditionerId;
    String brand;
    String type;
    double volume;
    double price;
    String fragrance;
    String hairType;
    boolean isHerbal;
    String manufacturer;
    String country;
    String color;
    String texture;
    String ingredients;
    String sulfateFree;
    String parabenFree;
    String packType;
    int expiryYear;
    int usage;
    String model;
    String rating;

    public Conditioner(int conditionerId, String brand, String type, double volume, double price, String fragrance, String hairType, boolean isHerbal, String manufacturer, String country, String color, String texture, String ingredients, String sulfateFree, String parabenFree, String packType, int expiryYear, int usage, String model, String rating) {
        this.conditionerId=conditionerId;
        this.brand=brand;
        this.type=type;
        this.volume=volume;
        this.price=price;
        this.fragrance=fragrance;
        this.hairType=hairType;
        this.isHerbal=isHerbal;
        this.manufacturer=manufacturer;
        this.country=country;
        this.color=color;
        this.texture=texture;
        this.ingredients=ingredients;
        this.sulfateFree=sulfateFree;
        this.parabenFree=parabenFree;
        this.packType=packType;
        this.expiryYear=expiryYear;
        this.usage=usage;
        this.model=model;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("conditionerId: "+this.conditionerId);
        System.out.println("brand: "+this.brand);
        System.out.println("type: "+this.type);
        System.out.println("volume: "+this.volume);
        System.out.println("price: "+this.price);
        System.out.println("fragrance: "+this.fragrance);
        System.out.println("hairType: "+this.hairType);
        System.out.println("isHerbal: "+this.isHerbal);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("color: "+this.color);
        System.out.println("texture: "+this.texture);
        System.out.println("ingredients: "+this.ingredients);
        System.out.println("sulfateFree: "+this.sulfateFree);
        System.out.println("parabenFree: "+this.parabenFree);
        System.out.println("packType: "+this.packType);
        System.out.println("expiryYear: "+this.expiryYear);
        System.out.println("usage: "+this.usage);
        System.out.println("model: "+this.model);
        System.out.println("rating: "+this.rating);
    }
}
