class PharmaceuticalCompany {

	static String companyName;
	static String medicineName;
	static String medicineType;
	static double price;
	static String manufactureDate;
	static String expiryDate;
	static String batchNumber;
	static int quantity;
	static boolean requiresPrescription;
	static String manufacturerLocation;


	static boolean createMedicine(String companyName, String medicineName,
								  String medicineType, double price,
								  String manufactureDate, String expiryDate,
								  String batchNumber, int quantity,
								  boolean requiresPrescription,
								  String manufacturerLocation) {

		boolean isMedicineCreated = false;

		boolean isCompanyNameValid = false;
		boolean isMedicineNameValid = false;
		boolean isMedicineTypeValid = false;
		boolean isPriceValid = false;
		boolean isManufactureDateValid = false;
		boolean isExpiryDateValid = false;
		boolean isBatchNumberValid = false;
		boolean isQuantityValid = false;
		boolean isPrescriptionValid = false;
		boolean isLocationValid = false;


		if (companyName != null && !companyName.isEmpty()) {
			PharmaceuticalCompany.companyName = companyName;
			isCompanyNameValid = true;
		} else {
			System.out.println("Company name is not valid");
		}

		if (medicineName != null && !medicineName.isEmpty()) {
			PharmaceuticalCompany.medicineName = medicineName;
			isMedicineNameValid = true;
		} else {
			System.out.println("Medicine name is not valid");
		}

		if (medicineType != null && !medicineType.isEmpty()) {
			PharmaceuticalCompany.medicineType = medicineType;
			isMedicineTypeValid = true;
		} else {
			System.out.println("Medicine type is not valid");
		}

		if (price > 0) {
			PharmaceuticalCompany.price = price;
			isPriceValid = true;
		} else {
			System.out.println("Price is not valid");
		}

		if (manufactureDate != null && !manufactureDate.isEmpty()) {
			PharmaceuticalCompany.manufactureDate = manufactureDate;
			isManufactureDateValid = true;
		} else {
			System.out.println("Manufacture date is not valid");
		}

		if (expiryDate != null && !expiryDate.isEmpty()) {
			PharmaceuticalCompany.expiryDate = expiryDate;
			isExpiryDateValid = true;
		} else {
			System.out.println("Expiry date is not valid");
		}

		if (batchNumber != null && !batchNumber.isEmpty()) {
			PharmaceuticalCompany.batchNumber = batchNumber;
			isBatchNumberValid = true;
		} else {
			System.out.println("Batch number is not valid");
		}

		if (quantity > 0) {
			PharmaceuticalCompany.quantity = quantity;
			isQuantityValid = true;
		} else {
			System.out.println("Quantity is not valid");
		}

		PharmaceuticalCompany.requiresPrescription = requiresPrescription;
		isPrescriptionValid = true;

		if (manufacturerLocation != null && !manufacturerLocation.isEmpty()) {
			PharmaceuticalCompany.manufacturerLocation = manufacturerLocation;
			isLocationValid = true;
		} else {
			System.out.println("Manufacturer location is not valid");
		}


		if (isCompanyNameValid && isMedicineNameValid &&
			isMedicineTypeValid && isPriceValid &&
			isManufactureDateValid && isExpiryDateValid &&
			isBatchNumberValid && isQuantityValid &&
			isPrescriptionValid && isLocationValid) {

			isMedicineCreated = true;

		} else {
			System.out.println("Medicine is not created");
		}

		return isMedicineCreated;
	}


	public static void getMedicine() {

		System.out.println("Medicine Details");
		System.out.println("Company Name: " + companyName);
		System.out.println("Medicine Name: " + medicineName);
		System.out.println("Medicine Type: " + medicineType);
		System.out.println("Price: " + price);
		System.out.println("Manufacture Date: " + manufactureDate);
		System.out.println("Expiry Date: " + expiryDate);
		System.out.println("Batch Number: " + batchNumber);
		System.out.println("Quantity: " + quantity);
		System.out.println("Requires Prescription: " + requiresPrescription);
		System.out.println("Manufacturer Location: " + manufacturerLocation);
	}
}