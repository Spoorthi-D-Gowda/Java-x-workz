class ComedyShow {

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

    ComedyShow() {
        this(
            "1",
            "Standup Night",
            "Zakir Khan",
            "499",
            "Event",
            "NA",
            "2hrs",
            "India",
            "4.8",
            "200",
            "Entertainment",
            "Event",
            "BookMyShow",
            "5%",
            "Live",
            "Comedy",
            "Hall",
            "Funny",
            "High",
            "Crowd"
        );
    }

    ComedyShow(String id, String name, String brand, String price, String type, String color, String weight, String country, String rating, String quantity, String usage, String category, String supplier, String discount, String material, String design, String size, String feature, String quality, String remark) {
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
