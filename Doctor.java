
class Doctor {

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

    Doctor(int id){
        this.id=id;
    }

    Doctor(String brand){
        this.brand=brand;
    }

    Doctor(String model,int id){
        this.model=model;
    }

    Doctor(double price){
        this.price=price;
    }

    Doctor(int ram,double price){
        this.ram=ram;
    }

    Doctor(int storage,int ram){
        this.storage=storage;
    }

    Doctor(String processor,String brand){
        this.processor=processor;
    }

    Doctor(String color,String model){
        this.color=color;
    }

    Doctor(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Doctor(int battery,double screenSize){
        this.battery=battery;
    }

    Doctor(String os,String processor){
        this.os=os;
    }

    Doctor(int warranty,String os){
        this.warranty=warranty;
    }

}
