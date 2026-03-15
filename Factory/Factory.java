class Factory {

    int factoryId;
    String name;
    String category;
    String location;
    Machine machine;

    Factory(int factoryId, String name, String category, String location, Machine machine) {
        this.factoryId = factoryId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.machine = machine;
    }

    void getFactoryDetails() {
        System.out.println("factoryId: " + factoryId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Machine Details ----");
        machine.getMachineDetails();
    }
}
