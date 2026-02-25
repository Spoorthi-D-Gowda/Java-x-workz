class Elevator {

	static String brandName;
	static String modelName;
	static int capacityInPersons;
	static int numberOfFloors;
	static double speedInMetersPerSecond;
	static String elevatorType;
	static boolean hasAutomaticDoor;
	static int warrantyInYears;
	static String installationDate;
	static String locationType;


	static boolean createElevator(String brandName, String modelName,
								  int capacityInPersons, int numberOfFloors,
								  double speedInMetersPerSecond,
								  String elevatorType,
								  boolean hasAutomaticDoor,
								  int warrantyInYears,
								  String installationDate,
								  String locationType) {

		boolean isElevatorCreated = false;

		boolean isBrandValid = false;
		boolean isModelValid = false;
		boolean isCapacityValid = false;
		boolean isFloorsValid = false;
		boolean isSpeedValid = false;
		boolean isTypeValid = false;
		boolean isDoorValid = false;
		boolean isWarrantyValid = false;
		boolean isInstallationDateValid = false;
		boolean isLocationValid = false;


		if (brandName != null && !brandName.isEmpty()) {
			Elevator.brandName = brandName;
			isBrandValid = true;
		} else {
			System.out.println("Brand name is not valid");
		}

		if (modelName != null && !modelName.isEmpty()) {
			Elevator.modelName = modelName;
			isModelValid = true;
		} else {
			System.out.println("Model name is not valid");
		}

		if (capacityInPersons > 0) {
			Elevator.capacityInPersons = capacityInPersons;
			isCapacityValid = true;
		} else {
			System.out.println("Capacity is not valid");
		}

		if (numberOfFloors > 0) {
			Elevator.numberOfFloors = numberOfFloors;
			isFloorsValid = true;
		} else {
			System.out.println("Number of floors is not valid");
		}

		if (speedInMetersPerSecond > 0) {
			Elevator.speedInMetersPerSecond = speedInMetersPerSecond;
			isSpeedValid = true;
		} else {
			System.out.println("Speed is not valid");
		}

		if (elevatorType != null && !elevatorType.isEmpty()) {
			Elevator.elevatorType = elevatorType;
			isTypeValid = true;
		} else {
			System.out.println("Elevator type is not valid");
		}

		Elevator.hasAutomaticDoor = hasAutomaticDoor;
		isDoorValid = true;

		if (warrantyInYears > 0) {
			Elevator.warrantyInYears = warrantyInYears;
			isWarrantyValid = true;
		} else {
			System.out.println("Warranty is not valid");
		}

		if (installationDate != null && !installationDate.isEmpty()) {
			Elevator.installationDate = installationDate;
			isInstallationDateValid = true;
		} else {
			System.out.println("Installation date is not valid");
		}

		if (locationType != null && !locationType.isEmpty()) {
			Elevator.locationType = locationType;
			isLocationValid = true;
		} else {
			System.out.println("Location type is not valid");
		}


		if (isBrandValid && isModelValid && isCapacityValid &&
			isFloorsValid && isSpeedValid && isTypeValid &&
			isDoorValid && isWarrantyValid &&
			isInstallationDateValid && isLocationValid) {

			isElevatorCreated = true;

		} else {
			System.out.println("Elevator is not created");
		}

		return isElevatorCreated;
	}


	public static void getElevatorDetails() {

		System.out.println("Elevator Details");
		System.out.println("Brand Name: " + brandName);
		System.out.println("Model Name: " + modelName);
		System.out.println("Capacity: " + capacityInPersons);
		System.out.println("Number Of Floors: " + numberOfFloors);
		System.out.println("Speed: " + speedInMetersPerSecond);
		System.out.println("Elevator Type: " + elevatorType);
		System.out.println("Automatic Door: " + hasAutomaticDoor);
		System.out.println("Warranty: " + warrantyInYears);
		System.out.println("Installation Date: " + installationDate);
		System.out.println("Location Type: " + locationType);
	}
}