
class WallPaper {

    int wallpaperId;
    String brand;
    String material;
    String color;
    String pattern;
    String width;
    String height;
    String rollLength;
    String texture;
    boolean isWashable;
    boolean isPeelable;
    String designType;
    String roomType;
    double price;
    String manufacturer;
    String country;
    String ecoFriendly;
    String installationType;
    String durability;
    String rating;

    public WallPaper(int wallpaperId, String brand, String material, String color, String pattern, String width, String height, String rollLength, String texture, boolean isWashable, boolean isPeelable, String designType, String roomType, double price, String manufacturer, String country, String ecoFriendly, String installationType, String durability, String rating) {
        this.wallpaperId=wallpaperId;
        this.brand=brand;
        this.material=material;
        this.color=color;
        this.pattern=pattern;
        this.width=width;
        this.height=height;
        this.rollLength=rollLength;
        this.texture=texture;
        this.isWashable=isWashable;
        this.isPeelable=isPeelable;
        this.designType=designType;
        this.roomType=roomType;
        this.price=price;
        this.manufacturer=manufacturer;
        this.country=country;
        this.ecoFriendly=ecoFriendly;
        this.installationType=installationType;
        this.durability=durability;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("wallpaperId: "+this.wallpaperId);
        System.out.println("brand: "+this.brand);
        System.out.println("material: "+this.material);
        System.out.println("color: "+this.color);
        System.out.println("pattern: "+this.pattern);
        System.out.println("width: "+this.width);
        System.out.println("height: "+this.height);
        System.out.println("rollLength: "+this.rollLength);
        System.out.println("texture: "+this.texture);
        System.out.println("isWashable: "+this.isWashable);
        System.out.println("isPeelable: "+this.isPeelable);
        System.out.println("designType: "+this.designType);
        System.out.println("roomType: "+this.roomType);
        System.out.println("price: "+this.price);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("ecoFriendly: "+this.ecoFriendly);
        System.out.println("installationType: "+this.installationType);
        System.out.println("durability: "+this.durability);
        System.out.println("rating: "+this.rating);
    }
}
