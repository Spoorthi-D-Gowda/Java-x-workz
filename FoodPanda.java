class FoodPanda {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "veg burger combo") { price = 149; return price; }
        if (foodName == "chicken burger combo") { price = 179; return price; }
        if (foodName == "veg pizza combo") { price = 199; return price; }
        if (foodName == "chicken pizza combo") { price = 229; return price; }
        if (foodName == "family pizza pack") { price = 499; return price; }

        if (foodName == "veg fried noodles") { price = 139; return price; }
        if (foodName == "chicken fried noodles") { price = 169; return price; }
        if (foodName == "veg schezwan rice") { price = 149; return price; }
        if (foodName == "chicken schezwan rice") { price = 189; return price; }
        if (foodName == "egg schezwan rice") { price = 159; return price; }

        if (foodName == "veg manchurian dry") { price = 149; return price; }
        if (foodName == "chicken manchurian dry") { price = 199; return price; }
        if (foodName == "veg spring roll") { price = 119; return price; }
        if (foodName == "chicken spring roll") { price = 149; return price; }
        if (foodName == "veg fried momos") { price = 139; return price; }

        if (foodName == "paneer butter masala") { price = 219; return price; }
        if (foodName == "dal fry") { price = 159; return price; }
        if (foodName == "veg kadai") { price = 199; return price; }
        if (foodName == "chicken kadai") { price = 249; return price; }
        if (foodName == "egg masala") { price = 179; return price; }

        if (foodName == "plain rice bowl") { price = 99; return price; }
        if (foodName == "curd rice bowl") { price = 119; return price; }
        if (foodName == "lemon rice bowl") { price = 129; return price; }
        if (foodName == "veg noodles bowl") { price = 139; return price; }
        if (foodName == "chicken noodles bowl") { price = 169; return price; }

        if (foodName == "veg meal box") { price = 199; return price; }
        if (foodName == "non veg meal box") { price = 249; return price; }
        if (foodName == "family biryani pack") { price = 599; return price; }
        if (foodName == "veg biryani bucket") { price = 349; return price; }
        if (foodName == "chicken biryani bucket") { price = 399; return price; }

        if (foodName == "veg wrap combo") { price = 159; return price; }
        if (foodName == "chicken wrap combo") { price = 189; return price; }
        if (foodName == "veg sandwich combo") { price = 149; return price; }
        if (foodName == "grilled chicken sandwich") { price = 199; return price; }
        if (foodName == "veg taco combo") { price = 169; return price; }

        if (foodName == "chicken taco combo") { price = 199; return price; }
        if (foodName == "veg pasta combo") { price = 179; return price; }
        if (foodName == "chicken pasta combo") { price = 209; return price; }
        if (foodName == "family pasta tray") { price = 449; return price; }
        if (foodName == "veg hot dog") { price = 119; return price; }

        if (foodName == "chicken hot dog") { price = 149; return price; }
        if (foodName == "veg combo meal") { price = 199; return price; }
        if (foodName == "non veg combo meal") { price = 249; return price; }
        if (foodName == "veg party pack") { price = 399; return price; }
        if (foodName == "non veg party pack") { price = 499; return price; }

        if (foodName == "chocolate cake slice") { price = 99; return price; }
        if (foodName == "strawberry cake slice") { price = 109; return price; }
        if (foodName == "black forest cake") { price = 119; return price; }
        if (foodName == "vanilla cupcake") { price = 59; return price; }
        if (foodName == "brownie with ice cream") { price = 149; return price; }

        if (foodName == "cola combo pack") { price = 89; return price; }
        if (foodName == "family drinks combo") { price = 199; return price; }
        if (foodName == "mint lemonade") { price = 79; return price; }
        if (foodName == "cold coffee special") { price = 129; return price; }
        if (foodName == "fruit punch") { price = 99; return price; }

        else {
            System.out.println("food is not available in FoodPanda");
        }

        return price;
    }
}
