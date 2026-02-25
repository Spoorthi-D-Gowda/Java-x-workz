class Girias {

	static String brandName;
	static String modelName;
	static double price;
	static int capacityInKg;
	static String washingType;
	static String color;
	static int warrantyInYears;
	static int spinSpeedInRpm;
	static String energyRating;
	static boolean isInverterTechnology;


	static boolean createWashingMachine(String brandName, String modelName,
										double price, int capacityInKg,
										String washingType, String color,
										int warrantyInYears, int spinSpeedInRpm,
										String energyRating,
										boolean isInverterTechnology) {

		boolean isWashingMachineCreated = false;

		boolean isBrandValid = false;
		boolean isModelValid = false;
		boolean isPriceValid = false;
		boolean isCapacityValid = false;
		boolean isTypeValid = false;
		boolean isColorValid = false;
		boolean isWarrantyValid = false;
		boolean isSpinSpeedValid = false;
		boolean isEnergyRatingValid = false;
		boolean isInverterValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			Girias.brandName = brandName;
			isBrandValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (modelName != null && !modelName.isEmpty()) {
			Girias.modelName = modelName;
			isModelValid = true;
		} else {
			System.out.println("Model name is not valid");
		}

		if (price > 0) {
			Girias.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (capacityInKg > 0) {
			Girias.capacityInKg = capacityInKg;
			isCapacityValid = true;
		} else {
			System.out.println("Capacity is not valid");
		}

		if (washingType != null && !washingType.isEmpty()) {
			Girias.washingType = washingType;
			isTypeValid = true;
		} else {
			System.out.println("Washing type is not valid");
		}

		if (color != null && !color.isEmpty()) {
			Girias.color = color;
			isColorValid = true;
		} else {
			System.out.println("Color is not valid");
		}

		if (warrantyInYears > 0) {
			Girias.warrantyInYears = warrantyInYears;
			isWarrantyValid = true;
		} else {
			System.out.println("Warranty is not valid");
		}

		if (spinSpeedInRpm > 0) {
			Girias.spinSpeedInRpm = spinSpeedInRpm;
			isSpinSpeedValid = true;
		} else {
			System.out.println("Spin speed is not valid");
		}

		if (energyRating != null && !energyRating.isEmpty()) {
			Girias.energyRating = energyRating;
			isEnergyRatingValid = true;
		} else {
			System.out.println("Energy rating is not valid");
		}

		Girias.isInverterTechnology = isInverterTechnology;
		isInverterValid = true;


		if (isBrandValid && isModelValid && isPriceValid &&
			isCapacityValid && isTypeValid && isColorValid &&
			isWarrantyValid && isSpinSpeedValid &&
			isEnergyRatingValid && isInverterValid) {

			isWashingMachineCreated = true;

		} else {
			System.out.println("Washing Machine is not created");
		}

		return isWashingMachineCreated;
	}


	public static void getWashingMachineDetails() {

		System.out.println("Washing Machine Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Model Name: " + modelName);
		System.out.println("Price: " + price);
		System.out.println("Capacity: " + capacityInKg);
		System.out.println("Washing Type: " + washingType);
		System.out.println("Color: " + color);
		System.out.println("Warranty: " + warrantyInYears);
		System.out.println("Spin Speed: " + spinSpeedInRpm);
		System.out.println("Energy Rating: " + energyRating);
		System.out.println("Inverter Technology: " + isInverterTechnology);
	}
}