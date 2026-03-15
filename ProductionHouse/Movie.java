class Movie {

    int movieId;
    String name;
    String type;
    String origin;
    String brand;

    Movie(int movieId, String name, String type, String origin, String brand) {
        this.movieId = movieId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getMovieDetails() {
        System.out.println("movieId: " + movieId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
