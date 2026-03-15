class Bucket{

String brand;
String color;
int price;
int capacity;
String material;

Bucket(){
System.out.println("Default Bucket constructor");
}

Bucket(String brand,String color,int price,int capacity,String material){
this.brand=brand;
this.color=color;
this.price=price;
this.capacity=capacity;
this.material=material;
}

}