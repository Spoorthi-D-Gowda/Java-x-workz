class Necklace {

    String brand;
    String material;
    String color;
    int price;
    int length;
    int weight;
    String design;
    String type;
    int beads;
    String stone;
    int durability;
    String claspType;
    int thickness;
    int width;
    String origin;
    int rating;
    String manufacturer;
    int warranty;
    String style;
    int popularity;

    Necklace(){
        System.out.println("Default Necklace constructor");
    }

    Necklace(String brand,String material,String color,int price,int length,int weight,String design,String type,int beads,String stone,int durability,String claspType,int thickness,int width,String origin,int rating,String manufacturer,int warranty,String style,int popularity){

        this.brand=brand;
        this.material=material;
        this.color=color;
        this.price=price;
        this.length=length;
        this.weight=weight;
        this.design=design;
        this.type=type;
        this.beads=beads;
        this.stone=stone;
        this.durability=durability;
        this.claspType=claspType;
        this.thickness=thickness;
        this.width=width;
        this.origin=origin;
        this.rating=rating;
        this.manufacturer=manufacturer;
        this.warranty=warranty;
        this.style=style;
        this.popularity=popularity;
    }
}