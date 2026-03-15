
class RestaurantRunner {

    public static void main(String[] args) {

        Restaurant obj1 = new Restaurant(101);
        System.out.println(obj1.id);

        Restaurant obj2 = new Restaurant("BrandX");
        System.out.println(obj2.brand);

        Restaurant obj3 = new Restaurant("ModelX",102);
        System.out.println(obj3.model);

        Restaurant obj4 = new Restaurant(65000.75);
        System.out.println(obj4.price);

        Restaurant obj5 = new Restaurant(16,75000.50);
        System.out.println(obj5.ram);

        Restaurant obj6 = new Restaurant(512,8);
        System.out.println(obj6.storage);

        Restaurant obj7 = new Restaurant("i7","HP");
        System.out.println(obj7.processor);

        Restaurant obj8 = new Restaurant("Black","Series");
        System.out.println(obj8.color);

        Restaurant obj9 = new Restaurant(15.6,1024);
        System.out.println(obj9.screenSize);

        Restaurant obj10 = new Restaurant(6000,14.0);
        System.out.println(obj10.battery);

        Restaurant obj11 = new Restaurant("Windows","Ryzen5");
        System.out.println(obj11.os);

        Restaurant obj12 = new Restaurant(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
