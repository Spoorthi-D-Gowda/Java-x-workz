class DMartStore {
	public static void main(String[] args) {
    // 1. Fruits
    String[] fruits = {
        "Apple","Mango","Banana","Orange","Grapes","Pineapple","Papaya",
        "Watermelon","Guava","Pomegranate","Strawberry","Kiwi","Chikoo",
        "Pear","Peach","Plum","Litchi","Avocado","Fig","Apricot",
        "Blueberry","Jackfruit","Dragon Fruit","Raspberry","Custard Apple"
    };

    // 2. Vegetables
    String[] vegetables = {
        "Tomato","Potato","Onion","Carrot","Cabbage","Cauliflower","Brinjal",
        "Beans","Peas","Spinach","Radish","Beetroot","Pumpkin","Cucumber",
        "Bottle Gourd","Ridge Gourd","Bitter Gourd","Mushroom","Capsicum",
        "Broccoli","Garlic","Ginger","Chilli","Turnip","Sweet Corn"
    };

    // 3. Snacks
    String[] snacks = {
        "Chips","Nachos","Popcorn","KurKure","Mixture","Murukku","Chakli",
        "Bhujia","Sev","Peanuts","Samosa","Kachori","Khakhra","Papad",
        "Cheese Balls","French Fries","Veg Puff","Egg Puff","Sandwich",
        "Burger","Pizza Slice","Spring Roll","Cutlet","Bread Roll","Bhel"
    };

    // 4. Beverages
    String[] beverages = {
        "Tea","Coffee","Green Tea","Lemon Tea","Cold Coffee","Milk Shake",
        "Mango Juice","Orange Juice","Apple Juice","Pineapple Juice",
        "Grape Juice","Coconut Water","Buttermilk","Lassi","Soft Drink",
        "Energy Drink","Iced Tea","Hot Chocolate","Badam Milk","Rose Milk",
        "Mint Juice","Carrot Juice","Soda","Water Bottle","Tender Juice"
    };

    // 5. Dairy
    String[] dairy = {
        "Milk","Curd","Butter","Cheese","Paneer","Ghee","Cream","Lassi",
        "Buttermilk","Yogurt","Ice Cream","Milk Powder","Khoya","Shrikhand",
        "Custard","Condensed Milk","Whey","Greek Yogurt","Frozen Yogurt",
        "Cheese Spread","Sour Cream","Whipping Cream","Flavoured Milk",
        "Mishti Doi","Cottage Cheese"
    };

    // 6. Rice
    String[] rice = {
        "Basmati","Sona Masuri","Ponni","Idli Rice","Brown Rice","Jeera Rice",
        "Kolam","Matta","Sticky Rice","Red Rice","Black Rice","Jasmine",
        "Gobindobhog","HMT","Broken Rice","Wild Rice","Parboiled","Mini Rice",
        "Organic Rice","Steam Rice","Raw Rice","Long Grain","Short Grain",
        "Medium Grain","White Rice"
    };

    // 7. Pulses
    String[] pulses = {
        "Toor Dal","Moong Dal","Masoor Dal","Chana Dal","Urad Dal","Rajma",
        "Kabuli Chana","Green Gram","Black Gram","Horse Gram","Peas Dal",
        "Lobia","Soybean","Masoor Whole","Moong Whole","Chickpeas","White Peas",
        "Red Lentil","Yellow Lentil","Brown Lentil","Split Peas","Kidney Beans",
        "Black Beans","Pinto Beans","Navy Beans"
    };

    // 8. Cooking Oil
    String[] oils = {
        "Sunflower Oil","Groundnut Oil","Mustard Oil","Coconut Oil","Olive Oil",
        "Rice Bran Oil","Palm Oil","Soybean Oil","Corn Oil","Canola Oil",
        "Sesame Oil","Gingelly Oil","Almond Oil","Walnut Oil","Avocado Oil",
        "Flaxseed Oil","Cottonseed Oil","Safflower Oil","Grapeseed Oil",
        "Peanut Oil","Vegetable Oil","Refined Oil","Organic Oil","Pure Ghee Oil","Blended Oil"
    };

    // 9. Spices
    String[] spices = {
        "Salt","Pepper","Turmeric","Chilli Powder","Coriander","Cumin","Clove",
        "Cardamom","Cinnamon","Bay Leaf","Star Anise","Fennel","Fenugreek",
        "Mustard Seed","Asafoetida","Garam Masala","Chat Masala","Sambar Powder",
        "Rasam Powder","Curry Powder","Nutmeg","Mace","Dry Ginger","Tamarind","Anardana"
    };

    // 10. Biscuits
    String[] biscuits = {
        "Marie","Good Day","Bourbon","Hide & Seek","Oreo","Nice Time","50-50",
        "Little Hearts","Treat","Milk Bikis","Monaco","Tiger","Digestive",
        "Dark Fantasy","Jim Jam","Butter Cookies","Nice Cream","Nice Gold",
        "Milk Cream","Cashew Cookies","Choco Fills","Fruit Biscuit","Honey Oats",
        "Cream Cracker","Wheat Biscuit"
    };

    // 11. Chocolates
    String[] chocolates = {
        "Dairy Milk","KitKat","5 Star","Perk","Munch","Milky Bar","Snickers",
        "Mars","Bounty","Ferrero Rocher","Toblerone","Galaxy","Hershey",
        "Temptations","Silk","Crunch","Lindt","Amul Dark","Cadbury Fuse",
        "Choco Pie","Kinder Joy","Kinder Bueno","Nestle Bar","Choco Truffle","Alpenliebe"
    };

    // 12. Bread
    String[] bread = {
        "White Bread","Brown Bread","Whole Wheat","Multigrain","Milk Bread",
        "Garlic Bread","Burger Bun","Hot Dog Bun","Pav","Rusk","Toast Bread",
        "Fruit Bread","Sweet Bread","Sandwich Bread","Masala Bun","Pizza Base",
        "Baguette","Focaccia","Croissant","Bagel","Donut","Muffin","Cupcake",
        "Tea Cake","Plum Cake"
    };

    // 13. Frozen Foods
    String[] frozen = {
        "Frozen Peas","Frozen Corn","Frozen Paratha","Frozen Roti","Frozen Fries",
        "Frozen Nuggets","Frozen Momos","Frozen Pizza","Frozen Veggies",
        "Frozen Cutlet","Frozen Burger Patty","Frozen Idli","Frozen Dosa",
        "Frozen Samosa","Frozen Spring Roll","Frozen Paneer","Frozen Chicken",
        "Frozen Fish","Frozen Ice Cream","Frozen Dessert","Frozen Kulfi",
        "Frozen Berries","Frozen Waffles","Frozen Pancake","Frozen Garlic Bread"
    };

    // 14. Meat
    String[] meat = {
        "Chicken","Mutton","Fish","Prawns","Crab","Lobster","Turkey","Duck",
        "Beef","Pork","Salmon","Tuna","Rohu","Catla","Pomfret","Sardine",
        "Anchovy","Squid","Octopus","Clams","Mussels","Shrimp","Tilapia","Hilsa","Seer Fish"
    };

    // 15. Eggs
    String[] eggs = {
        "White Eggs","Brown Eggs","Country Eggs","Organic Eggs","Duck Eggs",
        "Quail Eggs","Boiled Eggs","Half Boiled","Egg Whites","Egg Yolks",
        "Omega Eggs","Free Range Eggs","Desi Eggs","Large Eggs","Medium Eggs",
        "Small Eggs","Pack of 6","Pack of 12","Pack of 24","Liquid Egg",
        "Egg Powder","Salted Egg","Pickled Egg","Egg Omelette Pack","Egg Roll Pack"
    };

    // 16. Soaps
    String[] soaps = {
        "Lux","Dove","Pears","Lifebuoy","Dettol","Cinthol","Fiama","Medimix",
        "Mysore Sandal","Vivel","Hamam","Patanjali","Chandrika","Nivea",
        "Palmolive","Yardley","Sebamed","Himalaya","Pears Pure","Savlon",
        "Khadi","Biotique","Soulflower","VLCC","Wow Soap"
    };

    // 17. Shampoo
    String[] shampoo = {
        "Clinic Plus","Head & Shoulders","Pantene","Sunsilk","Dove","Tresemme",
        "Loreal","Mamaearth","Wow","Biotique","Himalaya","Khadi","Matrix",
        "Schwarzkopf","Nivea","Garnier","Patanjali","Sebamed","Tresemme Keratin",
        "Tresemme Smooth","Pantene Pro","Dove Intense","Loreal Total Repair",
        "Mamaearth Onion","Wow Apple Cider"
    };

    // 18. Toothpaste
    String[] toothpaste = {
        "Colgate","Pepsodent","Closeup","Sensodyne","Oral-B","Dabur Red",
        "Patanjali Dant Kanti","Vicco","Meswak","Himalaya","Anchor","Promise",
        "Neem Paste","Babool","Herbal Paste","Salt Paste","Charcoal Paste",
        "Whitening Paste","Gel Paste","Kids Paste","Clove Paste","Mint Paste",
        "Ayurvedic Paste","Fresh Gel","Total Care"
    };

    // 19. Detergent
    String[] detergent = {
        "Surf Excel","Ariel","Tide","Rin","Wheel","Ghadi","Nirma","Henko",
        "Ujala","Easy Wash","Fena","Sasa","Vanish","Ezee","Ala","Power Wash",
        "Clean Mate","Washmate","Active White","Super Clean","Ultra Wash",
        "Bright Wash","Sparkle","Fresh Wash","Soft Wash"
    };

    // 20. Stationery
    String[] stationery = {
        "Notebook","Pen","Pencil","Eraser","Sharpener","Scale","Marker",
        "Highlighter","Glue","Stapler","Paper Clips","Sticky Notes","File",
        "Folder","Register","Sketch Pen","Color Pencil","Crayons","Chart Paper",
        "White Board","Board Marker","Calculator","Compass Box","Geometry Box","Diary"
    };
	for(String mart:shampoo){
          System.out.println(mart);
        }
	for(String mart:snacks){
          System.out.println(mart);
        }
	for(String mart:soaps){
          System.out.println(mart);
        }
	for(String mart:spices){
          System.out.println(mart);
        }
	for(String mart:stationery){
          System.out.println(mart);
        }
	for(String mart:toothpaste){
          System.out.println(mart);
        }
	for(String mart:vegetables){
          System.out.println(mart);
        }
	for(String mart:fruits){
          System.out.println(mart);
        }
	for(String mart:beverages){
          System.out.println(mart);
        }
	for(String mart:biscuits){
          System.out.println(mart);
        }
	for(String mart:bread){
          System.out.println(mart);
        }
	for(String mart:oils){
          System.out.println(mart);
        }
	for(String mart:chocolates){
          System.out.println(mart);
        }
	for(String mart:dairy){
          System.out.println(mart);
        }
	for(String mart:detergent){
          System.out.println(mart);
        }
	for(String mart:eggs){
          System.out.println(mart);
        }
	for(String mart:meat){
          System.out.println(mart);
        }
	for(String mart:rice){
          System.out.println(mart);
        }

    }
}
