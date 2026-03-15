
class GalleryRunner {

    public static void main(String[] args) {

        Gallery obj1 = new Gallery(101);
        System.out.println(obj1.id);

        Gallery obj2 = new Gallery("BrandX");
        System.out.println(obj2.brand);

        Gallery obj3 = new Gallery("ModelX",102);
        System.out.println(obj3.model);

        Gallery obj4 = new Gallery(65000.75);
        System.out.println(obj4.price);

        Gallery obj5 = new Gallery(16,75000.50);
        System.out.println(obj5.ram);

        Gallery obj6 = new Gallery(512,8);
        System.out.println(obj6.storage);

        Gallery obj7 = new Gallery("i7","HP");
        System.out.println(obj7.processor);

        Gallery obj8 = new Gallery("Black","Series");
        System.out.println(obj8.color);

        Gallery obj9 = new Gallery(15.6,1024);
        System.out.println(obj9.screenSize);

        Gallery obj10 = new Gallery(6000,14.0);
        System.out.println(obj10.battery);

        Gallery obj11 = new Gallery("Windows","Ryzen5");
        System.out.println(obj11.os);

        Gallery obj12 = new Gallery(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
