
class Organ {

    int organId;
    String organName;
    String system;
    double weight;
    String function;
    String cellType;
    String bloodSupply;
    String nerveSupply;
    String location;
    String shape;
    String size;
    String healthStatus;
    String donorType;
    String transplantPossible;
    int age;
    boolean disease;
    String researchLab;
    String country;
    String species;
    String rating;

    public Organ(int organId, String organName, String system, double weight, String function, String cellType, String bloodSupply, String nerveSupply, String location, String shape, String size, String healthStatus, String donorType, String transplantPossible, int age, boolean disease, String researchLab, String country, String species, String rating) {
        this.organId=organId;
        this.organName=organName;
        this.system=system;
        this.weight=weight;
        this.function=function;
        this.cellType=cellType;
        this.bloodSupply=bloodSupply;
        this.nerveSupply=nerveSupply;
        this.location=location;
        this.shape=shape;
        this.size=size;
        this.healthStatus=healthStatus;
        this.donorType=donorType;
        this.transplantPossible=transplantPossible;
        this.age=age;
        this.disease=disease;
        this.researchLab=researchLab;
        this.country=country;
        this.species=species;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("organId: "+this.organId);
        System.out.println("organName: "+this.organName);
        System.out.println("system: "+this.system);
        System.out.println("weight: "+this.weight);
        System.out.println("function: "+this.function);
        System.out.println("cellType: "+this.cellType);
        System.out.println("bloodSupply: "+this.bloodSupply);
        System.out.println("nerveSupply: "+this.nerveSupply);
        System.out.println("location: "+this.location);
        System.out.println("shape: "+this.shape);
        System.out.println("size: "+this.size);
        System.out.println("healthStatus: "+this.healthStatus);
        System.out.println("donorType: "+this.donorType);
        System.out.println("transplantPossible: "+this.transplantPossible);
        System.out.println("age: "+this.age);
        System.out.println("disease: "+this.disease);
        System.out.println("researchLab: "+this.researchLab);
        System.out.println("country: "+this.country);
        System.out.println("species: "+this.species);
        System.out.println("rating: "+this.rating);
    }
}
