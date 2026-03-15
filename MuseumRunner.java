
class MuseumRunner {

    public static void main(String[] args) {

        Museum obj1 = new Museum(101);
        System.out.println(obj1.id);

        Museum obj2 = new Museum("BrandX");
        System.out.println(obj2.brand);

        Museum obj3 = new Museum("ModelX",102);
        System.out.println(obj3.model);

        Museum obj4 = new Museum(65000.75);
        System.out.println(obj4.price);

        Museum obj5 = new Museum(16,75000.50);
        System.out.println(obj5.ram);

        Museum obj6 = new Museum(512,8);
        System.out.println(obj6.storage);

        Museum obj7 = new Museum("i7","HP");
        System.out.println(obj7.processor);

        Museum obj8 = new Museum("Black","Series");
        System.out.println(obj8.color);

        Museum obj9 = new Museum(15.6,1024);
        System.out.println(obj9.screenSize);

        Museum obj10 = new Museum(6000,14.0);
        System.out.println(obj10.battery);

        Museum obj11 = new Museum("Windows","Ryzen5");
        System.out.println(obj11.os);

        Museum obj12 = new Museum(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
