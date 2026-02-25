class PsFive {

	static String brandName;
	static String modelName;
	static double price;
	static int storageInGb;
	static String color;
	static int numberOfControllers;
	static boolean isDigitalEdition;
	static String processorType;
	static String releaseDate;
	static int warrantyInYears;


	static boolean createPsFive(String brandName, String modelName,
								double price, int storageInGb,
								String color, int numberOfControllers,
								boolean isDigitalEdition, String processorType,
								String releaseDate, int warrantyInYears) {

		boolean isPsFiveCreated = false;

		boolean isBrandValid = false;
		boolean isModelValid = false;
		boolean isPriceValid = false;
		boolean isStorageValid = false;
		boolean isColorValid = false;
		boolean isControllersValid = false;
		boolean isDigitalValid = false;
		boolean isProcessorValid = false;
		boolean isReleaseDateValid = false;
		boolean isWarrantyValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			PsFive.brandName = brandName;
			isBrandValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (modelName != null && !modelName.isEmpty()) {
			PsFive.modelName = modelName;
			isModelValid = true;
		} else {
			System.out.println("Model name is not valid");
		}

		if (price > 0) {
			PsFive.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (storageInGb > 0) {
			PsFive.storageInGb = storageInGb;
			isStorageValid = true;
		} else {
			System.out.println("Storage is not valid");
		}

		if (color != null && !color.isEmpty()) {
			PsFive.color = color;
			isColorValid = true;
		} else {
			System.out.println("Color is not valid");
		}

		if (numberOfControllers > 0) {
			PsFive.numberOfControllers = numberOfControllers;
			isControllersValid = true;
		} else {
			System.out.println("Number of controllers is not valid");
		}

		PsFive.isDigitalEdition = isDigitalEdition;
		isDigitalValid = true;

		if (processorType != null && !processorType.isEmpty()) {
			PsFive.processorType = processorType;
			isProcessorValid = true;
		} else {
			System.out.println("Processor type is not valid");
		}

		if (releaseDate != null && !releaseDate.isEmpty()) {
			PsFive.releaseDate = releaseDate;
			isReleaseDateValid = true;
		} else {
			System.out.println("Release date is not valid");
		}

		if (warrantyInYears > 0) {
			PsFive.warrantyInYears = warrantyInYears;
			isWarrantyValid = true;
		} else {
			System.out.println("Warranty is not valid");
		}


		if (isBrandValid && isModelValid && isPriceValid &&
			isStorageValid && isColorValid && isControllersValid &&
			isDigitalValid && isProcessorValid &&
			isReleaseDateValid && isWarrantyValid) {

			isPsFiveCreated = true;

		} else {
			System.out.println("PsFive is not created");
		}

		return isPsFiveCreated;
	}


	public static void getPsFiveDetails() {

		System.out.println("PsFive Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Model Name: " + modelName);
		System.out.println("Price: " + price);
		System.out.println("Storage: " + storageInGb);
		System.out.println("Color: " + color);
		System.out.println("Controllers: " + numberOfControllers);
		System.out.println("Digital Edition: " + isDigitalEdition);
		System.out.println("Processor: " + processorType);
		System.out.println("Release Date: " + releaseDate);
		System.out.println("Warranty: " + warrantyInYears);
	}
}