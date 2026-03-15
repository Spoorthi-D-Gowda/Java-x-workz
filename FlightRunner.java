
class FlightRunner {

    public static void main(String[] args) {

        Flight obj1 = new Flight(101);
        System.out.println(obj1.id);

        Flight obj2 = new Flight("BrandX");
        System.out.println(obj2.brand);

        Flight obj3 = new Flight("ModelX",102);
        System.out.println(obj3.model);

        Flight obj4 = new Flight(65000.75);
        System.out.println(obj4.price);

        Flight obj5 = new Flight(16,75000.50);
        System.out.println(obj5.ram);

        Flight obj6 = new Flight(512,8);
        System.out.println(obj6.storage);

        Flight obj7 = new Flight("i7","HP");
        System.out.println(obj7.processor);

        Flight obj8 = new Flight("Black","Series");
        System.out.println(obj8.color);

        Flight obj9 = new Flight(15.6,1024);
        System.out.println(obj9.screenSize);

        Flight obj10 = new Flight(6000,14.0);
        System.out.println(obj10.battery);

        Flight obj11 = new Flight("Windows","Ryzen5");
        System.out.println(obj11.os);

        Flight obj12 = new Flight(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
