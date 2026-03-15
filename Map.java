
class Map {

    int mapId;
    String mapType;
    String region;
    String scale;
    boolean publisher;
    String year;
    int language;
    String format;
    String size;
    boolean isDigital;
    double price;
    String country;
    String theme;
    String edition;
    String projection;
    String material;
    String colorScheme;
    int coverage;
    String accuracy;
    String rating;

    public Map(int mapId, String mapType, String region, String scale, boolean publisher, String year, int language, String format, String size, boolean isDigital, double price, String country, String theme, String edition, String projection, String material, String colorScheme, int coverage, String accuracy, String rating) {
        this.mapId=mapId;
        this.mapType=mapType;
        this.region=region;
        this.scale=scale;
        this.publisher=publisher;
        this.year=year;
        this.language=language;
        this.format=format;
        this.size=size;
        this.isDigital=isDigital;
        this.price=price;
        this.country=country;
        this.theme=theme;
        this.edition=edition;
        this.projection=projection;
        this.material=material;
        this.colorScheme=colorScheme;
        this.coverage=coverage;
        this.accuracy=accuracy;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("mapId: "+this.mapId);
        System.out.println("mapType: "+this.mapType);
        System.out.println("region: "+this.region);
        System.out.println("scale: "+this.scale);
        System.out.println("publisher: "+this.publisher);
        System.out.println("year: "+this.year);
        System.out.println("language: "+this.language);
        System.out.println("format: "+this.format);
        System.out.println("size: "+this.size);
        System.out.println("isDigital: "+this.isDigital);
        System.out.println("price: "+this.price);
        System.out.println("country: "+this.country);
        System.out.println("theme: "+this.theme);
        System.out.println("edition: "+this.edition);
        System.out.println("projection: "+this.projection);
        System.out.println("material: "+this.material);
        System.out.println("colorScheme: "+this.colorScheme);
        System.out.println("coverage: "+this.coverage);
        System.out.println("accuracy: "+this.accuracy);
        System.out.println("rating: "+this.rating);
    }
}
