class Food {

	static String foodName;
	static String foodType;
	static double price;
	static int calories;
	static String cuisineType;
	static boolean isVegetarian;
	static String restaurantName;
	static String ingredients;
	static double weightInGrams;
	static String expiryDate;


	static boolean createFood(String foodName, String foodType,
							  double price, int calories,
							  String cuisineType, boolean isVegetarian,
							  String restaurantName, String ingredients,
							  double weightInGrams, String expiryDate) {

		boolean isFoodCreated = false;

		boolean isFoodNameValid = false;
		boolean isFoodTypeValid = false;
		boolean isPriceValid = false;
		boolean isCaloriesValid = false;
		boolean isCuisineValid = false;
		boolean isVegetarianValid = false;
		boolean isRestaurantValid = false;
		boolean isIngredientsValid = false;
		boolean isWeightValid = false;
		boolean isExpiryDateValid = false;


		if (foodName != null && !foodName.isEmpty()) {
			Food.foodName = foodName;
			isFoodNameValid = true;
		} else {
			System.out.println("Food name is not valid");
		}

		if (foodType != null && !foodType.isEmpty()) {
			Food.foodType = foodType;
			isFoodTypeValid = true;
		} else {
			System.out.println("Food type is not valid");
		}

		if (price > 0) {
			Food.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (calories > 0) {
			Food.calories = calories;
			isCaloriesValid = true;
		} else {
			System.out.println("Calories are not valid");
		}

		if (cuisineType != null && !cuisineType.isEmpty()) {
			Food.cuisineType = cuisineType;
			isCuisineValid = true;
		} else {
			System.out.println("Cuisine type is not valid");
		}

		Food.isVegetarian = isVegetarian;
		isVegetarianValid = true;

		if (restaurantName != null && !restaurantName.isEmpty()) {
			Food.restaurantName = restaurantName;
			isRestaurantValid = true;
		} else {
			System.out.println("Restaurant name is not valid");
		}

		if (ingredients != null && !ingredients.isEmpty()) {
			Food.ingredients = ingredients;
			isIngredientsValid = true;
		} else {
			System.out.println("Ingredients are not valid");
		}

		if (weightInGrams > 0) {
			Food.weightInGrams = weightInGrams;
			isWeightValid = true;
		} else {
			System.out.println("Weight is not valid");
		}

		if (expiryDate != null && !expiryDate.isEmpty()) {
			Food.expiryDate = expiryDate;
			isExpiryDateValid = true;
		} else {
			System.out.println("Expiry date is not valid");
		}


		if (isFoodNameValid && isFoodTypeValid && isPriceValid &&
			isCaloriesValid && isCuisineValid && isVegetarianValid &&
			isRestaurantValid && isIngredientsValid &&
			isWeightValid && isExpiryDateValid) {

			isFoodCreated = true;

		} else {
			System.out.println("Food is not created");
		}

		return isFoodCreated;
	}


	public static void getFoodDetails() {

		System.out.println("Food Details");
		System.out.println("Food Name: " + foodName);
		System.out.println("Food Type: " + foodType);
		System.out.println("Price: " + price);
		System.out.println("Calories: " + calories);
		System.out.println("Cuisine Type: " + cuisineType);
		System.out.println("Vegetarian: " + isVegetarian);
		System.out.println("Restaurant Name: " + restaurantName);
		System.out.println("Ingredients: " + ingredients);
		System.out.println("Weight: " + weightInGrams);
		System.out.println("Expiry Date: " + expiryDate);
	}
}