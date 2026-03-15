
class Bank {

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

    Bank(int id){
        this.id=id;
    }

    Bank(String brand){
        this.brand=brand;
    }

    Bank(String model,int id){
        this.model=model;
    }

    Bank(double price){
        this.price=price;
    }

    Bank(int ram,double price){
        this.ram=ram;
    }

    Bank(int storage,int ram){
        this.storage=storage;
    }

    Bank(String processor,String brand){
        this.processor=processor;
    }

    Bank(String color,String model){
        this.color=color;
    }

    Bank(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Bank(int battery,double screenSize){
        this.battery=battery;
    }

    Bank(String os,String processor){
        this.os=os;
    }

    Bank(int warranty,String os){
        this.warranty=warranty;
    }

}
