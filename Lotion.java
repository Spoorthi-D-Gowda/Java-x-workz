class Lotion {

    String id;
    String name;
    String price;
    String volume;
    String brand;
    String skinType;
    String manufactureDate;
    String expiryDate;
    String isAvailable;
    String quantity;
    String country;
    String usage;
    String rating;
    String fragrance;
    String isHerbal;
    String category;
    String supplier;
    String discount;
    String texture;
    String spf;

    Lotion() {
        this("default_id","default_name","default_price","default_volume","default_brand","default_skinType","default_manufactureDate","default_expiryDate","default_isAvailable","default_quantity","default_country","default_usage","default_rating","default_fragrance","default_isHerbal","default_category","default_supplier","default_discount","default_texture","default_spf");
    }

    Lotion(String id,String name,String price,String volume,String brand,String skinType,String manufactureDate,String expiryDate,String isAvailable,String quantity,String country,String usage,String rating,String fragrance,String isHerbal,String category,String supplier,String discount,String texture,String spf) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.volume = volume;
        this.brand = brand;
        this.skinType = skinType;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.isAvailable = isAvailable;
        this.quantity = quantity;
        this.country = country;
        this.usage = usage;
        this.rating = rating;
        this.fragrance = fragrance;
        this.isHerbal = isHerbal;
        this.category = category;
        this.supplier = supplier;
        this.discount = discount;
        this.texture = texture;
        this.spf = spf;
    }
}
