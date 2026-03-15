class LensKart {

    int lenskartId;
    String name;
    String category;
    String location;
    Frame frame;

    LensKart(int lenskartId, String name, String category, String location, Frame frame) {
        this.lenskartId = lenskartId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.frame = frame;
    }

    void getLensKartDetails() {
        System.out.println("lenskartId: " + lenskartId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Frame Details ----");
        frame.getFrameDetails();
    }
}
