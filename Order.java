
class Order {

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

    Order(int id){
        this.id=id;
    }

    Order(String brand){
        this.brand=brand;
    }

    Order(String model,int id){
        this.model=model;
    }

    Order(double price){
        this.price=price;
    }

    Order(int ram,double price){
        this.ram=ram;
    }

    Order(int storage,int ram){
        this.storage=storage;
    }

    Order(String processor,String brand){
        this.processor=processor;
    }

    Order(String color,String model){
        this.color=color;
    }

    Order(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Order(int battery,double screenSize){
        this.battery=battery;
    }

    Order(String os,String processor){
        this.os=os;
    }

    Order(int warranty,String os){
        this.warranty=warranty;
    }

}
