
class LaptopRunner {

    public static void main(String[] args) {

        Laptop obj1 = new Laptop(101);
        System.out.println(obj1.id);

        Laptop obj2 = new Laptop("BrandX");
        System.out.println(obj2.brand);

        Laptop obj3 = new Laptop("ModelX",102);
        System.out.println(obj3.model);

        Laptop obj4 = new Laptop(65000.75);
        System.out.println(obj4.price);

        Laptop obj5 = new Laptop(16,75000.50);
        System.out.println(obj5.ram);

        Laptop obj6 = new Laptop(512,8);
        System.out.println(obj6.storage);

        Laptop obj7 = new Laptop("i7","HP");
        System.out.println(obj7.processor);

        Laptop obj8 = new Laptop("Black","Series");
        System.out.println(obj8.color);

        Laptop obj9 = new Laptop(15.6,1024);
        System.out.println(obj9.screenSize);

        Laptop obj10 = new Laptop(6000,14.0);
        System.out.println(obj10.battery);

        Laptop obj11 = new Laptop("Windows","Ryzen5");
        System.out.println(obj11.os);

        Laptop obj12 = new Laptop(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
