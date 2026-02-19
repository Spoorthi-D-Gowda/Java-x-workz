class UberEats {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "chicken biryani") { price = 219; return price; }
        if (foodName == "mutton biryani") { price = 259; return price; }
        if (foodName == "egg biryani") { price = 179; return price; }
        if (foodName == "chicken fried rice") { price = 189; return price; }
        if (foodName == "egg fried rice") { price = 169; return price; }
        if (foodName == "chicken noodles") { price = 199; return price; }
        if (foodName == "egg noodles") { price = 179; return price; }
        if (foodName == "chicken 65") { price = 229; return price; }
        if (foodName == "chilli chicken") { price = 239; return price; }
        if (foodName == "chicken lollipop") { price = 249; return price; }

        if (foodName == "butter chicken") { price = 269; return price; }
        if (foodName == "chicken tikka") { price = 259; return price; }
        if (foodName == "tandoori chicken") { price = 289; return price; }
        if (foodName == "chicken curry") { price = 219; return price; }
        if (foodName == "mutton curry") { price = 279; return price; }
        if (foodName == "fish curry") { price = 249; return price; }
        if (foodName == "prawn curry") { price = 299; return price; }
        if (foodName == "keema masala") { price = 269; return price; }
        if (foodName == "chicken korma") { price = 259; return price; }
        if (foodName == "egg curry") { price = 179; return price; }

        if (foodName == "chicken shawarma") { price = 199; return price; }
        if (foodName == "grilled chicken") { price = 229; return price; }
        if (foodName == "peri peri chicken") { price = 239; return price; }
        if (foodName == "bbq chicken wings") { price = 249; return price; }
        if (foodName == "chicken popcorn") { price = 189; return price; }

        if (foodName == "chicken burger") { price = 179; return price; }
        if (foodName == "double chicken burger") { price = 209; return price; }
        if (foodName == "zinger burger") { price = 199; return price; }
        if (foodName == "chicken sandwich") { price = 169; return price; }
        if (foodName == "club sandwich") { price = 189; return price; }

        if (foodName == "pepperoni pizza") { price = 299; return price; }
        if (foodName == "chicken sausage pizza") { price = 289; return price; }
        if (foodName == "meat lovers pizza") { price = 319; return price; }
        if (foodName == "bbq chicken pizza") { price = 309; return price; }
        if (foodName == "hawaiian pizza") { price = 299; return price; }

        if (foodName == "chicken wrap") { price = 179; return price; }
        if (foodName == "chicken taco") { price = 189; return price; }
        if (foodName == "chicken burrito") { price = 209; return price; }
        if (foodName == "chicken quesadilla") { price = 219; return price; }
        if (foodName == "chicken nachos") { price = 199; return price; }

        if (foodName == "fish fingers") { price = 189; return price; }
        if (foodName == "prawn fry") { price = 259; return price; }
        if (foodName == "crab masala") { price = 289; return price; }
        if (foodName == "mutton kebab") { price = 279; return price; }
        if (foodName == "seekh kebab") { price = 269; return price; }

        if (foodName == "chicken pasta") { price = 199; return price; }
        if (foodName == "white sauce pasta chicken") { price = 219; return price; }
        if (foodName == "red sauce pasta chicken") { price = 209; return price; }
        if (foodName == "lasagna chicken") { price = 229; return price; }
        if (foodName == "mac and cheese chicken") { price = 199; return price; }

        if (foodName == "chicken ramen") { price = 189; return price; }
        if (foodName == "spicy chicken soup") { price = 159; return price; }
        if (foodName == "chicken hot dog") { price = 169; return price; }
        if (foodName == "loaded chicken fries") { price = 199; return price; }
        if (foodName == "chicken steak") { price = 299; return price; }

        else { 
            System.out.println("food is not available in UberEats"); 
        }

        return price;
    }
}
