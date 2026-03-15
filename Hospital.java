
class Hospital {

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

    Hospital(int id){
        this.id=id;
    }

    Hospital(String brand){
        this.brand=brand;
    }

    Hospital(String model,int id){
        this.model=model;
    }

    Hospital(double price){
        this.price=price;
    }

    Hospital(int ram,double price){
        this.ram=ram;
    }

    Hospital(int storage,int ram){
        this.storage=storage;
    }

    Hospital(String processor,String brand){
        this.processor=processor;
    }

    Hospital(String color,String model){
        this.color=color;
    }

    Hospital(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Hospital(int battery,double screenSize){
        this.battery=battery;
    }

    Hospital(String os,String processor){
        this.os=os;
    }

    Hospital(int warranty,String os){
        this.warranty=warranty;
    }

}
