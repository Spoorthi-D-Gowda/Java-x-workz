class ZanduBalm {

    String id;
    String name;
    String price;
    String weight;
    String brand;
    String manufactureDate;
    String expiryDate;
    String isAvailable;
    String quantity;
    String country;
    String usage;
    String packaging;
    String rating;
    String fragrance;
    String isHerbal;
    String category;
    String supplier;
    String discount;
    String color;
    String form;

    ZanduBalm() {
        System.out.println("Default ZanduBalm created");
    }

    ZanduBalm(String id,String name,String price,String weight,String brand,String manufactureDate,String expiryDate,String isAvailable,String quantity,String country,String usage,String packaging,String rating,String fragrance,String isHerbal,String category,String supplier,String discount,String color,String form) {
        this();
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.brand = brand;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.isAvailable = isAvailable;
        this.quantity = quantity;
        this.country = country;
        this.usage = usage;
        this.packaging = packaging;
        this.rating = rating;
        this.fragrance = fragrance;
        this.isHerbal = isHerbal;
        this.category = category;
        this.supplier = supplier;
        this.discount = discount;
        this.color = color;
        this.form = form;
    }
}
