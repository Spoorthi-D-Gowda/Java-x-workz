
class EventRunner {

    public static void main(String[] args) {

        Event obj1 = new Event(101);
        System.out.println(obj1.id);

        Event obj2 = new Event("BrandX");
        System.out.println(obj2.brand);

        Event obj3 = new Event("ModelX",102);
        System.out.println(obj3.model);

        Event obj4 = new Event(65000.75);
        System.out.println(obj4.price);

        Event obj5 = new Event(16,75000.50);
        System.out.println(obj5.ram);

        Event obj6 = new Event(512,8);
        System.out.println(obj6.storage);

        Event obj7 = new Event("i7","HP");
        System.out.println(obj7.processor);

        Event obj8 = new Event("Black","Series");
        System.out.println(obj8.color);

        Event obj9 = new Event(15.6,1024);
        System.out.println(obj9.screenSize);

        Event obj10 = new Event(6000,14.0);
        System.out.println(obj10.battery);

        Event obj11 = new Event("Windows","Ryzen5");
        System.out.println(obj11.os);

        Event obj12 = new Event(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
