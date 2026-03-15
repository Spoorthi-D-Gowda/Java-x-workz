
class Garlic {

    int garlicId;
    String variety;
    String origin;
    double weight;
    double price;
    boolean isOrganic;
    int harvestYear;
    String flavor;
    int cloveCount;
    String size;
    String farmName;
    String country;
    String qualityGrade;
    int storageType;
    String shelfLife;
    String nutrients;
    String supplier;
    String packType;
    String color;
    String rating;

    public Garlic(int garlicId, String variety, String origin, double weight, double price, boolean isOrganic, int harvestYear, String flavor, int cloveCount, String size, String farmName, String country, String qualityGrade, int storageType, String shelfLife, String nutrients, String supplier, String packType, String color, String rating) {
        this.garlicId=garlicId;
        this.variety=variety;
        this.origin=origin;
        this.weight=weight;
        this.price=price;
        this.isOrganic=isOrganic;
        this.harvestYear=harvestYear;
        this.flavor=flavor;
        this.cloveCount=cloveCount;
        this.size=size;
        this.farmName=farmName;
        this.country=country;
        this.qualityGrade=qualityGrade;
        this.storageType=storageType;
        this.shelfLife=shelfLife;
        this.nutrients=nutrients;
        this.supplier=supplier;
        this.packType=packType;
        this.color=color;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("garlicId: "+this.garlicId);
        System.out.println("variety: "+this.variety);
        System.out.println("origin: "+this.origin);
        System.out.println("weight: "+this.weight);
        System.out.println("price: "+this.price);
        System.out.println("isOrganic: "+this.isOrganic);
        System.out.println("harvestYear: "+this.harvestYear);
        System.out.println("flavor: "+this.flavor);
        System.out.println("cloveCount: "+this.cloveCount);
        System.out.println("size: "+this.size);
        System.out.println("farmName: "+this.farmName);
        System.out.println("country: "+this.country);
        System.out.println("qualityGrade: "+this.qualityGrade);
        System.out.println("storageType: "+this.storageType);
        System.out.println("shelfLife: "+this.shelfLife);
        System.out.println("nutrients: "+this.nutrients);
        System.out.println("supplier: "+this.supplier);
        System.out.println("packType: "+this.packType);
        System.out.println("color: "+this.color);
        System.out.println("rating: "+this.rating);
    }
}
