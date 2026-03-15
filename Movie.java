
class Movie {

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

    Movie(int id){
        this.id=id;
    }

    Movie(String brand){
        this.brand=brand;
    }

    Movie(String model,int id){
        this.model=model;
    }

    Movie(double price){
        this.price=price;
    }

    Movie(int ram,double price){
        this.ram=ram;
    }

    Movie(int storage,int ram){
        this.storage=storage;
    }

    Movie(String processor,String brand){
        this.processor=processor;
    }

    Movie(String color,String model){
        this.color=color;
    }

    Movie(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Movie(int battery,double screenSize){
        this.battery=battery;
    }

    Movie(String os,String processor){
        this.os=os;
    }

    Movie(int warranty,String os){
        this.warranty=warranty;
    }

}
