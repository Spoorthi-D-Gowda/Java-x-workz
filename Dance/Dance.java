class Dance {

    int danceId;
    String name;
    String category;
    String location;
    Form form;

    Dance(int danceId, String name, String category, String location, Form form) {
        this.danceId = danceId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.form = form;
    }

    void getDanceDetails() {
        System.out.println("danceId: " + danceId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Form Details ----");
        form.getFormDetails();
    }
}
