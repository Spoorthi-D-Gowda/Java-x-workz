
class CompanyRunner {

    public static void main(String[] args) {

        Company obj1 = new Company(101);
        System.out.println(obj1.id);

        Company obj2 = new Company("BrandX");
        System.out.println(obj2.brand);

        Company obj3 = new Company("ModelX",102);
        System.out.println(obj3.model);

        Company obj4 = new Company(65000.75);
        System.out.println(obj4.price);

        Company obj5 = new Company(16,75000.50);
        System.out.println(obj5.ram);

        Company obj6 = new Company(512,8);
        System.out.println(obj6.storage);

        Company obj7 = new Company("i7","HP");
        System.out.println(obj7.processor);

        Company obj8 = new Company("Black","Series");
        System.out.println(obj8.color);

        Company obj9 = new Company(15.6,1024);
        System.out.println(obj9.screenSize);

        Company obj10 = new Company(6000,14.0);
        System.out.println(obj10.battery);

        Company obj11 = new Company("Windows","Ryzen5");
        System.out.println(obj11.os);

        Company obj12 = new Company(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
