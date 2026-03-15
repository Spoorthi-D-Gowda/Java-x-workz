
class Customer {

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

    Customer(int id){
        this.id=id;
    }

    Customer(String brand){
        this.brand=brand;
    }

    Customer(String model,int id){
        this.model=model;
    }

    Customer(double price){
        this.price=price;
    }

    Customer(int ram,double price){
        this.ram=ram;
    }

    Customer(int storage,int ram){
        this.storage=storage;
    }

    Customer(String processor,String brand){
        this.processor=processor;
    }

    Customer(String color,String model){
        this.color=color;
    }

    Customer(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Customer(int battery,double screenSize){
        this.battery=battery;
    }

    Customer(String os,String processor){
        this.os=os;
    }

    Customer(int warranty,String os){
        this.warranty=warranty;
    }

}
