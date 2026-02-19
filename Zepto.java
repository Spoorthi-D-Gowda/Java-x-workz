class Zepto {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "milk packet") { price = 29; return price; }
        if (foodName == "curd packet") { price = 35; return price; }
        if (foodName == "bread loaf") { price = 40; return price; }
        if (foodName == "brown bread") { price = 45; return price; }
        if (foodName == "butter 100g") { price = 55; return price; }

        if (foodName == "cheese slices") { price = 95; return price; }
        if (foodName == "paneer 200g") { price = 110; return price; }
        if (foodName == "tofu block") { price = 120; return price; }
        if (foodName == "fresh cream") { price = 60; return price; }
        if (foodName == "mayonnaise bottle") { price = 85; return price; }

        if (foodName == "basmati rice 1kg") { price = 95; return price; }
        if (foodName == "sona masoori rice") { price = 75; return price; }
        if (foodName == "wheat flour 1kg") { price = 50; return price; }
        if (foodName == "ragi flour") { price = 65; return price; }
        if (foodName == "maida 1kg") { price = 45; return price; }

        if (foodName == "tur dal 1kg") { price = 120; return price; }
        if (foodName == "moong dal") { price = 110; return price; }
        if (foodName == "chana dal") { price = 100; return price; }
        if (foodName == "rajma 1kg") { price = 130; return price; }
        if (foodName == "black chana") { price = 115; return price; }

        if (foodName == "sunflower oil 1L") { price = 145; return price; }
        if (foodName == "mustard oil") { price = 160; return price; }
        if (foodName == "olive oil small") { price = 220; return price; }
        if (foodName == "ghee 200g") { price = 180; return price; }
        if (foodName == "salt 1kg") { price = 20; return price; }

        if (foodName == "sugar 1kg") { price = 45; return price; }
        if (foodName == "jaggery") { price = 55; return price; }
        if (foodName == "tea powder") { price = 90; return price; }
        if (foodName == "coffee powder") { price = 110; return price; }
        if (foodName == "boost jar") { price = 190; return price; }

        if (foodName == "corn flakes") { price = 160; return price; }
        if (foodName == "oats pack") { price = 140; return price; }
        if (foodName == "muesli") { price = 180; return price; }
        if (foodName == "peanut butter") { price = 170; return price; }
        if (foodName == "jam bottle") { price = 95; return price; }

        if (foodName == "maggi pack") { price = 14; return price; }
        if (foodName == "cup noodles") { price = 35; return price; }
        if (foodName == "pasta packet") { price = 60; return price; }
        if (foodName == "vermicelli") { price = 45; return price; }
        if (foodName == "poha pack") { price = 50; return price; }

        if (foodName == "banana dozen") { price = 60; return price; }
        if (foodName == "apple 1kg") { price = 120; return price; }
        if (foodName == "orange 1kg") { price = 90; return price; }
        if (foodName == "pomegranate 1kg") { price = 140; return price; }
        if (foodName == "watermelon") { price = 80; return price; }

        if (foodName == "tomato 1kg") { price = 30; return price; }
        if (foodName == "onion 1kg") { price = 35; return price; }
        if (foodName == "potato 1kg") { price = 25; return price; }
        if (foodName == "carrot 1kg") { price = 40; return price; }
        if (foodName == "beans 500g") { price = 45; return price; }

        if (foodName == "frozen peas") { price = 85; return price; }
        if (foodName == "frozen corn") { price = 95; return price; }
        if (foodName == "ice cubes pack") { price = 30; return price; }
        if (foodName == "chocolate bar") { price = 40; return price; }
        if (foodName == "biscuit pack") { price = 25; return price; }

        else {
            System.out.println("food is not available in Zepto");
        }

        return price;
    }
}
