
class PVR {

    int pvrId;
    String theatreName;
    String location;
    String city;
    int screenCount;
    String seatCapacity;
    String ticketPrice;
    String hasIMAX;
    String has3D;
    String foodCourt;
    int parkingSlots;
    int openedYear;
    String owner;
    String country;
    String soundSystem;
    String screenType;
    String bookingApp;
    String popcornPrice;
    String cleanliness;
    String rating;

    public PVR(int pvrId, String theatreName, String location, String city, int screenCount, String seatCapacity, String ticketPrice, String hasIMAX, String has3D, String foodCourt, int parkingSlots, int openedYear, String owner, String country, String soundSystem, String screenType, String bookingApp, String popcornPrice, String cleanliness, String rating) {
        this.pvrId=pvrId;
        this.theatreName=theatreName;
        this.location=location;
        this.city=city;
        this.screenCount=screenCount;
        this.seatCapacity=seatCapacity;
        this.ticketPrice=ticketPrice;
        this.hasIMAX=hasIMAX;
        this.has3D=has3D;
        this.foodCourt=foodCourt;
        this.parkingSlots=parkingSlots;
        this.openedYear=openedYear;
        this.owner=owner;
        this.country=country;
        this.soundSystem=soundSystem;
        this.screenType=screenType;
        this.bookingApp=bookingApp;
        this.popcornPrice=popcornPrice;
        this.cleanliness=cleanliness;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("pvrId: "+this.pvrId);
        System.out.println("theatreName: "+this.theatreName);
        System.out.println("location: "+this.location);
        System.out.println("city: "+this.city);
        System.out.println("screenCount: "+this.screenCount);
        System.out.println("seatCapacity: "+this.seatCapacity);
        System.out.println("ticketPrice: "+this.ticketPrice);
        System.out.println("hasIMAX: "+this.hasIMAX);
        System.out.println("has3D: "+this.has3D);
        System.out.println("foodCourt: "+this.foodCourt);
        System.out.println("parkingSlots: "+this.parkingSlots);
        System.out.println("openedYear: "+this.openedYear);
        System.out.println("owner: "+this.owner);
        System.out.println("country: "+this.country);
        System.out.println("soundSystem: "+this.soundSystem);
        System.out.println("screenType: "+this.screenType);
        System.out.println("bookingApp: "+this.bookingApp);
        System.out.println("popcornPrice: "+this.popcornPrice);
        System.out.println("cleanliness: "+this.cleanliness);
        System.out.println("rating: "+this.rating);
    }
}
