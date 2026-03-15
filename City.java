
class City {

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

    City(int id){
        this.id=id;
    }

    City(String brand){
        this.brand=brand;
    }

    City(String model,int id){
        this.model=model;
    }

    City(double price){
        this.price=price;
    }

    City(int ram,double price){
        this.ram=ram;
    }

    City(int storage,int ram){
        this.storage=storage;
    }

    City(String processor,String brand){
        this.processor=processor;
    }

    City(String color,String model){
        this.color=color;
    }

    City(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    City(int battery,double screenSize){
        this.battery=battery;
    }

    City(String os,String processor){
        this.os=os;
    }

    City(int warranty,String os){
        this.warranty=warranty;
    }

}
