
class BankRunner {

    public static void main(String[] args) {

        Bank obj1 = new Bank(101);
        System.out.println(obj1.id);

        Bank obj2 = new Bank("BrandX");
        System.out.println(obj2.brand);

        Bank obj3 = new Bank("ModelX",102);
        System.out.println(obj3.model);

        Bank obj4 = new Bank(65000.75);
        System.out.println(obj4.price);

        Bank obj5 = new Bank(16,75000.50);
        System.out.println(obj5.ram);

        Bank obj6 = new Bank(512,8);
        System.out.println(obj6.storage);

        Bank obj7 = new Bank("i7","HP");
        System.out.println(obj7.processor);

        Bank obj8 = new Bank("Black","Series");
        System.out.println(obj8.color);

        Bank obj9 = new Bank(15.6,1024);
        System.out.println(obj9.screenSize);

        Bank obj10 = new Bank(6000,14.0);
        System.out.println(obj10.battery);

        Bank obj11 = new Bank("Windows","Ryzen5");
        System.out.println(obj11.os);

        Bank obj12 = new Bank(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
