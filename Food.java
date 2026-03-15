
class Food {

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

    Food(int id){
        this.id=id;
    }

    Food(String brand){
        this.brand=brand;
    }

    Food(String model,int id){
        this.model=model;
    }

    Food(double price){
        this.price=price;
    }

    Food(int ram,double price){
        this.ram=ram;
    }

    Food(int storage,int ram){
        this.storage=storage;
    }

    Food(String processor,String brand){
        this.processor=processor;
    }

    Food(String color,String model){
        this.color=color;
    }

    Food(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Food(int battery,double screenSize){
        this.battery=battery;
    }

    Food(String os,String processor){
        this.os=os;
    }

    Food(int warranty,String os){
        this.warranty=warranty;
    }

}
