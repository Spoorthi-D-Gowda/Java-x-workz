class BunExecutor {

    public static void main(String[] args) {

        // External Array Declaration
        String[] ingredients1 = {"Flour","Salt","Yeast"};
        String[] outlets1 = {"Reliance","DMart"};

        String[] ingredients2 = {"Flour","Milk","Sugar"};
        String[] outlets2 = {"Spar","Big Bazaar"};

        String[] ingredients3 = {"Flour","Butter","Salt"};
        String[] outlets3 = {"Nilgiris","Local Bakery"};

        String[] ingredients4 = {"Wheat","Salt","Yeast"};
        String[] outlets4 = {"Reliance Smart","More"};

        // Instance 1
        Bun bun1 = new Bun();
        bun1.name = "Burger Bun";
        bun1.brand = "Britannia";
        bun1.price = 25;
        bun1.shape = "Round";
        bun1.flavor = "Plain";
        bun1.quantity = 4;
        bun1.weight = 200;
        bun1.fresh = true;
        bun1.size = "Medium";
        bun1.color = "Brown";
        bun1.ingredients = ingredients1;
        bun1.outlets = outlets1;

        // Instance 2
        Bun bun2 = new Bun();
        bun2.name = "HotDog Bun";
        bun2.brand = "Harvest";
        bun2.price = 30;
        bun2.shape = "Oval";
        bun2.flavor = "Butter";
        bun2.quantity = 6;
        bun2.weight = 250;
        bun2.fresh = true;
        bun2.size = "Large";
        bun2.color = "Light Brown";
        bun2.ingredients = ingredients2;
        bun2.outlets = outlets2;

        // Instance 3
        Bun bun3 = new Bun();
        bun3.name = "Milk Bun";
        bun3.brand = "Local Bakery";
        bun3.price = 20;
        bun3.shape = "Round";
        bun3.flavor = "Sweet";
        bun3.quantity = 5;
        bun3.weight = 180;
        bun3.fresh = true;
        bun3.size = "Small";
        bun3.color = "Golden";
        bun3.ingredients = ingredients3;
        bun3.outlets = outlets3;

        // Instance 4
        Bun bun4 = new Bun();
        bun4.name = "Wheat Bun";
        bun4.brand = "Britannia";
        bun4.price = 35;
        bun4.shape = "Round";
        bun4.flavor = "Wheat";
        bun4.quantity = 4;
        bun4.weight = 220;
        bun4.fresh = true;
        bun4.size = "Medium";
        bun4.color = "Dark Brown";
        bun4.ingredients = ingredients4;
        bun4.outlets = outlets4;

        // Printing Bun1
        System.out.println(bun1.name);
        System.out.println(bun1.brand);
        System.out.println(bun1.price);
        System.out.println(bun1.shape);
        System.out.println(bun1.flavor);
        System.out.println(bun1.quantity);
        System.out.println(bun1.weight);
        System.out.println(bun1.fresh);
        System.out.println(bun1.size);
        System.out.println(bun1.color);

        for(String item : bun1.ingredients){
            System.out.println(item);
        }

        for(String place : bun1.outlets){
            System.out.println(place);
        }

        System.out.println("--------------");

        // Printing Bun2
        System.out.println(bun2.name);
        System.out.println(bun2.brand);

        for(String item : bun2.ingredients){
            System.out.println(item);
        }

        for(String place : bun2.outlets){
            System.out.println(place);
        }

        System.out.println("--------------");

        // Printing Bun3
        System.out.println(bun3.name);
        System.out.println(bun3.brand);

        for(String item : bun3.ingredients){
            System.out.println(item);
        }

        for(String place : bun3.outlets){
            System.out.println(place);
        }

        System.out.println("--------------");

        // Printing Bun4
        System.out.println(bun4.name);
        System.out.println(bun4.brand);

        for(String item : bun4.ingredients){
            System.out.println(item);
        }

        for(String place : bun4.outlets){
            System.out.println(place);
        }

    }
}