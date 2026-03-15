
class Laboratory {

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

    Laboratory(int id){
        this.id=id;
    }

    Laboratory(String brand){
        this.brand=brand;
    }

    Laboratory(String model,int id){
        this.model=model;
    }

    Laboratory(double price){
        this.price=price;
    }

    Laboratory(int ram,double price){
        this.ram=ram;
    }

    Laboratory(int storage,int ram){
        this.storage=storage;
    }

    Laboratory(String processor,String brand){
        this.processor=processor;
    }

    Laboratory(String color,String model){
        this.color=color;
    }

    Laboratory(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Laboratory(int battery,double screenSize){
        this.battery=battery;
    }

    Laboratory(String os,String processor){
        this.os=os;
    }

    Laboratory(int warranty,String os){
        this.warranty=warranty;
    }

}
