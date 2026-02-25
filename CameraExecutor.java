class CameraExecutor {

	public static void main(String[] args) {

		Camera.createCamera("Canon", "EOS 1500D",
				45000, 24,
				"Black", 2,
				"Wide Angle", 475,
				true, true);

		Camera.getCameraDetails();
	}
}