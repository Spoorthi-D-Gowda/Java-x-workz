
class Flight {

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

    Flight(int id){
        this.id=id;
    }

    Flight(String brand){
        this.brand=brand;
    }

    Flight(String model,int id){
        this.model=model;
    }

    Flight(double price){
        this.price=price;
    }

    Flight(int ram,double price){
        this.ram=ram;
    }

    Flight(int storage,int ram){
        this.storage=storage;
    }

    Flight(String processor,String brand){
        this.processor=processor;
    }

    Flight(String color,String model){
        this.color=color;
    }

    Flight(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Flight(int battery,double screenSize){
        this.battery=battery;
    }

    Flight(String os,String processor){
        this.os=os;
    }

    Flight(int warranty,String os){
        this.warranty=warranty;
    }

}
