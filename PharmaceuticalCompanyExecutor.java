class PharmaceuticalCompanyExecutor {

	public static void main(String[] args) {

		PharmaceuticalCompany.createMedicine(
				"Cipla",
				"Paracetamol",
				"Tablet",
				25,
				"01-01-2025",
				"01-01-2027",
				"BATCH123",
				100,
				false,
				"India"
		);

		PharmaceuticalCompany.getMedicine();
	}
}