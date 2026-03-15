
class Office {

    int officeId;
    String officeName;
    String location;
    String city;
    String country;
    int employeeCount;
    int floorCount;
    String meetingRooms;
    String departments;
    int openedYear;
    String owner;
    double rentCost;
    int securityLevel;
    int parkingSlots;
    String internetSpeed;
    String powerBackup;
    String buildingType;
    int manager;
    String company;
    String rating;

    public Office(int officeId, String officeName, String location, String city, String country, int employeeCount, int floorCount, String meetingRooms, String departments, int openedYear, String owner, double rentCost, int securityLevel, int parkingSlots, String internetSpeed, String powerBackup, String buildingType, int manager, String company, String rating) {
        this.officeId=officeId;
        this.officeName=officeName;
        this.location=location;
        this.city=city;
        this.country=country;
        this.employeeCount=employeeCount;
        this.floorCount=floorCount;
        this.meetingRooms=meetingRooms;
        this.departments=departments;
        this.openedYear=openedYear;
        this.owner=owner;
        this.rentCost=rentCost;
        this.securityLevel=securityLevel;
        this.parkingSlots=parkingSlots;
        this.internetSpeed=internetSpeed;
        this.powerBackup=powerBackup;
        this.buildingType=buildingType;
        this.manager=manager;
        this.company=company;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("officeId: "+this.officeId);
        System.out.println("officeName: "+this.officeName);
        System.out.println("location: "+this.location);
        System.out.println("city: "+this.city);
        System.out.println("country: "+this.country);
        System.out.println("employeeCount: "+this.employeeCount);
        System.out.println("floorCount: "+this.floorCount);
        System.out.println("meetingRooms: "+this.meetingRooms);
        System.out.println("departments: "+this.departments);
        System.out.println("openedYear: "+this.openedYear);
        System.out.println("owner: "+this.owner);
        System.out.println("rentCost: "+this.rentCost);
        System.out.println("securityLevel: "+this.securityLevel);
        System.out.println("parkingSlots: "+this.parkingSlots);
        System.out.println("internetSpeed: "+this.internetSpeed);
        System.out.println("powerBackup: "+this.powerBackup);
        System.out.println("buildingType: "+this.buildingType);
        System.out.println("manager: "+this.manager);
        System.out.println("company: "+this.company);
        System.out.println("rating: "+this.rating);
    }
}
