
class Paper {

    int paperId;
    String brand;
    String type;
    String color;
    String gsm;
    String length;
    String width;
    boolean isRecycled;
    String texture;
    int usage;
    double packSize;
    String manufacturer;
    String country;
    double price;
    String quality;
    String brightness;
    String opacity;
    boolean finish;
    String supplier;
    String rating;

    public Paper(int paperId, String brand, String type, String color, String gsm, String length, String width, boolean isRecycled, String texture, int usage, double packSize, String manufacturer, String country, double price, String quality, String brightness, String opacity, boolean finish, String supplier, String rating) {
        this.paperId=paperId;
        this.brand=brand;
        this.type=type;
        this.color=color;
        this.gsm=gsm;
        this.length=length;
        this.width=width;
        this.isRecycled=isRecycled;
        this.texture=texture;
        this.usage=usage;
        this.packSize=packSize;
        this.manufacturer=manufacturer;
        this.country=country;
        this.price=price;
        this.quality=quality;
        this.brightness=brightness;
        this.opacity=opacity;
        this.finish=finish;
        this.supplier=supplier;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("paperId: "+this.paperId);
        System.out.println("brand: "+this.brand);
        System.out.println("type: "+this.type);
        System.out.println("color: "+this.color);
        System.out.println("gsm: "+this.gsm);
        System.out.println("length: "+this.length);
        System.out.println("width: "+this.width);
        System.out.println("isRecycled: "+this.isRecycled);
        System.out.println("texture: "+this.texture);
        System.out.println("usage: "+this.usage);
        System.out.println("packSize: "+this.packSize);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("price: "+this.price);
        System.out.println("quality: "+this.quality);
        System.out.println("brightness: "+this.brightness);
        System.out.println("opacity: "+this.opacity);
        System.out.println("finish: "+this.finish);
        System.out.println("supplier: "+this.supplier);
        System.out.println("rating: "+this.rating);
    }
}
