class Project {

    int projectId;
    String name;
    String type;
    String origin;
    String brand;

    Project(int projectId, String name, String type, String origin, String brand) {
        this.projectId = projectId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getProjectDetails() {
        System.out.println("projectId: " + projectId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
