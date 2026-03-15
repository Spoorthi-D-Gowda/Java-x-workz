class Rythms {

    int rythmsId;
    String name;
    String category;
    String location;
    MusicInstrument musicinstrument;

    Rythms(int rythmsId, String name, String category, String location, MusicInstrument musicinstrument) {
        this.rythmsId = rythmsId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.musicinstrument = musicinstrument;
    }

    void getRythmsDetails() {
        System.out.println("rythmsId: " + rythmsId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- MusicInstrument Details ----");
        musicinstrument.getMusicInstrumentDetails();
    }
}
