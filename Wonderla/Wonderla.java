class Wonderla {

    int wonderlaId;
    String name;
    String category;
    String location;
    LazyPool lazypool;

    Wonderla(int wonderlaId, String name, String category, String location, LazyPool lazypool) {
        this.wonderlaId = wonderlaId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.lazypool = lazypool;
    }

    void getWonderlaDetails() {
        System.out.println("wonderlaId: " + wonderlaId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- LazyPool Details ----");
        lazypool.getLazyPoolDetails();
    }
}
