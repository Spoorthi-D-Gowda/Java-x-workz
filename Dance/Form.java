class Form {

    int formId;
    String name;
    String type;
    String origin;
    String brand;

    Form(int formId, String name, String type, String origin, String brand) {
        this.formId = formId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getFormDetails() {
        System.out.println("formId: " + formId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
