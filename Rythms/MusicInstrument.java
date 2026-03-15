class MusicInstrument {

    int musicinstrumentId;
    String name;
    String type;
    String origin;
    String brand;

    MusicInstrument(int musicinstrumentId, String name, String type, String origin, String brand) {
        this.musicinstrumentId = musicinstrumentId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getMusicInstrumentDetails() {
        System.out.println("musicinstrumentId: " + musicinstrumentId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
