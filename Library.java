
class Library {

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

    Library(int id){
        this.id=id;
    }

    Library(String brand){
        this.brand=brand;
    }

    Library(String model,int id){
        this.model=model;
    }

    Library(double price){
        this.price=price;
    }

    Library(int ram,double price){
        this.ram=ram;
    }

    Library(int storage,int ram){
        this.storage=storage;
    }

    Library(String processor,String brand){
        this.processor=processor;
    }

    Library(String color,String model){
        this.color=color;
    }

    Library(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Library(int battery,double screenSize){
        this.battery=battery;
    }

    Library(String os,String processor){
        this.os=os;
    }

    Library(int warranty,String os){
        this.warranty=warranty;
    }

}
