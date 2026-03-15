class Frame {

    int frameId;
    String name;
    String type;
    String origin;
    String brand;

    Frame(int frameId, String name, String type, String origin, String brand) {
        this.frameId = frameId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getFrameDetails() {
        System.out.println("frameId: " + frameId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
