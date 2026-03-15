class Formula1 {

    int formula1Id;
    String name;
    String category;
    String location;
    Franchise franchise;

    Formula1(int formula1Id, String name, String category, String location, Franchise franchise) {
        this.formula1Id = formula1Id;
        this.name = name;
        this.category = category;
        this.location = location;
        this.franchise = franchise;
    }

    void getFormula1Details() {
        System.out.println("formula1Id: " + formula1Id);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Franchise Details ----");
        franchise.getFranchiseDetails();
    }
}
