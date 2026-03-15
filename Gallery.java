
class Gallery {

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

    Gallery(int id){
        this.id=id;
    }

    Gallery(String brand){
        this.brand=brand;
    }

    Gallery(String model,int id){
        this.model=model;
    }

    Gallery(double price){
        this.price=price;
    }

    Gallery(int ram,double price){
        this.ram=ram;
    }

    Gallery(int storage,int ram){
        this.storage=storage;
    }

    Gallery(String processor,String brand){
        this.processor=processor;
    }

    Gallery(String color,String model){
        this.color=color;
    }

    Gallery(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Gallery(int battery,double screenSize){
        this.battery=battery;
    }

    Gallery(String os,String processor){
        this.os=os;
    }

    Gallery(int warranty,String os){
        this.warranty=warranty;
    }

}
