
class LibraryRunner {

    public static void main(String[] args) {

        Library obj1 = new Library(101);
        System.out.println(obj1.id);

        Library obj2 = new Library("BrandX");
        System.out.println(obj2.brand);

        Library obj3 = new Library("ModelX",102);
        System.out.println(obj3.model);

        Library obj4 = new Library(65000.75);
        System.out.println(obj4.price);

        Library obj5 = new Library(16,75000.50);
        System.out.println(obj5.ram);

        Library obj6 = new Library(512,8);
        System.out.println(obj6.storage);

        Library obj7 = new Library("i7","HP");
        System.out.println(obj7.processor);

        Library obj8 = new Library("Black","Series");
        System.out.println(obj8.color);

        Library obj9 = new Library(15.6,1024);
        System.out.println(obj9.screenSize);

        Library obj10 = new Library(6000,14.0);
        System.out.println(obj10.battery);

        Library obj11 = new Library("Windows","Ryzen5");
        System.out.println(obj11.os);

        Library obj12 = new Library(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
