class Syntax {

    int syntaxId;
    String name;
    String type;
    String origin;
    String brand;

    Syntax(int syntaxId, String name, String type, String origin, String brand) {
        this.syntaxId = syntaxId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getSyntaxDetails() {
        System.out.println("syntaxId: " + syntaxId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
