
class HotelRunner {

    public static void main(String[] args) {

        Hotel obj1 = new Hotel(101);
        System.out.println(obj1.id);

        Hotel obj2 = new Hotel("BrandX");
        System.out.println(obj2.brand);

        Hotel obj3 = new Hotel("ModelX",102);
        System.out.println(obj3.model);

        Hotel obj4 = new Hotel(65000.75);
        System.out.println(obj4.price);

        Hotel obj5 = new Hotel(16,75000.50);
        System.out.println(obj5.ram);

        Hotel obj6 = new Hotel(512,8);
        System.out.println(obj6.storage);

        Hotel obj7 = new Hotel("i7","HP");
        System.out.println(obj7.processor);

        Hotel obj8 = new Hotel("Black","Series");
        System.out.println(obj8.color);

        Hotel obj9 = new Hotel(15.6,1024);
        System.out.println(obj9.screenSize);

        Hotel obj10 = new Hotel(6000,14.0);
        System.out.println(obj10.battery);

        Hotel obj11 = new Hotel("Windows","Ryzen5");
        System.out.println(obj11.os);

        Hotel obj12 = new Hotel(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
