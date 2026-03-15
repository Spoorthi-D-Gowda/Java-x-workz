
class Pepper {

    int pepperId;
    String type;
    String color;
    String origin;
    int spiceLevel;
    double weight;
    double price;
    boolean isOrganic;
    int harvestYear;
    String brand;
    String flavor;
    double packSize;
    String farmName;
    String country;
    String qualityGrade;
    int storageType;
    String shelfLife;
    String nutrients;
    String supplier;
    String rating;

    public Pepper(int pepperId, String type, String color, String origin, int spiceLevel, double weight, double price, boolean isOrganic, int harvestYear, String brand, String flavor, double packSize, String farmName, String country, String qualityGrade, int storageType, String shelfLife, String nutrients, String supplier, String rating) {
        this.pepperId=pepperId;
        this.type=type;
        this.color=color;
        this.origin=origin;
        this.spiceLevel=spiceLevel;
        this.weight=weight;
        this.price=price;
        this.isOrganic=isOrganic;
        this.harvestYear=harvestYear;
        this.brand=brand;
        this.flavor=flavor;
        this.packSize=packSize;
        this.farmName=farmName;
        this.country=country;
        this.qualityGrade=qualityGrade;
        this.storageType=storageType;
        this.shelfLife=shelfLife;
        this.nutrients=nutrients;
        this.supplier=supplier;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("pepperId: "+this.pepperId);
        System.out.println("type: "+this.type);
        System.out.println("color: "+this.color);
        System.out.println("origin: "+this.origin);
        System.out.println("spiceLevel: "+this.spiceLevel);
        System.out.println("weight: "+this.weight);
        System.out.println("price: "+this.price);
        System.out.println("isOrganic: "+this.isOrganic);
        System.out.println("harvestYear: "+this.harvestYear);
        System.out.println("brand: "+this.brand);
        System.out.println("flavor: "+this.flavor);
        System.out.println("packSize: "+this.packSize);
        System.out.println("farmName: "+this.farmName);
        System.out.println("country: "+this.country);
        System.out.println("qualityGrade: "+this.qualityGrade);
        System.out.println("storageType: "+this.storageType);
        System.out.println("shelfLife: "+this.shelfLife);
        System.out.println("nutrients: "+this.nutrients);
        System.out.println("supplier: "+this.supplier);
        System.out.println("rating: "+this.rating);
    }
}
