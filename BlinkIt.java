class BlinkIt {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "amul milk 500ml") { price = 28; return price; }
        if (foodName == "heritage curd 500g") { price = 32; return price; }
        if (foodName == "britannia bread") { price = 38; return price; }
        if (foodName == "amul butter 100g") { price = 58; return price; }
        if (foodName == "amul cheese cube") { price = 115; return price; }

        if (foodName == "aashirvaad atta 1kg") { price = 52; return price; }
        if (foodName == "india gate rice") { price = 98; return price; }
        if (foodName == "fortune oil 1L") { price = 150; return price; }
        if (foodName == "tata salt") { price = 22; return price; }
        if (foodName == "madhur sugar") { price = 46; return price; }

        if (foodName == "tata tea gold") { price = 120; return price; }
        if (foodName == "bru coffee jar") { price = 135; return price; }
        if (foodName == "horlicks jar") { price = 210; return price; }
        if (foodName == "bournvita jar") { price = 225; return price; }
        if (foodName == "boost refill") { price = 195; return price; }

        if (foodName == "kelloggs cornflakes") { price = 165; return price; }
        if (foodName == "quaker oats") { price = 145; return price; }
        if (foodName == "top ramen") { price = 15; return price; }
        if (foodName == "yippee noodles") { price = 14; return price; }
        if (foodName == "sunfeast pasta") { price = 65; return price; }

        if (foodName == "good day biscuit") { price = 25; return price; }
        if (foodName == "oreo biscuit") { price = 30; return price; }
        if (foodName == "hide and seek") { price = 35; return price; }
        if (foodName == "perk chocolate") { price = 10; return price; }
        if (foodName == "dairy milk silk") { price = 160; return price; }

        if (foodName == "lays chips") { price = 20; return price; }
        if (foodName == "kurkure pack") { price = 20; return price; }
        if (foodName == "doritos pack") { price = 50; return price; }
        if (foodName == "pringles can") { price = 99; return price; }
        if (foodName == "popcorn ready to eat") { price = 45; return price; }

        if (foodName == "sprite 1L") { price = 65; return price; }
        if (foodName == "coca cola 1L") { price = 70; return price; }
        if (foodName == "thumbs up 1L") { price = 72; return price; }
        if (foodName == "maaza bottle") { price = 60; return price; }
        if (foodName == "frooti pack") { price = 25; return price; }

        if (foodName == "apple juice") { price = 85; return price; }
        if (foodName == "orange juice pack") { price = 75; return price; }
        if (foodName == "mixed fruit juice") { price = 80; return price; }
        if (foodName == "coconut water pack") { price = 45; return price; }
        if (foodName == "buttermilk tetra pack") { price = 30; return price; }

        if (foodName == "broccoli 250g") { price = 60; return price; }
        if (foodName == "capsicum 500g") { price = 55; return price; }
        if (foodName == "cucumber 1kg") { price = 35; return price; }
        if (foodName == "spinach bunch") { price = 20; return price; }
        if (foodName == "cauliflower") { price = 40; return price; }

        if (foodName == "paneer tikka ready mix") { price = 130; return price; }
        if (foodName == "idli batter") { price = 55; return price; }
        if (foodName == "dosa batter") { price = 60; return price; }
        if (foodName == "parotta pack") { price = 75; return price; }
        if (foodName == "ready to eat rajma") { price = 110; return price; }

        if (foodName == "frozen veg nuggets") { price = 150; return price; }
        if (foodName == "frozen french fries") { price = 120; return price; }
        if (foodName == "ice cream tub") { price = 180; return price; }
        if (foodName == "kulfi pack") { price = 90; return price; }
        if (foodName == "brown bread sandwich") { price = 45; return price; }

        else {
            System.out.println("food is not available in BlinkIt");
        }

        return price;
    }
}
