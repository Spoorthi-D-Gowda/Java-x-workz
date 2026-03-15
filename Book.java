
class Book {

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

    Book(int id){
        this.id=id;
    }

    Book(String brand){
        this.brand=brand;
    }

    Book(String model,int id){
        this.model=model;
    }

    Book(double price){
        this.price=price;
    }

    Book(int ram,double price){
        this.ram=ram;
    }

    Book(int storage,int ram){
        this.storage=storage;
    }

    Book(String processor,String brand){
        this.processor=processor;
    }

    Book(String color,String model){
        this.color=color;
    }

    Book(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Book(int battery,double screenSize){
        this.battery=battery;
    }

    Book(String os,String processor){
        this.os=os;
    }

    Book(int warranty,String os){
        this.warranty=warranty;
    }

}
