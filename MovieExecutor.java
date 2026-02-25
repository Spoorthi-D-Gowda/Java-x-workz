class MovieExecutor {
	public static void main(String[] args) {

		Movie.createMovie("KGF", "Prashanth Neel",
				"Vijay Kiragandur", "Yash",
				"Srinidhi Shetty", 80000000,
				150, "Kannada",
				"21-12-2018", 9.2);

		Movie.getMovieDetails();
	}
}