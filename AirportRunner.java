
class AirportRunner {

    public static void main(String[] args) {

        Airport obj1 = new Airport(101);
        System.out.println(obj1.id);

        Airport obj2 = new Airport("BrandX");
        System.out.println(obj2.brand);

        Airport obj3 = new Airport("ModelX",102);
        System.out.println(obj3.model);

        Airport obj4 = new Airport(65000.75);
        System.out.println(obj4.price);

        Airport obj5 = new Airport(16,75000.50);
        System.out.println(obj5.ram);

        Airport obj6 = new Airport(512,8);
        System.out.println(obj6.storage);

        Airport obj7 = new Airport("i7","HP");
        System.out.println(obj7.processor);

        Airport obj8 = new Airport("Black","Series");
        System.out.println(obj8.color);

        Airport obj9 = new Airport(15.6,1024);
        System.out.println(obj9.screenSize);

        Airport obj10 = new Airport(6000,14.0);
        System.out.println(obj10.battery);

        Airport obj11 = new Airport("Windows","Ryzen5");
        System.out.println(obj11.os);

        Airport obj12 = new Airport(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
