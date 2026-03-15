
class Actor {

    int id;
    String brand;
    String model;
    double price;
    int ram;
    int storage;
    String processor;
    String color;
    double screenSize;
    int battery;
    String os;
    int warranty;

    Actor(int id){
        this.id=id;
    }

    Actor(String brand){
        this.brand=brand;
    }

    Actor(String model,int id){
        this.model=model;
    }

    Actor(double price){
        this.price=price;
    }

    Actor(int ram,double price){
        this.ram=ram;
    }

    Actor(int storage,int ram){
        this.storage=storage;
    }

    Actor(String processor,String brand){
        this.processor=processor;
    }

    Actor(String color,String model){
        this.color=color;
    }

    Actor(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Actor(int battery,double screenSize){
        this.battery=battery;
    }

    Actor(String os,String processor){
        this.os=os;
    }

    Actor(int warranty,String os){
        this.warranty=warranty;
    }

}
