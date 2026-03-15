class PeriodicTable {

    int periodictableId;
    String name;
    String category;
    String location;
    Element element;

    PeriodicTable(int periodictableId, String name, String category, String location, Element element) {
        this.periodictableId = periodictableId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.element = element;
    }

    void getPeriodicTableDetails() {
        System.out.println("periodictableId: " + periodictableId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Element Details ----");
        element.getElementDetails();
    }
}
