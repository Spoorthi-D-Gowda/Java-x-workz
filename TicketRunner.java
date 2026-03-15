
class TicketRunner {

    public static void main(String[] args) {

        Ticket obj1 = new Ticket(101);
        System.out.println(obj1.id);

        Ticket obj2 = new Ticket("BrandX");
        System.out.println(obj2.brand);

        Ticket obj3 = new Ticket("ModelX",102);
        System.out.println(obj3.model);

        Ticket obj4 = new Ticket(65000.75);
        System.out.println(obj4.price);

        Ticket obj5 = new Ticket(16,75000.50);
        System.out.println(obj5.ram);

        Ticket obj6 = new Ticket(512,8);
        System.out.println(obj6.storage);

        Ticket obj7 = new Ticket("i7","HP");
        System.out.println(obj7.processor);

        Ticket obj8 = new Ticket("Black","Series");
        System.out.println(obj8.color);

        Ticket obj9 = new Ticket(15.6,1024);
        System.out.println(obj9.screenSize);

        Ticket obj10 = new Ticket(6000,14.0);
        System.out.println(obj10.battery);

        Ticket obj11 = new Ticket("Windows","Ryzen5");
        System.out.println(obj11.os);

        Ticket obj12 = new Ticket(2,"Linux");
        System.out.println(obj12.warranty);

    }
}
