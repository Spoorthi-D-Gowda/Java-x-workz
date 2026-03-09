class BreadExecutor {

    public static void main(String[] args) {

        // External Array Declaration
        String[] outlets1 = {"Reliance", "DMart"};
        String[] ingredients1 = {"Flour", "Yeast", "Salt"};

        String[] outlets2 = {"BigBazaar", "Spar"};
        String[] ingredients2 = {"WheatFlour", "Salt", "Sugar"};

        String[] outlets3 = {"RelianceSmart", "More"};
        String[] ingredients3 = {"Wheat", "Oats", "Seeds"};

        String[] outlets4 = {"Nilgiris", "LocalBakery"};
        String[] ingredients4 = {"Flour", "Milk", "Sugar"};

        // Instance 1
        Bread bread1 = new Bread();
        bread1.type = "White Bread";
        bread1.shape = "Rectangle";
        bread1.outletNames = outlets1;
        bread1.ingredients = ingredients1;

        // Instance 2
        Bread bread2 = new Bread();
        bread2.type = "Brown Bread";
        bread2.shape = "Square";
        bread2.outletNames = outlets2;
        bread2.ingredients = ingredients2;

        // Instance 3
        Bread bread3 = new Bread();
        bread3.type = "Multigrain Bread";
        bread3.shape = "Rectangle";
        bread3.outletNames = outlets3;
        bread3.ingredients = ingredients3;

        // Instance 4
        Bread bread4 = new Bread();
        bread4.type = "Milk Bread";
        bread4.shape = "Round";
        bread4.outletNames = outlets4;
        bread4.ingredients = ingredients4;

        // Printing Bread1
        System.out.println(bread1.type);
        System.out.println(bread1.shape);

        for(String outlet : bread1.outletNames){
            System.out.println(outlet);
        }

        for(String item : bread1.ingredients){
            System.out.println(item);
        }

        System.out.println("-----------");

        // Printing Bread2
        System.out.println(bread2.type);
        System.out.println(bread2.shape);

        for(String outlet : bread2.outletNames){
            System.out.println(outlet);
        }

        for(String item : bread2.ingredients){
            System.out.println(item);
        }

        System.out.println("-----------");

        // Printing Bread3
        System.out.println(bread3.type);
        System.out.println(bread3.shape);

        for(String outlet : bread3.outletNames){
            System.out.println(outlet);
        }

        for(String item : bread3.ingredients){
            System.out.println(item);
        }

        System.out.println("-----------");

        // Printing Bread4
        System.out.println(bread4.type);
        System.out.println(bread4.shape);

        for(String outlet : bread4.outletNames){
            System.out.println(outlet);
        }

        for(String item : bread4.ingredients){
            System.out.println(item);
        }

    }
}