class Company {

    int companyId;
    String name;
    String category;
    String location;
    Project project;

    Company(int companyId, String name, String category, String location, Project project) {
        this.companyId = companyId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.project = project;
    }

    void getCompanyDetails() {
        System.out.println("companyId: " + companyId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Project Details ----");
        project.getProjectDetails();
    }
}
