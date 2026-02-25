class Lg {

	static String brandName;
	static String modelName;
	static double price;
	static int capacityInLiters;
	static String refrigeratorType;
	static String color;
	static int warrantyInYears;
	static String energyRating;
	static boolean hasInverterCompressor;
	static String manufactureDate;


	static boolean createrefrigerator(String brandName, String modelName,
									   double price, int capacityInLiters,
									   String refrigeratorType, String color,
									   int warrantyInYears, String energyRating,
									   boolean hasInverterCompressor,
									   String manufactureDate) {

		boolean isRefrigeratorCreated = false;

		boolean isBrandValid = false;
		boolean isModelValid = false;
		boolean isPriceValid = false;
		boolean isCapacityValid = false;
		boolean isTypeValid = false;
		boolean isColorValid = false;
		boolean isWarrantyValid = false;
		boolean isEnergyValid = false;
		boolean isInverterValid = false;
		boolean isManufactureDateValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			Lg.brandName = brandName;
			isBrandValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (modelName != null && !modelName.isEmpty()) {
			Lg.modelName = modelName;
			isModelValid = true;
		} else {
			System.out.println("Model name is not valid");
		}

		if (price > 0) {
			Lg.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (capacityInLiters > 0) {
			Lg.capacityInLiters = capacityInLiters;
			isCapacityValid = true;
		} else {
			System.out.println("Capacity is not valid");
		}

		if (refrigeratorType != null && !refrigeratorType.isEmpty()) {
			Lg.refrigeratorType = refrigeratorType;
			isTypeValid = true;
		} else {
			System.out.println("Refrigerator type is not valid");
		}

		if (color != null && !color.isEmpty()) {
			Lg.color = color;
			isColorValid = true;
		} else {
			System.out.println("Color is not valid");
		}

		if (warrantyInYears > 0) {
			Lg.warrantyInYears = warrantyInYears;
			isWarrantyValid = true;
		} else {
			System.out.println("Warranty is not valid");
		}

		if (energyRating != null && !energyRating.isEmpty()) {
			Lg.energyRating = energyRating;
			isEnergyValid = true;
		} else {
			System.out.println("Energy rating is not valid");
		}

		Lg.hasInverterCompressor = hasInverterCompressor;
		isInverterValid = true;

		if (manufactureDate != null && !manufactureDate.isEmpty()) {
			Lg.manufactureDate = manufactureDate;
			isManufactureDateValid = true;
		} else {
			System.out.println("Manufacture date is not valid");
		}


		if (isBrandValid && isModelValid && isPriceValid &&
			isCapacityValid && isTypeValid && isColorValid &&
			isWarrantyValid && isEnergyValid &&
			isInverterValid && isManufactureDateValid) {

			isRefrigeratorCreated = true;

		} else {
			System.out.println("Refrigerator is not created");
		}

		return isRefrigeratorCreated;
	}


	public static void getRefrigeratorDetails() {

		System.out.println("Refrigerator Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Model Name: " + modelName);
		System.out.println("Price: " + price);
		System.out.println("Capacity: " + capacityInLiters);
		System.out.println("Refrigerator Type: " + refrigeratorType);
		System.out.println("Color: " + color);
		System.out.println("Warranty: " + warrantyInYears);
		System.out.println("Energy Rating: " + energyRating);
		System.out.println("Inverter Compressor: " + hasInverterCompressor);
		System.out.println("Manufacture Date: " + manufactureDate);
	}
}