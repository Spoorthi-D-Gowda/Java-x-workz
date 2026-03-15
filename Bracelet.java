class Bracelet {

    String brand;
    String color;
    String material;
    int price;
    int size;
    int weight;
    String type;
    String design;
    int length;
    int width;
    int thickness;
    String claspType;
    String style;
    int beadsCount;
    String stoneType;
    int durability;
    String origin;
    int rating;
    String manufacturer;
    int warranty;

    Bracelet(){
        System.out.println("Default Bracelet constructor");
    }

    Bracelet(String brand,String color,String material,int price,int size,int weight,String type,String design,int length,int width,int thickness,String claspType,String style,int beadsCount,String stoneType,int durability,String origin,int rating,String manufacturer,int warranty){

        this.brand=brand;
        this.color=color;
        this.material=material;
        this.price=price;
        this.size=size;
        this.weight=weight;
        this.type=type;
        this.design=design;
        this.length=length;
        this.width=width;
        this.thickness=thickness;
        this.claspType=claspType;
        this.style=style;
        this.beadsCount=beadsCount;
        this.stoneType=stoneType;
        this.durability=durability;
        this.origin=origin;
        this.rating=rating;
        this.manufacturer=manufacturer;
        this.warranty=warranty;
    }
}