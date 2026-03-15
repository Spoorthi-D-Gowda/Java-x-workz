
class ActorRunner {

    public static void main(String[] args) {

        Actor obj1 = new Actor(101);
        System.out.println(obj1.id);

        Actor obj2 = new Actor("BrandX");
        System.out.println(obj2.brand);

        Actor obj3 = new Actor("ModelX",102);
        System.out.println(obj3.model);

        Actor obj4 = new Actor(65000.75);
        System.out.println(obj4.price);

        Actor obj5 = new Actor(16,75000.50);
        System.out.println(obj5.ram);

        Actor obj6 = new Actor(512,8);
        System.out.println(obj6.storage);

        Actor obj7 = new Actor("i7","HP");
        System.out.println(obj7.processor);

        Actor obj8 = new Actor("Black","Series");
        System.out.println(obj8.color);

        Actor obj9 = new Actor(15.6,1024);
        System.out.println(obj9.screenSize);

        Actor obj10 = new Actor(6000,14.0);
        System.out.println(obj10.battery);

        Actor obj11 = new Actor("Windows","Ryzen5");
        System.out.println(obj11.os);

        Actor obj12 = new Actor(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
