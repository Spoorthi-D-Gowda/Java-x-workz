
class Pharmacy {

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

    Pharmacy(int id){
        this.id=id;
    }

    Pharmacy(String brand){
        this.brand=brand;
    }

    Pharmacy(String model,int id){
        this.model=model;
    }

    Pharmacy(double price){
        this.price=price;
    }

    Pharmacy(int ram,double price){
        this.ram=ram;
    }

    Pharmacy(int storage,int ram){
        this.storage=storage;
    }

    Pharmacy(String processor,String brand){
        this.processor=processor;
    }

    Pharmacy(String color,String model){
        this.color=color;
    }

    Pharmacy(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Pharmacy(int battery,double screenSize){
        this.battery=battery;
    }

    Pharmacy(String os,String processor){
        this.os=os;
    }

    Pharmacy(int warranty,String os){
        this.warranty=warranty;
    }

}
