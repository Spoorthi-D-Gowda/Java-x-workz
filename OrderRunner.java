
class OrderRunner {

    public static void main(String[] args) {

        Order obj1 = new Order(101);
        System.out.println(obj1.id);

        Order obj2 = new Order("BrandX");
        System.out.println(obj2.brand);

        Order obj3 = new Order("ModelX",102);
        System.out.println(obj3.model);

        Order obj4 = new Order(65000.75);
        System.out.println(obj4.price);

        Order obj5 = new Order(16,75000.50);
        System.out.println(obj5.ram);

        Order obj6 = new Order(512,8);
        System.out.println(obj6.storage);

        Order obj7 = new Order("i7","HP");
        System.out.println(obj7.processor);

        Order obj8 = new Order("Black","Series");
        System.out.println(obj8.color);

        Order obj9 = new Order(15.6,1024);
        System.out.println(obj9.screenSize);

        Order obj10 = new Order(6000,14.0);
        System.out.println(obj10.battery);

        Order obj11 = new Order("Windows","Ryzen5");
        System.out.println(obj11.os);

        Order obj12 = new Order(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
