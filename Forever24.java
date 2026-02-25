class Forever24 {

	static String brandName;
	static String clothType;
	static String size;
	static String color;
	static double price;
	static String material;
	static String genderType;
	static boolean isReturnable;
	static String patternType;
	static int stockQuantity;


	static boolean createCloth(String brandName, String clothType,
							   String size, String color,
							   double price, String material,
							   String genderType, boolean isReturnable,
							   String patternType, int stockQuantity) {

		boolean isClothCreated = false;

		boolean isBrandValid = false;
		boolean isClothTypeValid = false;
		boolean isSizeValid = false;
		boolean isColorValid = false;
		boolean isPriceValid = false;
		boolean isMaterialValid = false;
		boolean isGenderValid = false;
		boolean isReturnableValid = false;
		boolean isPatternValid = false;
		boolean isStockValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			Forever24.brandName = brandName;
			isBrandValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (clothType != null && !clothType.isEmpty()) {
			Forever24.clothType = clothType;
			isClothTypeValid = true;
		} else {
			System.out.println("Cloth type is not valid");
		}

		if (size != null && !size.isEmpty()) {
			Forever24.size = size;
			isSizeValid = true;
		} else {
			System.out.println("Size is not valid");
		}

		if (color != null && !color.isEmpty()) {
			Forever24.color = color;
			isColorValid = true;
		} else {
			System.out.println("Color is not valid");
		}

		if (price > 0) {
			Forever24.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (material != null && !material.isEmpty()) {
			Forever24.material = material;
			isMaterialValid = true;
		} else {
			System.out.println("Material is not valid");
		}

		if (genderType != null && !genderType.isEmpty()) {
			Forever24.genderType = genderType;
			isGenderValid = true;
		} else {
			System.out.println("Gender type is not valid");
		}

		Forever24.isReturnable = isReturnable;
		isReturnableValid = true;

		if (patternType != null && !patternType.isEmpty()) {
			Forever24.patternType = patternType;
			isPatternValid = true;
		} else {
			System.out.println("Pattern type is not valid");
		}

		if (stockQuantity >= 0) {
			Forever24.stockQuantity = stockQuantity;
			isStockValid = true;
		} else {
			System.out.println("Stock quantity is not valid");
		}


		if (isBrandValid && isClothTypeValid && isSizeValid &&
			isColorValid && isPriceValid && isMaterialValid &&
			isGenderValid && isReturnableValid &&
			isPatternValid && isStockValid) {

			isClothCreated = true;

		} else {
			System.out.println("Cloth is not created");
		}

		return isClothCreated;
	}


	public static void getCloth() {

		System.out.println("Cloth Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Cloth Type: " + clothType);
		System.out.println("Size: " + size);
		System.out.println("Color: " + color);
		System.out.println("Price: " + price);
		System.out.println("Material: " + material);
		System.out.println("Gender Type: " + genderType);
		System.out.println("Is Returnable: " + isReturnable);
		System.out.println("Pattern Type: " + patternType);
		System.out.println("Stock Quantity: " + stockQuantity);
	}
}