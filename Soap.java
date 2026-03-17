class Soap {

    String id;
    String name;
    String brand;
    String price;
    String weight;
    String fragrance;
    String color;
    String manufactureDate;
    String expiryDate;
    String isHerbal;
    String skinType;
    String country;
    String rating;
    String quantity;
    String ingredients;
    String isMedicated;
    String category;
    String supplier;
    String discount;
    String shape;

    // Default Constructor → calling parameter constructor with REAL DATA
    Soap() {
        this(
            "1",
            "Lux Rose Soap",
            "Lux",
            "45",
            "100g",
            "Rose",
            "Pink",
            "01-01-2025",
            "01-01-2027",
            "true",
            "All Skin",
            "India",
            "4.5",
            "200",
            "Rose Extract, Glycerin",
            "false",
            "Bathing Soap",
            "Hindustan Unilever",
            "10%",
            "Oval"
        );
    }

    // Parameterized Constructor
    Soap(String id, String name, String brand, String price, String weight,
         String fragrance, String color, String manufactureDate, String expiryDate,
         String isHerbal, String skinType, String country, String rating,
         String quantity, String ingredients, String isMedicated,
         String category, String supplier, String discount, String shape) {

        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.weight = weight;
        this.fragrance = fragrance;
        this.color = color;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.isHerbal = isHerbal;
        this.skinType = skinType;
        this.country = country;
        this.rating = rating;
        this.quantity = quantity;
        this.ingredients = ingredients;
        this.isMedicated = isMedicated;
        this.category = category;
        this.supplier = supplier;
        this.discount = discount;
        this.shape = shape;
    }
}