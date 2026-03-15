
class HospitalRunner {

    public static void main(String[] args) {

        Hospital obj1 = new Hospital(101);
        System.out.println(obj1.id);

        Hospital obj2 = new Hospital("BrandX");
        System.out.println(obj2.brand);

        Hospital obj3 = new Hospital("ModelX",102);
        System.out.println(obj3.model);

        Hospital obj4 = new Hospital(65000.75);
        System.out.println(obj4.price);

        Hospital obj5 = new Hospital(16,75000.50);
        System.out.println(obj5.ram);

        Hospital obj6 = new Hospital(512,8);
        System.out.println(obj6.storage);

        Hospital obj7 = new Hospital("i7","HP");
        System.out.println(obj7.processor);

        Hospital obj8 = new Hospital("Black","Series");
        System.out.println(obj8.color);

        Hospital obj9 = new Hospital(15.6,1024);
        System.out.println(obj9.screenSize);

        Hospital obj10 = new Hospital(6000,14.0);
        System.out.println(obj10.battery);

        Hospital obj11 = new Hospital("Windows","Ryzen5");
        System.out.println(obj11.os);

        Hospital obj12 = new Hospital(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
