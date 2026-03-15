
class Stadium {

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

    Stadium(int id){
        this.id=id;
    }

    Stadium(String brand){
        this.brand=brand;
    }

    Stadium(String model,int id){
        this.model=model;
    }

    Stadium(double price){
        this.price=price;
    }

    Stadium(int ram,double price){
        this.ram=ram;
    }

    Stadium(int storage,int ram){
        this.storage=storage;
    }

    Stadium(String processor,String brand){
        this.processor=processor;
    }

    Stadium(String color,String model){
        this.color=color;
    }

    Stadium(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Stadium(int battery,double screenSize){
        this.battery=battery;
    }

    Stadium(String os,String processor){
        this.os=os;
    }

    Stadium(int warranty,String os){
        this.warranty=warranty;
    }

}
