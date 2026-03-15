class Ipl {

    int iplId;
    String name;
    String category;
    String location;
    Player player;

    Ipl(int iplId, String name, String category, String location, Player player) {
        this.iplId = iplId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.player = player;
    }

    void getIplDetails() {
        System.out.println("iplId: " + iplId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Player Details ----");
        player.getPlayerDetails();
    }
}
