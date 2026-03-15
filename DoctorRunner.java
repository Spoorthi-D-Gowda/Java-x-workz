
class DoctorRunner {

    public static void main(String[] args) {

        Doctor obj1 = new Doctor(101);
        System.out.println(obj1.id);

        Doctor obj2 = new Doctor("BrandX");
        System.out.println(obj2.brand);

        Doctor obj3 = new Doctor("ModelX",102);
        System.out.println(obj3.model);

        Doctor obj4 = new Doctor(65000.75);
        System.out.println(obj4.price);

        Doctor obj5 = new Doctor(16,75000.50);
        System.out.println(obj5.ram);

        Doctor obj6 = new Doctor(512,8);
        System.out.println(obj6.storage);

        Doctor obj7 = new Doctor("i7","HP");
        System.out.println(obj7.processor);

        Doctor obj8 = new Doctor("Black","Series");
        System.out.println(obj8.color);

        Doctor obj9 = new Doctor(15.6,1024);
        System.out.println(obj9.screenSize);

        Doctor obj10 = new Doctor(6000,14.0);
        System.out.println(obj10.battery);

        Doctor obj11 = new Doctor("Windows","Ryzen5");
        System.out.println(obj11.os);

        Doctor obj12 = new Doctor(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
