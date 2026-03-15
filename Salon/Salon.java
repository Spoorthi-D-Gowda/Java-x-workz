class Salon {

    int salonId;
    String name;
    String category;
    String location;
    Service service;

    Salon(int salonId, String name, String category, String location, Service service) {
        this.salonId = salonId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.service = service;
    }

    void getSalonDetails() {
        System.out.println("salonId: " + salonId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Service Details ----");
        service.getServiceDetails();
    }
}
