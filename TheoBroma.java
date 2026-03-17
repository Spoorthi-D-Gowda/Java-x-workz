class TheoBroma {

    String id;
    String name;
    String brand;
    String price;
    String type;
    String color;
    String weight;
    String country;
    String rating;
    String quantity;
    String usage;
    String category;
    String supplier;
    String discount;
    String material;
    String design;
    String size;
    String feature;
    String quality;
    String remark;

    TheoBroma() {
        this(
            "1",
            "Chocolate Cake",
            "TheoBroma",
            "600",
            "Bakery",
            "Brown",
            "500g",
            "India",
            "4.8",
            "40",
            "Dessert",
            "Food",
            "TheoBroma",
            "10%",
            "Chocolate",
            "Round",
            "Medium",
            "Fresh",
            "Premium",
            "Birthday"
        );
    }

    TheoBroma(String id, String name, String brand, String price, String type, String color, String weight, String country, String rating, String quantity, String usage, String category, String supplier, String discount, String material, String design, String size, String feature, String quality, String remark) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.type = type;
        this.color = color;
        this.weight = weight;
        this.country = country;
        this.rating = rating;
        this.quantity = quantity;
        this.usage = usage;
        this.category = category;
        this.supplier = supplier;
        this.discount = discount;
        this.material = material;
        this.design = design;
        this.size = size;
        this.feature = feature;
        this.quality = quality;
        this.remark = remark;
    }
}
