class Tv {

    int tvId;
    String name;
    String category;
    String location;
    Channel channel;

    Tv(int tvId, String name, String category, String location, Channel channel) {
        this.tvId = tvId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.channel = channel;
    }

    void getTvDetails() {
        System.out.println("tvId: " + tvId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Channel Details ----");
        channel.getChannelDetails();
    }
}
