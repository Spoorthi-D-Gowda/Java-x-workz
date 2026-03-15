
class Event {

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

    Event(int id){
        this.id=id;
    }

    Event(String brand){
        this.brand=brand;
    }

    Event(String model,int id){
        this.model=model;
    }

    Event(double price){
        this.price=price;
    }

    Event(int ram,double price){
        this.ram=ram;
    }

    Event(int storage,int ram){
        this.storage=storage;
    }

    Event(String processor,String brand){
        this.processor=processor;
    }

    Event(String color,String model){
        this.color=color;
    }

    Event(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Event(int battery,double screenSize){
        this.battery=battery;
    }

    Event(String os,String processor){
        this.os=os;
    }

    Event(int warranty,String os){
        this.warranty=warranty;
    }

}
