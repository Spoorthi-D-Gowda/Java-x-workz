class Dominos {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "classic margherita pizza") { price = 199; return price; }
        if (foodName == "double cheese margherita") { price = 229; return price; }
        if (foodName == "paneer zingy pizza") { price = 249; return price; }
        if (foodName == "corn cheese pizza") { price = 239; return price; }
        if (foodName == "capsicum delight pizza") { price = 219; return price; }
        if (foodName == "onion tomato pizza") { price = 209; return price; }
        if (foodName == "mexican fiesta pizza") { price = 259; return price; }
        if (foodName == "cheese n corn pizza") { price = 249; return price; }
        if (foodName == "veg supreme pizza") { price = 269; return price; }
        if (foodName == "deluxe cheese pizza") { price = 279; return price; }

        if (foodName == "chicken dominator pizza") { price = 309; return price; }
        if (foodName == "pepper barbecue chicken pizza") { price = 299; return price; }
        if (foodName == "chicken golden delight pizza") { price = 289; return price; }
        if (foodName == "non veg supreme pizza") { price = 319; return price; }
        if (foodName == "indian tandoori chicken pizza") { price = 329; return price; }

        if (foodName == "cheese burst pizza") { price = 349; return price; }
        if (foodName == "paneer cheese burst pizza") { price = 359; return price; }
        if (foodName == "chicken cheese burst pizza") { price = 379; return price; }

        if (foodName == "garlic breadsticks") { price = 129; return price; }
        if (foodName == "stuffed garlic bread") { price = 159; return price; }
        if (foodName == "cheesy dip") { price = 49; return price; }
        if (foodName == "jalapeno dip") { price = 59; return price; }
        if (foodName == "taco mexicana veg") { price = 149; return price; }
        if (foodName == "taco mexicana chicken") { price = 169; return price; }

        if (foodName == "veg parcel") { price = 139; return price; }
        if (foodName == "chicken parcel") { price = 159; return price; }
        if (foodName == "veg pasta italian") { price = 179; return price; }
        if (foodName == "chicken pasta italian") { price = 199; return price; }

        if (foodName == "choco lava cake") { price = 99; return price; }
        if (foodName == "butterscotch mousse cake") { price = 119; return price; }
        if (foodName == "red velvet lava cake") { price = 129; return price; }

        if (foodName == "pepsi can") { price = 49; return price; }
        if (foodName == "7up can") { price = 49; return price; }
        if (foodName == "mirinda can") { price = 49; return price; }
        if (foodName == "mountain dew can") { price = 49; return price; }

        if (foodName == "veg loaded pizza") { price = 289; return price; }
        if (foodName == "cheese overload pizza") { price = 299; return price; }
        if (foodName == "farm fresh veg pizza") { price = 269; return price; }
        if (foodName == "smoky barbeque veg pizza") { price = 279; return price; }
        if (foodName == "triple cheese pizza") { price = 309; return price; }

        if (foodName == "chicken sausage pizza") { price = 299; return price; }
        if (foodName == "spicy chicken pizza") { price = 289; return price; }
        if (foodName == "chicken tikka pizza") { price = 319; return price; }
        if (foodName == "meat mania pizza") { price = 339; return price; }
        if (foodName == "bbq meat feast pizza") { price = 349; return price; }

        if (foodName == "veg hot and spicy pizza") { price = 259; return price; }
        if (foodName == "paneer overload pizza") { price = 299; return price; }
        if (foodName == "four cheese pizza") { price = 319; return price; }
        if (foodName == "spinach delight pizza") { price = 249; return price; }
        if (foodName == "jalapeno cheese pizza") { price = 279; return price; }

        if (foodName == "garlic parmesan bread") { price = 139; return price; }
        if (foodName == "cheesy stuffed crust pizza") { price = 359; return price; }
        if (foodName == "classic veggie pizza") { price = 219; return price; }
        if (foodName == "herb crust pizza") { price = 269; return price; }
        if (foodName == "loaded cheese garlic bread") { price = 179; return price; }

        else {
            System.out.println("food is not available in Dominos");
        }

        return price;
    }
}
