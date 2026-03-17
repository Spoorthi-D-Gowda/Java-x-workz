class Comb {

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

    Comb() {
        this(
            "1",
            "Hair Comb",
            "Vega",
            "80",
            "Personal Care",
            "Black",
            "50g",
            "India",
            "4.2",
            "100",
            "Hair styling",
            "Beauty",
            "Vega Store",
            "5%",
            "Plastic",
            "Simple",
            "Small",
            "Anti-static",
            "Good",
            "Light"
        );
    }

    Comb(String id, String name, String brand, String price, String type, String color, String weight, String country, String rating, String quantity, String usage, String category, String supplier, String discount, String material, String design, String size, String feature, String quality, String remark) {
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
