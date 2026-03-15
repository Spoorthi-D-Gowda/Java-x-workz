class Pc {

    int pcId;
    String name;
    String category;
    String location;
    Hardware hardware;

    Pc(int pcId, String name, String category, String location, Hardware hardware) {
        this.pcId = pcId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.hardware = hardware;
    }

    void getPcDetails() {
        System.out.println("pcId: " + pcId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Hardware Details ----");
        hardware.getHardwareDetails();
    }
}
