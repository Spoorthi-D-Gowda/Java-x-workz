class Channel {

    int channelId;
    String name;
    String type;
    String origin;
    String brand;

    Channel(int channelId, String name, String type, String origin, String brand) {
        this.channelId = channelId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getChannelDetails() {
        System.out.println("channelId: " + channelId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
