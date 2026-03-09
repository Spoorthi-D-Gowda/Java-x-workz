class AirConditionerExecutor {

    public static void main(String[] args) {

        // External Array Declaration
        String[] colors1 = {"White", "Silver"};
        String[] colors2 = {"White", "Black"};
        String[] colors3 = {"Grey", "Silver"};
        String[] colors4 = {"White", "Gold"};

        // Instance 1
        AirConditioner ac1 = new AirConditioner();
        ac1.brand = "LG";
        ac1.model = "LG123";
        ac1.price = 45000;
        ac1.type = "Split";
        ac1.weight = 30;
        ac1.colors = colors1;
        ac1.warranty = 5;
        ac1.working = true;

        // Instance 2
        AirConditioner ac2 = new AirConditioner();
        ac2.brand = "Samsung";
        ac2.model = "SAM456";
        ac2.price = 42000;
        ac2.type = "Window";
        ac2.weight = 35;
        ac2.colors = colors2;
        ac2.warranty = 3;
        ac2.working = true;

        // Instance 3
        AirConditioner ac3 = new AirConditioner();
        ac3.brand = "Voltas";
        ac3.model = "VOL789";
        ac3.price = 38000;
        ac3.type = "Split";
        ac3.weight = 28;
        ac3.colors = colors3;
        ac3.warranty = 4;
        ac3.working = true;

        // Instance 4
        AirConditioner ac4 = new AirConditioner();
        ac4.brand = "Daikin";
        ac4.model = "DAI321";
        ac4.price = 50000;
        ac4.type = "Split";
        ac4.weight = 32;
        ac4.colors = colors4;
        ac4.warranty = 5;
        ac4.working = true;

        // Printing AC1
        System.out.println(ac1.brand);
        System.out.println(ac1.model);
        System.out.println(ac1.price);
        System.out.println(ac1.type);
        System.out.println(ac1.weight);
        System.out.println(ac1.warranty);
        System.out.println(ac1.working);

        for(String color : ac1.colors){
            System.out.println(color);
        }

        System.out.println("-------------");

        // Printing AC2
        System.out.println(ac2.brand);
        System.out.println(ac2.model);
        System.out.println(ac2.price);
        System.out.println(ac2.type);
        System.out.println(ac2.weight);
        System.out.println(ac2.warranty);
        System.out.println(ac2.working);

        for(String color : ac2.colors){
            System.out.println(color);
        }

        System.out.println("-------------");

        // Printing AC3
        System.out.println(ac3.brand);
        System.out.println(ac3.model);
        System.out.println(ac3.price);
        System.out.println(ac3.type);
        System.out.println(ac3.weight);
        System.out.println(ac3.warranty);
        System.out.println(ac3.working);

        for(String color : ac3.colors){
            System.out.println(color);
        }

        System.out.println("-------------");

        // Printing AC4
        System.out.println(ac4.brand);
        System.out.println(ac4.model);
        System.out.println(ac4.price);
        System.out.println(ac4.type);
        System.out.println(ac4.weight);
        System.out.println(ac4.warranty);
        System.out.println(ac4.working);

        for(String color : ac4.colors){
            System.out.println(color);
        }

    }
}