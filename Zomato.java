class Zomato {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "margherita") { price = 199; return price; }
        else if (foodName == "farmhouse") { price = 249; return price; }
        else if (foodName == "peppy paneer") { price = 229; return price; }
        else if (foodName == "veg extravaganza") { price = 269; return price; }
        else if (foodName == "cheese burst") { price = 289; return price; }
        else if (foodName == "tandoori paneer") { price = 259; return price; }
        else if (foodName == "mexican green wave") { price = 239; return price; }
        else if (foodName == "deluxe veggie") { price = 219; return price; }
        else if (foodName == "paneer makhani") { price = 249; return price; }
        else if (foodName == "veg loaded") { price = 199; return price; }

        else if (foodName == "crispy corn") { price = 149; return price; }
        else if (foodName == "chilli mushroom") { price = 179; return price; }
        else if (foodName == "baby corn manchurian") { price = 169; return price; }
        else if (foodName == "gobi manchurian") { price = 159; return price; }
        else if (foodName == "paneer 65") { price = 189; return price; }
        else if (foodName == "veg manchow soup") { price = 129; return price; }
        else if (foodName == "tomato soup") { price = 109; return price; }
        else if (foodName == "sweet corn soup") { price = 119; return price; }
        else if (foodName == "hot and sour soup") { price = 139; return price; }
        else if (foodName == "veg clear soup") { price = 99; return price; }

        else if (foodName == "plain dosa") { price = 79; return price; }
        else if (foodName == "masala dosa") { price = 99; return price; }
        else if (foodName == "rava dosa") { price = 109; return price; }
        else if (foodName == "set dosa") { price = 89; return price; }
        else if (foodName == "onion dosa") { price = 119; return price; }
        else if (foodName == "ghee dosa") { price = 129; return price; }
        else if (foodName == "paper dosa") { price = 139; return price; }
        else if (foodName == "neer dosa") { price = 109; return price; }
        else if (foodName == "paneer dosa") { price = 149; return price; }
        else if (foodName == "cheese dosa") { price = 159; return price; }

        else if (foodName == "veg biryani") { price = 179; return price; }
        else if (foodName == "paneer biryani") { price = 209; return price; }
        else if (foodName == "mushroom biryani") { price = 199; return price; }
        else if (foodName == "kaju biryani") { price = 229; return price; }
        else if (foodName == "hyderabadi veg biryani") { price = 239; return price; }

        else if (foodName == "veg fried rice") { price = 149; return price; }
        else if (foodName == "paneer fried rice") { price = 169; return price; }
        else if (foodName == "schezwan rice") { price = 159; return price; }
        else if (foodName == "mushroom fried rice") { price = 179; return price; }
        else if (foodName == "jeera rice") { price = 129; return price; }

        else if (foodName == "plain naan") { price = 49; return price; }
        else if (foodName == "butter naan") { price = 59; return price; }
        else if (foodName == "garlic naan") { price = 69; return price; }
        else if (foodName == "kulcha") { price = 79; return price; }
        else if (foodName == "tandoori roti") { price = 39; return price; }

        else if (foodName == "gulab jamun") { price = 99; return price; }
        else if (foodName == "rasgulla") { price = 109; return price; }
        else if (foodName == "rasmalai") { price = 119; return price; }
        else if (foodName == "kaju katli") { price = 139; return price; }
        else if (foodName == "gajar halwa") { price = 129; return price; }
        else if (foodName == "jalebi") { price = 89; return price; }
        else if (foodName == "mysore pak") { price = 149; return price; }
        else if (foodName == "laddu") { price = 99; return price; }
        else if (foodName == "ice cream sundae") { price = 179; return price; }
        else if (foodName == "brownie") { price = 159; return price; }

        else {
            System.out.println("food is not available in Zomato");
        }

        return price;
    }
}
