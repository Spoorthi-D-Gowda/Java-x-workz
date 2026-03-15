
class BookRunner {

    public static void main(String[] args) {

        Book obj1 = new Book(101);
        System.out.println(obj1.id);

        Book obj2 = new Book("BrandX");
        System.out.println(obj2.brand);

        Book obj3 = new Book("ModelX",102);
        System.out.println(obj3.model);

        Book obj4 = new Book(65000.75);
        System.out.println(obj4.price);

        Book obj5 = new Book(16,75000.50);
        System.out.println(obj5.ram);

        Book obj6 = new Book(512,8);
        System.out.println(obj6.storage);

        Book obj7 = new Book("i7","HP");
        System.out.println(obj7.processor);

        Book obj8 = new Book("Black","Series");
        System.out.println(obj8.color);

        Book obj9 = new Book(15.6,1024);
        System.out.println(obj9.screenSize);

        Book obj10 = new Book(6000,14.0);
        System.out.println(obj10.battery);

        Book obj11 = new Book("Windows","Ryzen5");
        System.out.println(obj11.os);

        Book obj12 = new Book(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
