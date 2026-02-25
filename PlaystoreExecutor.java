class PlaystoreExecutor {

	public static void main(String[] args) {

		Playstore.createApp(
				"Instagram",
				"Social Media",
				150.5,
				4.5,
				100000000,
				"Meta",
				"2.1.0",
				"01-01-2024",
				true,
				0.0
		);

		Playstore.getAppDetails();
	}
}