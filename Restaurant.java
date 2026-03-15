
class Restaurant {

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

    Restaurant(int id){
        this.id=id;
    }

    Restaurant(String brand){
        this.brand=brand;
    }

    Restaurant(String model,int id){
        this.model=model;
    }

    Restaurant(double price){
        this.price=price;
    }

    Restaurant(int ram,double price){
        this.ram=ram;
    }

    Restaurant(int storage,int ram){
        this.storage=storage;
    }

    Restaurant(String processor,String brand){
        this.processor=processor;
    }

    Restaurant(String color,String model){
        this.color=color;
    }

    Restaurant(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Restaurant(int battery,double screenSize){
        this.battery=battery;
    }

    Restaurant(String os,String processor){
        this.os=os;
    }

    Restaurant(int warranty,String os){
        this.warranty=warranty;
    }

}
