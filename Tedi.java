class Tedi {

    String id;
    String name;
    String color;
    String size;
    String price;
    String material;
    String brand;
    String isSoft;
    String weight;
    String height;
    String ageGroup;
    String country;
    String rating;
    String quantity;
    String isWashable;
    String pattern;
    String supplier;
    String discount;
    String theme;
    String gender;

    Tedi() {
        System.out.println("Default Tedi created");
    }

    Tedi(String id,String name,String color,String size,String price,String material,String brand,String isSoft,String weight,String height,String ageGroup,String country,String rating,String quantity,String isWashable,String pattern,String supplier,String discount,String theme,String gender) {
        this();
        this.id = id;
        this.name = name;
        this.color = color;
        this.size = size;
        this.price = price;
        this.material = material;
        this.brand = brand;
        this.isSoft = isSoft;
        this.weight = weight;
        this.height = height;
        this.ageGroup = ageGroup;
        this.country = country;
        this.rating = rating;
        this.quantity = quantity;
        this.isWashable = isWashable;
        this.pattern = pattern;
        this.supplier = supplier;
        this.discount = discount;
        this.theme = theme;
        this.gender = gender;
    }
}
