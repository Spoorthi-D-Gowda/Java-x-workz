class Playstore {

	static String applicationName;
	static String categoryName;
	static double applicationSizeInMb;
	static double rating;
	static int totalDownloads;
	static String developerName;
	static String versionName;
	static String releaseDate;
	static boolean isFreeApplication;
	static double applicationPrice;


	static boolean createApp(String applicationName, String categoryName,
							 double applicationSizeInMb, double rating,
							 int totalDownloads, String developerName,
							 String versionName, String releaseDate,
							 boolean isFreeApplication, double applicationPrice) {

		boolean isAppCreated = false;

		boolean isApplicationNameValid = false;
		boolean isCategoryValid = false;
		boolean isSizeValid = false;
		boolean isRatingValid = false;
		boolean isDownloadsValid = false;
		boolean isDeveloperValid = false;
		boolean isVersionValid = false;
		boolean isReleaseDateValid = false;
		boolean isFreeValid = false;
		boolean isPriceValid = false;


		if (applicationName != null && !applicationName.isEmpty()) {
			Playstore.applicationName = applicationName;
			isApplicationNameValid = true;
		} else {
			System.out.println("Application name is not valid");
		}

		if (categoryName != null && !categoryName.isEmpty()) {
			Playstore.categoryName = categoryName;
			isCategoryValid = true;
		} else {
			System.out.println("Category name is not valid");
		}

		if (applicationSizeInMb > 0) {
			Playstore.applicationSizeInMb = applicationSizeInMb;
			isSizeValid = true;
		} else {
			System.out.println("Application size is not valid");
		}

		if (rating >= 0 && rating <= 5) {
			Playstore.rating = rating;
			isRatingValid = true;
		} else {
			System.out.println("Rating is not valid");
		}

		if (totalDownloads > 0) {
			Playstore.totalDownloads = totalDownloads;
			isDownloadsValid = true;
		} else {
			System.out.println("Downloads are not valid");
		}

		if (developerName != null && !developerName.isEmpty()) {
			Playstore.developerName = developerName;
			isDeveloperValid = true;
		} else {
			System.out.println("Developer name is not valid");
		}

		if (versionName != null && !versionName.isEmpty()) {
			Playstore.versionName = versionName;
			isVersionValid = true;
		} else {
			System.out.println("Version name is not valid");
		}

		if (releaseDate != null && !releaseDate.isEmpty()) {
			Playstore.releaseDate = releaseDate;
			isReleaseDateValid = true;
		} else {
			System.out.println("Release date is not valid");
		}

		Playstore.isFreeApplication = isFreeApplication;
		isFreeValid = true;

		if (applicationPrice >= 0) {
			Playstore.applicationPrice = applicationPrice;
			isPriceValid = true;
		} else {
			System.out.println("Application price is not valid");
		}


		if (isApplicationNameValid && isCategoryValid &&
			isSizeValid && isRatingValid &&
			isDownloadsValid && isDeveloperValid &&
			isVersionValid && isReleaseDateValid &&
			isFreeValid && isPriceValid) {

			isAppCreated = true;

		} else {
			System.out.println("Application is not created");
		}

		return isAppCreated;
	}


	public static void getAppDetails() {

		System.out.println("Application Details");
		System.out.println("Application Name: " + applicationName);
		System.out.println("Category: " + categoryName);
		System.out.println("Size (MB): " + applicationSizeInMb);
		System.out.println("Rating: " + rating);
		System.out.println("Downloads: " + totalDownloads);
		System.out.println("Developer: " + developerName);
		System.out.println("Version: " + versionName);
		System.out.println("Release Date: " + releaseDate);
		System.out.println("Is Free: " + isFreeApplication);
		System.out.println("Price: " + applicationPrice);
	}
}