
class FoodRunner {

    public static void main(String[] args) {

        Food obj1 = new Food(101);
        System.out.println(obj1.id);

        Food obj2 = new Food("BrandX");
        System.out.println(obj2.brand);

        Food obj3 = new Food("ModelX",102);
        System.out.println(obj3.model);

        Food obj4 = new Food(65000.75);
        System.out.println(obj4.price);

        Food obj5 = new Food(16,75000.50);
        System.out.println(obj5.ram);

        Food obj6 = new Food(512,8);
        System.out.println(obj6.storage);

        Food obj7 = new Food("i7","HP");
        System.out.println(obj7.processor);

        Food obj8 = new Food("Black","Series");
        System.out.println(obj8.color);

        Food obj9 = new Food(15.6,1024);
        System.out.println(obj9.screenSize);

        Food obj10 = new Food(6000,14.0);
        System.out.println(obj10.battery);

        Food obj11 = new Food("Windows","Ryzen5");
        System.out.println(obj11.os);

        Food obj12 = new Food(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
