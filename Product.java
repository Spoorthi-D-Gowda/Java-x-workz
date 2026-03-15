
class Product {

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

    Product(int id){
        this.id=id;
    }

    Product(String brand){
        this.brand=brand;
    }

    Product(String model,int id){
        this.model=model;
    }

    Product(double price){
        this.price=price;
    }

    Product(int ram,double price){
        this.ram=ram;
    }

    Product(int storage,int ram){
        this.storage=storage;
    }

    Product(String processor,String brand){
        this.processor=processor;
    }

    Product(String color,String model){
        this.color=color;
    }

    Product(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Product(int battery,double screenSize){
        this.battery=battery;
    }

    Product(String os,String processor){
        this.os=os;
    }

    Product(int warranty,String os){
        this.warranty=warranty;
    }

}
