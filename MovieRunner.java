
class MovieRunner {

    public static void main(String[] args) {

        Movie obj1 = new Movie(101);
        System.out.println(obj1.id);

        Movie obj2 = new Movie("BrandX");
        System.out.println(obj2.brand);

        Movie obj3 = new Movie("ModelX",102);
        System.out.println(obj3.model);

        Movie obj4 = new Movie(65000.75);
        System.out.println(obj4.price);

        Movie obj5 = new Movie(16,75000.50);
        System.out.println(obj5.ram);

        Movie obj6 = new Movie(512,8);
        System.out.println(obj6.storage);

        Movie obj7 = new Movie("i7","HP");
        System.out.println(obj7.processor);

        Movie obj8 = new Movie("Black","Series");
        System.out.println(obj8.color);

        Movie obj9 = new Movie(15.6,1024);
        System.out.println(obj9.screenSize);

        Movie obj10 = new Movie(6000,14.0);
        System.out.println(obj10.battery);

        Movie obj11 = new Movie("Windows","Ryzen5");
        System.out.println(obj11.os);

        Movie obj12 = new Movie(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
