class TourismAngadi {

    int tourismangadiId;
    String name;
    String category;
    String location;
    Package package;

    TourismAngadi(int tourismangadiId, String name, String category, String location, Package package) {
        this.tourismangadiId = tourismangadiId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.package = package;
    }

    void getTourismAngadiDetails() {
        System.out.println("tourismangadiId: " + tourismangadiId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Package Details ----");
        package.getPackageDetails();
    }
}
