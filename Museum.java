
class Museum {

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

    Museum(int id){
        this.id=id;
    }

    Museum(String brand){
        this.brand=brand;
    }

    Museum(String model,int id){
        this.model=model;
    }

    Museum(double price){
        this.price=price;
    }

    Museum(int ram,double price){
        this.ram=ram;
    }

    Museum(int storage,int ram){
        this.storage=storage;
    }

    Museum(String processor,String brand){
        this.processor=processor;
    }

    Museum(String color,String model){
        this.color=color;
    }

    Museum(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Museum(int battery,double screenSize){
        this.battery=battery;
    }

    Museum(String os,String processor){
        this.os=os;
    }

    Museum(int warranty,String os){
        this.warranty=warranty;
    }

}
