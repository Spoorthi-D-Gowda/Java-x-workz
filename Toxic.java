
class Toxic {

    int toxicId;
    String chemicalName;
    String category;
    int toxicityLevel;
    String state;
    String color;
    String odor;
    String molecularWeight;
    String origin;
    int usage;
    int dangerLevel;
    int storageTemp;
    int safetyLevel;
    String manufacturer;
    String country;
    String hazardCode;
    String boilingPoint;
    String meltingPoint;
    String reactivity;
    String rating;

    public Toxic(int toxicId, String chemicalName, String category, int toxicityLevel, String state, String color, String odor, String molecularWeight, String origin, int usage, int dangerLevel, int storageTemp, int safetyLevel, String manufacturer, String country, String hazardCode, String boilingPoint, String meltingPoint, String reactivity, String rating) {
        this.toxicId=toxicId;
        this.chemicalName=chemicalName;
        this.category=category;
        this.toxicityLevel=toxicityLevel;
        this.state=state;
        this.color=color;
        this.odor=odor;
        this.molecularWeight=molecularWeight;
        this.origin=origin;
        this.usage=usage;
        this.dangerLevel=dangerLevel;
        this.storageTemp=storageTemp;
        this.safetyLevel=safetyLevel;
        this.manufacturer=manufacturer;
        this.country=country;
        this.hazardCode=hazardCode;
        this.boilingPoint=boilingPoint;
        this.meltingPoint=meltingPoint;
        this.reactivity=reactivity;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("toxicId: "+this.toxicId);
        System.out.println("chemicalName: "+this.chemicalName);
        System.out.println("category: "+this.category);
        System.out.println("toxicityLevel: "+this.toxicityLevel);
        System.out.println("state: "+this.state);
        System.out.println("color: "+this.color);
        System.out.println("odor: "+this.odor);
        System.out.println("molecularWeight: "+this.molecularWeight);
        System.out.println("origin: "+this.origin);
        System.out.println("usage: "+this.usage);
        System.out.println("dangerLevel: "+this.dangerLevel);
        System.out.println("storageTemp: "+this.storageTemp);
        System.out.println("safetyLevel: "+this.safetyLevel);
        System.out.println("manufacturer: "+this.manufacturer);
        System.out.println("country: "+this.country);
        System.out.println("hazardCode: "+this.hazardCode);
        System.out.println("boilingPoint: "+this.boilingPoint);
        System.out.println("meltingPoint: "+this.meltingPoint);
        System.out.println("reactivity: "+this.reactivity);
        System.out.println("rating: "+this.rating);
    }
}
