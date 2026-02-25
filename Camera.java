class Camera {

	static String brandName;
	static String modelName;
	static double price;
	static int megaPixel;
	static String color;
	static int warrantyInYears;
	static String lensType;
	static double weightInGrams;
	static boolean hasWifi;
	static boolean hasBluetooth;


	static boolean createCamera(String brandName, String modelName,
								double price, int megaPixel,
								String color, int warrantyInYears,
								String lensType, double weightInGrams,
								boolean hasWifi, boolean hasBluetooth) {

		boolean isCameraCreated = false;

		boolean isBrandNameValid = false;
		boolean isModelNameValid = false;
		boolean isPriceValid = false;
		boolean isMegaPixelValid = false;
		boolean isColorValid = false;
		boolean isWarrantyValid = false;
		boolean isLensTypeValid = false;
		boolean isWeightValid = false;
		boolean isWifiValid = false;
		boolean isBluetoothValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			Camera.brandName = brandName;
			isBrandNameValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (modelName != null && !modelName.isEmpty()) {
			Camera.modelName = modelName;
			isModelNameValid = true;
		} else {
			System.out.println("Model name is not valid");
		}

		if (price > 0) {
			Camera.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (megaPixel > 0) {
			Camera.megaPixel = megaPixel;
			isMegaPixelValid = true;
		} else {
			System.out.println("Megapixel is not valid");
		}

		if (color != null && !color.isEmpty()) {
			Camera.color = color;
			isColorValid = true;
		} else {
			System.out.println("Color is not valid");
		}

		if (warrantyInYears > 0) {
			Camera.warrantyInYears = warrantyInYears;
			isWarrantyValid = true;
		} else {
			System.out.println("Warranty is not valid");
		}

		if (lensType != null && !lensType.isEmpty()) {
			Camera.lensType = lensType;
			isLensTypeValid = true;
		} else {
			System.out.println("Lens type is not valid");
		}

		if (weightInGrams > 0) {
			Camera.weightInGrams = weightInGrams;
			isWeightValid = true;
		} else {
			System.out.println("Weight is not valid");
		}

		Camera.hasWifi = hasWifi;
		isWifiValid = true;

		Camera.hasBluetooth = hasBluetooth;
		isBluetoothValid = true;


		if (isBrandNameValid == true && isModelNameValid == true &&
			isPriceValid == true && isMegaPixelValid == true &&
			isColorValid == true && isWarrantyValid == true &&
			isLensTypeValid == true && isWeightValid == true &&
			isWifiValid == true && isBluetoothValid == true) {

			isCameraCreated = true;

		} else {
			System.out.println("Camera is not created");
		}

		return isCameraCreated;
	}


	public static void getCameraDetails() {

		System.out.println("Camera Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Model Name: " + modelName);
		System.out.println("Price: " + price);
		System.out.println("MegaPixel: " + megaPixel);
		System.out.println("Color: " + color);
		System.out.println("Warranty: " + warrantyInYears);
		System.out.println("Lens Type: " + lensType);
		System.out.println("Weight: " + weightInGrams);
		System.out.println("Has Wifi: " + hasWifi);
		System.out.println("Has Bluetooth: " + hasBluetooth);
	}
}