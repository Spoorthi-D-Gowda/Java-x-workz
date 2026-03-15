class Player {

    int playerId;
    String name;
    String type;
    String origin;
    String brand;

    Player(int playerId, String name, String type, String origin, String brand) {
        this.playerId = playerId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getPlayerDetails() {
        System.out.println("playerId: " + playerId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
