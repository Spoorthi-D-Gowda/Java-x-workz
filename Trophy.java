
class Trophy {

    int trophyId;
    String name;
    String material;
    String height;
    double weight;
    String color;
    String event;
    String year;
    String winner;
    String category;
    String designer;
    String country;
    double price;
    String brand;
    String baseMaterial;
    String shape;
    boolean finish;
    String engraving;
    String edition;
    String rating;

    public Trophy(int trophyId, String name, String material, String height, double weight, String color, String event, String year, String winner, String category, String designer, String country, double price, String brand, String baseMaterial, String shape, boolean finish, String engraving, String edition, String rating) {
        this.trophyId=trophyId;
        this.name=name;
        this.material=material;
        this.height=height;
        this.weight=weight;
        this.color=color;
        this.event=event;
        this.year=year;
        this.winner=winner;
        this.category=category;
        this.designer=designer;
        this.country=country;
        this.price=price;
        this.brand=brand;
        this.baseMaterial=baseMaterial;
        this.shape=shape;
        this.finish=finish;
        this.engraving=engraving;
        this.edition=edition;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("trophyId: "+this.trophyId);
        System.out.println("name: "+this.name);
        System.out.println("material: "+this.material);
        System.out.println("height: "+this.height);
        System.out.println("weight: "+this.weight);
        System.out.println("color: "+this.color);
        System.out.println("event: "+this.event);
        System.out.println("year: "+this.year);
        System.out.println("winner: "+this.winner);
        System.out.println("category: "+this.category);
        System.out.println("designer: "+this.designer);
        System.out.println("country: "+this.country);
        System.out.println("price: "+this.price);
        System.out.println("brand: "+this.brand);
        System.out.println("baseMaterial: "+this.baseMaterial);
        System.out.println("shape: "+this.shape);
        System.out.println("finish: "+this.finish);
        System.out.println("engraving: "+this.engraving);
        System.out.println("edition: "+this.edition);
        System.out.println("rating: "+this.rating);
    }
}
