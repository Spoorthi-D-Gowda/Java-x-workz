
class CustomerRunner {

    public static void main(String[] args) {

        Customer obj1 = new Customer(101);
        System.out.println(obj1.id);

        Customer obj2 = new Customer("BrandX");
        System.out.println(obj2.brand);

        Customer obj3 = new Customer("ModelX",102);
        System.out.println(obj3.model);

        Customer obj4 = new Customer(65000.75);
        System.out.println(obj4.price);

        Customer obj5 = new Customer(16,75000.50);
        System.out.println(obj5.ram);

        Customer obj6 = new Customer(512,8);
        System.out.println(obj6.storage);

        Customer obj7 = new Customer("i7","HP");
        System.out.println(obj7.processor);

        Customer obj8 = new Customer("Black","Series");
        System.out.println(obj8.color);

        Customer obj9 = new Customer(15.6,1024);
        System.out.println(obj9.screenSize);

        Customer obj10 = new Customer(6000,14.0);
        System.out.println(obj10.battery);

        Customer obj11 = new Customer("Windows","Ryzen5");
        System.out.println(obj11.os);

        Customer obj12 = new Customer(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
