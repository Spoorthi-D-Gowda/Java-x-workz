
class Diabetes {

    int caseId;
    String patientName;
    int age;
    String gender;
    String type;
    int diagnosedYear;
    int bloodSugarLevel;
    int insulinLevel;
    String medication;
    String doctorName;
    String hospital;
    String city;
    String country;
    String dietPlan;
    boolean exercisePlan;
    int riskLevel;
    boolean familyHistory;
    String treatmentType;
    String status;
    String rating;

    public Diabetes(int caseId, String patientName, int age, String gender, String type, int diagnosedYear, int bloodSugarLevel, int insulinLevel, String medication, String doctorName, String hospital, String city, String country, String dietPlan, boolean exercisePlan, int riskLevel, boolean familyHistory, String treatmentType, String status, String rating) {
        this.caseId=caseId;
        this.patientName=patientName;
        this.age=age;
        this.gender=gender;
        this.type=type;
        this.diagnosedYear=diagnosedYear;
        this.bloodSugarLevel=bloodSugarLevel;
        this.insulinLevel=insulinLevel;
        this.medication=medication;
        this.doctorName=doctorName;
        this.hospital=hospital;
        this.city=city;
        this.country=country;
        this.dietPlan=dietPlan;
        this.exercisePlan=exercisePlan;
        this.riskLevel=riskLevel;
        this.familyHistory=familyHistory;
        this.treatmentType=treatmentType;
        this.status=status;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("caseId: "+this.caseId);
        System.out.println("patientName: "+this.patientName);
        System.out.println("age: "+this.age);
        System.out.println("gender: "+this.gender);
        System.out.println("type: "+this.type);
        System.out.println("diagnosedYear: "+this.diagnosedYear);
        System.out.println("bloodSugarLevel: "+this.bloodSugarLevel);
        System.out.println("insulinLevel: "+this.insulinLevel);
        System.out.println("medication: "+this.medication);
        System.out.println("doctorName: "+this.doctorName);
        System.out.println("hospital: "+this.hospital);
        System.out.println("city: "+this.city);
        System.out.println("country: "+this.country);
        System.out.println("dietPlan: "+this.dietPlan);
        System.out.println("exercisePlan: "+this.exercisePlan);
        System.out.println("riskLevel: "+this.riskLevel);
        System.out.println("familyHistory: "+this.familyHistory);
        System.out.println("treatmentType: "+this.treatmentType);
        System.out.println("status: "+this.status);
        System.out.println("rating: "+this.rating);
    }
}
