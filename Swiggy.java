class Swiggy {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "aloo paratha") { price = 89; return price; }
        else if (foodName == "paneer paratha") { price = 109; return price; }
        else if (foodName == "gobi paratha") { price = 99; return price; }
        else if (foodName == "methi paratha") { price = 95; return price; }
        else if (foodName == "lachha paratha") { price = 119; return price; }
        else if (foodName == "palak paratha") { price = 105; return price; }
        else if (foodName == "mix veg paratha") { price = 115; return price; }

        else if (foodName == "veg hakka noodles") { price = 149; return price; }
        else if (foodName == "paneer noodles") { price = 169; return price; }
        else if (foodName == "singapore noodles") { price = 179; return price; }
        else if (foodName == "veg chowmein") { price = 139; return price; }
        else if (foodName == "american chop suey") { price = 199; return price; }

        else if (foodName == "veg momos") { price = 129; return price; }
        else if (foodName == "paneer momos") { price = 149; return price; }
        else if (foodName == "fried momos") { price = 159; return price; }
        else if (foodName == "tandoori momos") { price = 179; return price; }
        else if (foodName == "cheese momos") { price = 169; return price; }

        else if (foodName == "pav bhaji") { price = 139; return price; }
        else if (foodName == "cheese pav bhaji") { price = 159; return price; }
        else if (foodName == "masala pav") { price = 99; return price; }
        else if (foodName == "vada pav") { price = 59; return price; }
        else if (foodName == "dabeli") { price = 69; return price; }

        else if (foodName == "falafel wrap") { price = 189; return price; }
        else if (foodName == "hummus pita") { price = 199; return price; }
        else if (foodName == "shawarma veg") { price = 179; return price; }
        else if (foodName == "paneer shawarma") { price = 199; return price; }

        else if (foodName == "veg tacos") { price = 189; return price; }
        else if (foodName == "bean burrito") { price = 209; return price; }
        else if (foodName == "quesadilla veg") { price = 199; return price; }
        else if (foodName == "nachos cheese") { price = 179; return price; }

        else if (foodName == "veg cutlet") { price = 89; return price; }
        else if (foodName == "paneer cutlet") { price = 109; return price; }
        else if (foodName == "veg fingers") { price = 119; return price; }

        else if (foodName == "fruit salad") { price = 129; return price; }
        else if (foodName == "custard") { price = 99; return price; }
        else if (foodName == "caramel pudding") { price = 149; return price; }

        else if (foodName == "butterscotch shake") { price = 159; return price; }
        else if (foodName == "oreo shake") { price = 169; return price; }
        else if (foodName == "kitkat shake") { price = 179; return price; }
        else if (foodName == "banana shake") { price = 139; return price; }

        else if (foodName == "cold coffee") { price = 149; return price; }
        else if (foodName == "mocha coffee") { price = 159; return price; }
        else if (foodName == "cappuccino") { price = 169; return price; }

        else if (foodName == "lemon soda") { price = 89; return price; }
        else if (foodName == "mint mojito") { price = 129; return price; }
        else if (foodName == "blue lagoon") { price = 139; return price; }

        else if (foodName == "veg club sandwich") { price = 159; return price; }
        else if (foodName == "paneer sandwich") { price = 149; return price; }
        else if (foodName == "cheese sandwich") { price = 139; return price; }

        else if (foodName == "spring rolls") { price = 149; return price; }
        else if (foodName == "cheese balls") { price = 159; return price; }
        else if (foodName == "garlic bread") { price = 129; return price; }

        else if (foodName == "veg pizza slice") { price = 119; return price; }
        else if (foodName == "paneer pizza slice") { price = 139; return price; }

        else {
            System.out.println("food is not available in Swiggy");
        }

        return price;
    }
}
