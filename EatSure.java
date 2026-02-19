class EatSure {

    static int price = 0;

    static int search(String foodName) {

        if (foodName == "rajma chawal") { price = 149; return price; }
        if (foodName == "chole bhature") { price = 179; return price; }
        if (foodName == "dal makhani") { price = 189; return price; }
        if (foodName == "palak paneer") { price = 199; return price; }
        if (foodName == "kadai paneer") { price = 209; return price; }
        if (foodName == "malai kofta") { price = 219; return price; }
        if (foodName == "aloo gobi") { price = 159; return price; }
        if (foodName == "bhindi masala") { price = 169; return price; }
        if (foodName == "baingan bharta") { price = 179; return price; }
        if (foodName == "veg kofta curry") { price = 189; return price; }

        if (foodName == "jeera aloo") { price = 139; return price; }
        if (foodName == "matar paneer") { price = 199; return price; }
        if (foodName == "shahi paneer") { price = 229; return price; }
        if (foodName == "navratan korma") { price = 219; return price; }
        if (foodName == "veg handi") { price = 209; return price; }

        if (foodName == "dal tadka") { price = 159; return price; }
        if (foodName == "kadhi pakora") { price = 169; return price; }
        if (foodName == "veg pulao") { price = 179; return price; }
        if (foodName == "peas pulao") { price = 189; return price; }
        if (foodName == "veg khichdi") { price = 149; return price; }

        if (foodName == "curd rice special") { price = 129; return price; }
        if (foodName == "lemon rice special") { price = 139; return price; }
        if (foodName == "tamarind rice") { price = 149; return price; }
        if (foodName == "coconut rice") { price = 159; return price; }
        if (foodName == "bisibele bath") { price = 169; return price; }

        if (foodName == "pongal") { price = 129; return price; }
        if (foodName == "medu vada combo") { price = 119; return price; }
        if (foodName == "mini idli sambar") { price = 139; return price; }
        if (foodName == "ragi dosa") { price = 149; return price; }
        if (foodName == "uttapam special") { price = 159; return price; }

        if (foodName == "veg meal combo") { price = 199; return price; }
        if (foodName == "north indian thali") { price = 229; return price; }
        if (foodName == "south indian thali") { price = 219; return price; }
        if (foodName == "deluxe veg thali") { price = 249; return price; }
        if (foodName == "mini thali") { price = 179; return price; }

        if (foodName == "plain curd") { price = 49; return price; }
        if (foodName == "buttermilk") { price = 39; return price; }
        if (foodName == "sweet lassi") { price = 69; return price; }
        if (foodName == "salt lassi") { price = 59; return price; }
        if (foodName == "rose milk") { price = 79; return price; }

        if (foodName == "basundi") { price = 119; return price; }
        if (foodName == "kheer") { price = 99; return price; }
        if (foodName == "payasam") { price = 109; return price; }
        if (foodName == "badam halwa") { price = 139; return price; }
        if (foodName == "sweet pongal") { price = 129; return price; }

        if (foodName == "veg pakora") { price = 89; return price; }
        if (foodName == "mirchi bajji") { price = 79; return price; }
        if (foodName == "onion pakoda") { price = 69; return price; }
        if (foodName == "veg samosa plate") { price = 59; return price; }
        if (foodName == "khaman dhokla") { price = 99; return price; }

        if (foodName == "thepla") { price = 119; return price; }
        if (foodName == "handvo") { price = 129; return price; }
        if (foodName == "undhiyu") { price = 219; return price; }
        if (foodName == "veg dhokla special") { price = 109; return price; }
        if (foodName == "khichu") { price = 99; return price; }

        else {
            System.out.println("food is not available in EatSure");
        }

        return price;
    }
}
