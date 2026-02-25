class Movie {

	static String movieName;
	static String directorName;
	static String producerName;
	static String heroName;
	static String heroineName;
	static double budget;
	static int durationInMinutes;
	static String language;
	static String releaseDate;
	static double rating;

	static boolean createMovie(String movieName, String directorName,
							   String producerName, String heroName,
							   String heroineName, double budget,
							   int durationInMinutes, String language,
							   String releaseDate, double rating) {

		boolean isMovieCreated = false;

		boolean isMovieNameValid = false;
		boolean isDirectorValid = false;
		boolean isProducerValid = false;
		boolean isHeroValid = false;
		boolean isHeroineValid = false;
		boolean isBudgetValid = false;
		boolean isDurationValid = false;
		boolean isLanguageValid = false;
		boolean isReleaseDateValid = false;
		boolean isRatingValid = false;

		if (movieName != null && !movieName.isEmpty()) {
			Movie.movieName = movieName;
			isMovieNameValid = true;
		} else System.out.println("Movie name is not valid");

		if (directorName != null && !directorName.isEmpty()) {
			Movie.directorName = directorName;
			isDirectorValid = true;
		} else System.out.println("Director name is not valid");

		if (producerName != null && !producerName.isEmpty()) {
			Movie.producerName = producerName;
			isProducerValid = true;
		} else System.out.println("Producer name is not valid");

		if (heroName != null && !heroName.isEmpty()) {
			Movie.heroName = heroName;
			isHeroValid = true;
		} else System.out.println("Hero name is not valid");

		if (heroineName != null && !heroineName.isEmpty()) {
			Movie.heroineName = heroineName;
			isHeroineValid = true;
		} else System.out.println("Heroine name is not valid");

		if (budget > 0) {
			Movie.budget = budget;
			isBudgetValid = true;
		} else System.out.println("Budget is not valid");

		if (durationInMinutes > 0) {
			Movie.durationInMinutes = durationInMinutes;
			isDurationValid = true;
		} else System.out.println("Duration is not valid");

		if (language != null && !language.isEmpty()) {
			Movie.language = language;
			isLanguageValid = true;
		} else System.out.println("Language is not valid");

		if (releaseDate != null && !releaseDate.isEmpty()) {
			Movie.releaseDate = releaseDate;
			isReleaseDateValid = true;
		} else System.out.println("Release date is not valid");

		if (rating >= 0 && rating <= 10) {
			Movie.rating = rating;
			isRatingValid = true;
		} else System.out.println("Rating is not valid");

		if (isMovieNameValid && isDirectorValid && isProducerValid &&
			isHeroValid && isHeroineValid && isBudgetValid &&
			isDurationValid && isLanguageValid &&
			isReleaseDateValid && isRatingValid) {

			isMovieCreated = true;
		} else {
			System.out.println("Movie is not created");
		}

		return isMovieCreated;
	}

	public static void getMovieDetails() {
		System.out.println("Movie Details");
		System.out.println("Movie Name: " + movieName);
		System.out.println("Director: " + directorName);
		System.out.println("Producer: " + producerName);
		System.out.println("Hero: " + heroName);
		System.out.println("Heroine: " + heroineName);
		System.out.println("Budget: " + budget);
		System.out.println("Duration: " + durationInMinutes);
		System.out.println("Language: " + language);
		System.out.println("Release Date: " + releaseDate);
		System.out.println("Rating: " + rating);
	}
}