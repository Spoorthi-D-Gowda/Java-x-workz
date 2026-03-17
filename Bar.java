class Bar {

    String id;
    String name;
    String price;
    String weight;
    String brand;
    String flavor;
    String manufactureDate;
    String expiryDate;
    String isAvailable;
    String quantity;
    String country;
    String type;
    String rating;
    String ingredients;
    String isOrganic;
    String category;
    String supplier;
    String discount;
    String color;
    String shape;

    Bar() {
        this("default_id","default_name","default_price","default_weight","default_brand","default_flavor","default_manufactureDate","default_expiryDate","default_isAvailable","default_quantity","default_country","default_type","default_rating","default_ingredients","default_isOrganic","default_category","default_supplier","default_discount","default_color","default_shape");
    }

    Bar(String id,String name,String price,String weight,String brand,String flavor,String manufactureDate,String expiryDate,String isAvailable,String quantity,String country,String type,String rating,String ingredients,String isOrganic,String category,String supplier,String discount,String color,String shape) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.brand = brand;
        this.flavor = flavor;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.isAvailable = isAvailable;
        this.quantity = quantity;
        this.country = country;
        this.type = type;
        this.rating = rating;
        this.ingredients = ingredients;
        this.isOrganic = isOrganic;
        this.category = category;
        this.supplier = supplier;
        this.discount = discount;
        this.color = color;
        this.shape = shape;
    }
}
