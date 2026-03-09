class HappyDentExecutor {

    public static void main(String[] args) {

        // External Array Declaration
        String[] ingredients1 = {"Sugar", "Mint", "GumBase"};
        String[] outlets1 = {"Reliance", "DMart"};

        String[] ingredients2 = {"Mint", "Sweetener", "GumBase"};
        String[] outlets2 = {"Spar", "BigBazaar"};

        String[] ingredients3 = {"Mint", "SugarFreeBase", "Flavor"};
        String[] outlets3 = {"More", "RelianceSmart"};

        String[] ingredients4 = {"Mint", "Sweetener", "GumBase"};
        String[] outlets4 = {"LocalStore", "Nilgiris"};

        // Instance 1
        HappyDent h1 = new HappyDent();
        h1.brand = "HappyDent";
        h1.flavor = "Mint";
        h1.price = 10;
        h1.quantity = 5;
        h1.sugarFree = false;
        h1.manufacturer = "Perfetti";
        h1.ingredients = ingredients1;
        h1.outlets = outlets1;

        // Instance 2
        HappyDent h2 = new HappyDent();
        h2.brand = "HappyDent";
        h2.flavor = "StrongMint";
        h2.price = 15;
        h2.quantity = 6;
        h2.sugarFree = true;
        h2.manufacturer = "Perfetti";
        h2.ingredients = ingredients2;
        h2.outlets = outlets2;

        // Instance 3
        HappyDent h3 = new HappyDent();
        h3.brand = "HappyDentWhite";
        h3.flavor = "FreshMint";
        h3.price = 20;
        h3.quantity = 8;
        h3.sugarFree = true;
        h3.manufacturer = "Perfetti";
        h3.ingredients = ingredients3;
        h3.outlets = outlets3;

        // Instance 4
        HappyDent h4 = new HappyDent();
        h4.brand = "HappyDent";
        h4.flavor = "CoolMint";
        h4.price = 12;
        h4.quantity = 4;
        h4.sugarFree = false;
        h4.manufacturer = "Perfetti";
        h4.ingredients = ingredients4;
        h4.outlets = outlets4;

        // Printing Instance 1
        System.out.println(h1.brand);
        System.out.println(h1.flavor);
        System.out.println(h1.price);
        System.out.println(h1.quantity);
        System.out.println(h1.sugarFree);
        System.out.println(h1.manufacturer);

        for(String item : h1.ingredients){
            System.out.println(item);
        }

        for(String place : h1.outlets){
            System.out.println(place);
        }

        System.out.println("------------");

        // Printing Instance 2
        System.out.println(h2.brand);
        System.out.println(h2.flavor);
        System.out.println(h2.price);
        System.out.println(h2.quantity);
        System.out.println(h2.sugarFree);
        System.out.println(h2.manufacturer);

        for(String item : h2.ingredients){
            System.out.println(item);
        }

        for(String place : h2.outlets){
            System.out.println(place);
        }

        System.out.println("------------");

        // Printing Instance 3
        System.out.println(h3.brand);
        System.out.println(h3.flavor);
        System.out.println(h3.price);
        System.out.println(h3.quantity);
        System.out.println(h3.sugarFree);
        System.out.println(h3.manufacturer);

        for(String item : h3.ingredients){
            System.out.println(item);
        }

        for(String place : h3.outlets){
            System.out.println(place);
        }

        System.out.println("------------");

        // Printing Instance 4
        System.out.println(h4.brand);
        System.out.println(h4.flavor);
        System.out.println(h4.price);
        System.out.println(h4.quantity);
        System.out.println(h4.sugarFree);
        System.out.println(h4.manufacturer);

        for(String item : h4.ingredients){
            System.out.println(item);
        }

        for(String place : h4.outlets){
            System.out.println(place);
        }

    }
}