class Sunscream {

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

    Sunscream() {
        this(
            "1",
            "Lakme Sunscreen",
            "Lakme",
            "299",
            "Skincare",
            "White",
            "100ml",
            "India",
            "4.5",
            "70",
            "Sun protection",
            "Cosmetics",
            "Lakme",
            "10%",
            "Cream",
            "Smooth",
            "Medium",
            "SPF 50",
            "High",
            "Daily"
        );
    }

    Sunscream(String id, String name, String brand, String price, String type, String color, String weight, String country, String rating, String quantity, String usage, String category, String supplier, String discount, String material, String design, String size, String feature, String quality, String remark) {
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
