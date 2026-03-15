
class Brain {

    int brainId;
    String species;
    double weight;
    double volume;
    int neuronCount;
    String region;
    String function;
    boolean hemisphere;
    int age;
    String healthStatus;
    int oxygenLevel;
    String bloodFlow;
    String memoryIndex;
    int activityLevel;
    String signalSpeed;
    String chemicalBalance;
    boolean disease;
    String researchLab;
    String country;
    String rating;

    public Brain(int brainId, String species, double weight, double volume, int neuronCount, String region, String function, boolean hemisphere, int age, String healthStatus, int oxygenLevel, String bloodFlow, String memoryIndex, int activityLevel, String signalSpeed, String chemicalBalance, boolean disease, String researchLab, String country, String rating) {
        this.brainId=brainId;
        this.species=species;
        this.weight=weight;
        this.volume=volume;
        this.neuronCount=neuronCount;
        this.region=region;
        this.function=function;
        this.hemisphere=hemisphere;
        this.age=age;
        this.healthStatus=healthStatus;
        this.oxygenLevel=oxygenLevel;
        this.bloodFlow=bloodFlow;
        this.memoryIndex=memoryIndex;
        this.activityLevel=activityLevel;
        this.signalSpeed=signalSpeed;
        this.chemicalBalance=chemicalBalance;
        this.disease=disease;
        this.researchLab=researchLab;
        this.country=country;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("brainId: "+this.brainId);
        System.out.println("species: "+this.species);
        System.out.println("weight: "+this.weight);
        System.out.println("volume: "+this.volume);
        System.out.println("neuronCount: "+this.neuronCount);
        System.out.println("region: "+this.region);
        System.out.println("function: "+this.function);
        System.out.println("hemisphere: "+this.hemisphere);
        System.out.println("age: "+this.age);
        System.out.println("healthStatus: "+this.healthStatus);
        System.out.println("oxygenLevel: "+this.oxygenLevel);
        System.out.println("bloodFlow: "+this.bloodFlow);
        System.out.println("memoryIndex: "+this.memoryIndex);
        System.out.println("activityLevel: "+this.activityLevel);
        System.out.println("signalSpeed: "+this.signalSpeed);
        System.out.println("chemicalBalance: "+this.chemicalBalance);
        System.out.println("disease: "+this.disease);
        System.out.println("researchLab: "+this.researchLab);
        System.out.println("country: "+this.country);
        System.out.println("rating: "+this.rating);
    }
}
