class Blanket{

String brand;
String color;
String material;
int price;
int size;
int weight;

Blanket(){
System.out.println("Default Blanket constructor");
}

Blanket(String brand,String color,String material,int price,int size,int weight){
this.brand=brand;
this.color=color;
this.material=material;
this.price=price;
this.size=size;
this.weight=weight;
}

}