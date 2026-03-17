class Wire {

    String id;
    String type;
    String length;
    String thickness;
    String material;
    String color;
    String price;
    String brand;
    String isFlexible;
    String voltage;
    String current;
    String usage;
    String country;
    String rating;
    String quantity;
    String insulation;
    String supplier;
    String discount;
    String weight;
    String standard;

    Wire() {
        this("default_id","default_type","default_length","default_thickness","default_material","default_color","default_price","default_brand","default_isFlexible","default_voltage","default_current","default_usage","default_country","default_rating","default_quantity","default_insulation","default_supplier","default_discount","default_weight","default_standard");
    }

    Wire(String id,String type,String length,String thickness,String material,String color,String price,String brand,String isFlexible,String voltage,String current,String usage,String country,String rating,String quantity,String insulation,String supplier,String discount,String weight,String standard) {
        this.id = id;
        this.type = type;
        this.length = length;
        this.thickness = thickness;
        this.material = material;
        this.color = color;
        this.price = price;
        this.brand = brand;
        this.isFlexible = isFlexible;
        this.voltage = voltage;
        this.current = current;
        this.usage = usage;
        this.country = country;
        this.rating = rating;
        this.quantity = quantity;
        this.insulation = insulation;
        this.supplier = supplier;
        this.discount = discount;
        this.weight = weight;
        this.standard = standard;
    }
}
