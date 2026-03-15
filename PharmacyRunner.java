
class PharmacyRunner {

    public static void main(String[] args) {

        Pharmacy obj1 = new Pharmacy(101);
        System.out.println(obj1.id);

        Pharmacy obj2 = new Pharmacy("BrandX");
        System.out.println(obj2.brand);

        Pharmacy obj3 = new Pharmacy("ModelX",102);
        System.out.println(obj3.model);

        Pharmacy obj4 = new Pharmacy(65000.75);
        System.out.println(obj4.price);

        Pharmacy obj5 = new Pharmacy(16,75000.50);
        System.out.println(obj5.ram);

        Pharmacy obj6 = new Pharmacy(512,8);
        System.out.println(obj6.storage);

        Pharmacy obj7 = new Pharmacy("i7","HP");
        System.out.println(obj7.processor);

        Pharmacy obj8 = new Pharmacy("Black","Series");
        System.out.println(obj8.color);

        Pharmacy obj9 = new Pharmacy(15.6,1024);
        System.out.println(obj9.screenSize);

        Pharmacy obj10 = new Pharmacy(6000,14.0);
        System.out.println(obj10.battery);

        Pharmacy obj11 = new Pharmacy("Windows","Ryzen5");
        System.out.println(obj11.os);

        Pharmacy obj12 = new Pharmacy(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
