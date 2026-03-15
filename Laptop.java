
class Laptop {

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

    Laptop(int id){
        this.id=id;
    }

    Laptop(String brand){
        this.brand=brand;
    }

    Laptop(String model,int id){
        this.model=model;
    }

    Laptop(double price){
        this.price=price;
    }

    Laptop(int ram,double price){
        this.ram=ram;
    }

    Laptop(int storage,int ram){
        this.storage=storage;
    }

    Laptop(String processor,String brand){
        this.processor=processor;
    }

    Laptop(String color,String model){
        this.color=color;
    }

    Laptop(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Laptop(int battery,double screenSize){
        this.battery=battery;
    }

    Laptop(String os,String processor){
        this.os=os;
    }

    Laptop(int warranty,String os){
        this.warranty=warranty;
    }

}
