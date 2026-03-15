
class CityRunner {

    public static void main(String[] args) {

        City obj1 = new City(101);
        System.out.println(obj1.id);

        City obj2 = new City("BrandX");
        System.out.println(obj2.brand);

        City obj3 = new City("ModelX",102);
        System.out.println(obj3.model);

        City obj4 = new City(65000.75);
        System.out.println(obj4.price);

        City obj5 = new City(16,75000.50);
        System.out.println(obj5.ram);

        City obj6 = new City(512,8);
        System.out.println(obj6.storage);

        City obj7 = new City("i7","HP");
        System.out.println(obj7.processor);

        City obj8 = new City("Black","Series");
        System.out.println(obj8.color);

        City obj9 = new City(15.6,1024);
        System.out.println(obj9.screenSize);

        City obj10 = new City(6000,14.0);
        System.out.println(obj10.battery);

        City obj11 = new City("Windows","Ryzen5");
        System.out.println(obj11.os);

        City obj12 = new City(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
