class ProductionHouse {

    int productionhouseId;
    String name;
    String category;
    String location;
    Movie movie;

    ProductionHouse(int productionhouseId, String name, String category, String location, Movie movie) {
        this.productionhouseId = productionhouseId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.movie = movie;
    }

    void getProductionHouseDetails() {
        System.out.println("productionhouseId: " + productionhouseId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Movie Details ----");
        movie.getMovieDetails();
    }
}
