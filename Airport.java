
class Airport {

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

    Airport(int id){
        this.id=id;
    }

    Airport(String brand){
        this.brand=brand;
    }

    Airport(String model,int id){
        this.model=model;
    }

    Airport(double price){
        this.price=price;
    }

    Airport(int ram,double price){
        this.ram=ram;
    }

    Airport(int storage,int ram){
        this.storage=storage;
    }

    Airport(String processor,String brand){
        this.processor=processor;
    }

    Airport(String color,String model){
        this.color=color;
    }

    Airport(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Airport(int battery,double screenSize){
        this.battery=battery;
    }

    Airport(String os,String processor){
        this.os=os;
    }

    Airport(int warranty,String os){
        this.warranty=warranty;
    }

}
