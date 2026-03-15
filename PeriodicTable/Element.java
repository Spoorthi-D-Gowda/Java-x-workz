class Element {

    int elementId;
    String name;
    String type;
    String origin;
    String brand;

    Element(int elementId, String name, String type, String origin, String brand) {
        this.elementId = elementId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getElementDetails() {
        System.out.println("elementId: " + elementId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
