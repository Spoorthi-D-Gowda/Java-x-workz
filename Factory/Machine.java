class Machine {

    int machineId;
    String name;
    String type;
    String origin;
    String brand;

    Machine(int machineId, String name, String type, String origin, String brand) {
        this.machineId = machineId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getMachineDetails() {
        System.out.println("machineId: " + machineId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
