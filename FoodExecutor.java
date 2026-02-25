class FoodExecutor {

	public static void main(String[] args) {

		Food.createFood(
				"Paneer Butter Masala",
				"Main Course",
				250,
				450,
				"Indian",
				true,
				"Empire Restaurant",
				"Paneer, Butter, Tomato, Spices",
				350,
				"02-07-2026"
		);

		Food.getFoodDetails();
	}
}