
class StadiumRunner {

    public static void main(String[] args) {

        Stadium obj1 = new Stadium(101);
        System.out.println(obj1.id);

        Stadium obj2 = new Stadium("BrandX");
        System.out.println(obj2.brand);

        Stadium obj3 = new Stadium("ModelX",102);
        System.out.println(obj3.model);

        Stadium obj4 = new Stadium(65000.75);
        System.out.println(obj4.price);

        Stadium obj5 = new Stadium(16,75000.50);
        System.out.println(obj5.ram);

        Stadium obj6 = new Stadium(512,8);
        System.out.println(obj6.storage);

        Stadium obj7 = new Stadium("i7","HP");
        System.out.println(obj7.processor);

        Stadium obj8 = new Stadium("Black","Series");
        System.out.println(obj8.color);

        Stadium obj9 = new Stadium(15.6,1024);
        System.out.println(obj9.screenSize);

        Stadium obj10 = new Stadium(6000,14.0);
        System.out.println(obj10.battery);

        Stadium obj11 = new Stadium("Windows","Ryzen5");
        System.out.println(obj11.os);

        Stadium obj12 = new Stadium(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
