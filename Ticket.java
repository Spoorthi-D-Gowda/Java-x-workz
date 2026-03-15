
class Ticket {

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

    Ticket(int id){
        this.id=id;
    }

    Ticket(String brand){
        this.brand=brand;
    }

    Ticket(String model,int id){
        this.model=model;
    }

    Ticket(double price){
        this.price=price;
    }

    Ticket(int ram,double price){
        this.ram=ram;
    }

    Ticket(int storage,int ram){
        this.storage=storage;
    }

    Ticket(String processor,String brand){
        this.processor=processor;
    }

    Ticket(String color,String model){
        this.color=color;
    }

    Ticket(double screenSize,int storage){
        this.screenSize=screenSize;
    }

    Ticket(int battery,double screenSize){
        this.battery=battery;
    }

    Ticket(String os,String processor){
        this.os=os;
    }

    Ticket(int warranty,String os){
        this.warranty=warranty;
    }

}
