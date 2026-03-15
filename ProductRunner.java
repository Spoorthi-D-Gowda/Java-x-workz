
class ProductRunner {

    public static void main(String[] args) {

        Product obj1 = new Product(101);
        System.out.println(obj1.id);

        Product obj2 = new Product("BrandX");
        System.out.println(obj2.brand);

        Product obj3 = new Product("ModelX",102);
        System.out.println(obj3.model);

        Product obj4 = new Product(65000.75);
        System.out.println(obj4.price);

        Product obj5 = new Product(16,75000.50);
        System.out.println(obj5.ram);

        Product obj6 = new Product(512,8);
        System.out.println(obj6.storage);

        Product obj7 = new Product("i7","HP");
        System.out.println(obj7.processor);

        Product obj8 = new Product("Black","Series");
        System.out.println(obj8.color);

        Product obj9 = new Product(15.6,1024);
        System.out.println(obj9.screenSize);

        Product obj10 = new Product(6000,14.0);
        System.out.println(obj10.battery);

        Product obj11 = new Product("Windows","Ryzen5");
        System.out.println(obj11.os);

        Product obj12 = new Product(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
