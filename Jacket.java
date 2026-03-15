class Jacket{

String brand;
String color;
int size;
int price;
String material;

Jacket(){
System.out.println("Default Jacket constructor");
}

Jacket(String brand,String color,int size,int price,String material){
this.brand=brand;
this.color=color;
this.size=size;
this.price=price;
this.material=material;
}

}