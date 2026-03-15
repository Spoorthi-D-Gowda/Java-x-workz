
class Company {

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

    Company(int id){
        this.id=id;
    }

    Company(String brand){
        this.brand=brand;
    }

    Company(String model,int id){
        this.model=model;
    }

    Company(double price){
        this.price=price;
    }

    Company(int ram,double price){
        this.ram=ram;
    }

    Company(int storage,int ram){
        this.storage=storage;
    }

    Company(String processor,String brand){
        this.processor=processor;
    }

    Company(String color,String model){
        this.color=color;
    }

    Company(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Company(int battery,double screenSize){
        this.battery=battery;
    }

    Company(String os,String processor){
        this.os=os;
    }

    Company(int warranty,String os){
        this.warranty=warranty;
    }

}
