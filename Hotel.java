
class Hotel {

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

    Hotel(int id){
        this.id=id;
    }

    Hotel(String brand){
        this.brand=brand;
    }

    Hotel(String model,int id){
        this.model=model;
    }

    Hotel(double price){
        this.price=price;
    }

    Hotel(int ram,double price){
        this.ram=ram;
    }

    Hotel(int storage,int ram){
        this.storage=storage;
    }

    Hotel(String processor,String brand){
        this.processor=processor;
    }

    Hotel(String color,String model){
        this.color=color;
    }

    Hotel(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Hotel(int battery,double screenSize){
        this.battery=battery;
    }

    Hotel(String os,String processor){
        this.os=os;
    }

    Hotel(int warranty,String os){
        this.warranty=warranty;
    }

}
