
class Cell {

    int cellId;
    String cellType;
    boolean organism;
    String size;
    String shape;
    String function;
    boolean nucleusPresent;
    int mitochondriaCount;
    String membraneType;
    String cytoplasmVolume;
    boolean divisionRate;
    int age;
    String healthStatus;
    int energyLevel;
    String dnaType;
    String labName;
    String country;
    String researchType;
    int sampleId;
    String rating;

    public Cell(int cellId, String cellType, boolean organism, String size, String shape, String function, boolean nucleusPresent, int mitochondriaCount, String membraneType, String cytoplasmVolume, boolean divisionRate, int age, String healthStatus, int energyLevel, String dnaType, String labName, String country, String researchType, int sampleId, String rating) {
        this.cellId=cellId;
        this.cellType=cellType;
        this.organism=organism;
        this.size=size;
        this.shape=shape;
        this.function=function;
        this.nucleusPresent=nucleusPresent;
        this.mitochondriaCount=mitochondriaCount;
        this.membraneType=membraneType;
        this.cytoplasmVolume=cytoplasmVolume;
        this.divisionRate=divisionRate;
        this.age=age;
        this.healthStatus=healthStatus;
        this.energyLevel=energyLevel;
        this.dnaType=dnaType;
        this.labName=labName;
        this.country=country;
        this.researchType=researchType;
        this.sampleId=sampleId;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("cellId: "+this.cellId);
        System.out.println("cellType: "+this.cellType);
        System.out.println("organism: "+this.organism);
        System.out.println("size: "+this.size);
        System.out.println("shape: "+this.shape);
        System.out.println("function: "+this.function);
        System.out.println("nucleusPresent: "+this.nucleusPresent);
        System.out.println("mitochondriaCount: "+this.mitochondriaCount);
        System.out.println("membraneType: "+this.membraneType);
        System.out.println("cytoplasmVolume: "+this.cytoplasmVolume);
        System.out.println("divisionRate: "+this.divisionRate);
        System.out.println("age: "+this.age);
        System.out.println("healthStatus: "+this.healthStatus);
        System.out.println("energyLevel: "+this.energyLevel);
        System.out.println("dnaType: "+this.dnaType);
        System.out.println("labName: "+this.labName);
        System.out.println("country: "+this.country);
        System.out.println("researchType: "+this.researchType);
        System.out.println("sampleId: "+this.sampleId);
        System.out.println("rating: "+this.rating);
    }
}
