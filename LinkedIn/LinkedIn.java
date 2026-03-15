class LinkedIn {

    int linkedinId;
    String name;
    String category;
    String location;
    Profile profile;

    LinkedIn(int linkedinId, String name, String category, String location, Profile profile) {
        this.linkedinId = linkedinId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.profile = profile;
    }

    void getLinkedInDetails() {
        System.out.println("linkedinId: " + linkedinId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Profile Details ----");
        profile.getProfileDetails();
    }
}
