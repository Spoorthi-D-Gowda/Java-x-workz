class ShoeLace {

    String brand;
    String color;
    String material;
    int length;
    int price;
    int durability;
    String type;
    int thickness;
    String origin;
    int rating;

    ShoeLace(){
        System.out.println("Default ShoeLace constructor");
    }

    ShoeLace(String brand,String color,String material,int length,int price,int durability,String type,int thickness,String origin,int rating){

        this.brand=brand;
        this.color=color;
        this.material=material;
        this.length=length;
        this.price=price;
        this.durability=durability;
        this.type=type;
        this.thickness=thickness;
        this.origin=origin;
        this.rating=rating;
    }
}