
class LaboratoryRunner {

    public static void main(String[] args) {

        Laboratory obj1 = new Laboratory(101);
        System.out.println(obj1.id);

        Laboratory obj2 = new Laboratory("BrandX");
        System.out.println(obj2.brand);

        Laboratory obj3 = new Laboratory("ModelX",102);
        System.out.println(obj3.model);

        Laboratory obj4 = new Laboratory(65000.75);
        System.out.println(obj4.price);

        Laboratory obj5 = new Laboratory(16,75000.50);
        System.out.println(obj5.ram);

        Laboratory obj6 = new Laboratory(512,8);
        System.out.println(obj6.storage);

        Laboratory obj7 = new Laboratory("i7","HP");
        System.out.println(obj7.processor);

        Laboratory obj8 = new Laboratory("Black","Series");
        System.out.println(obj8.color);

        Laboratory obj9 = new Laboratory(15.6,1024);
        System.out.println(obj9.screenSize);

        Laboratory obj10 = new Laboratory(6000,14.0);
        System.out.println(obj10.battery);

        Laboratory obj11 = new Laboratory("Windows","Ryzen5");
        System.out.println(obj11.os);

        Laboratory obj12 = new Laboratory(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
