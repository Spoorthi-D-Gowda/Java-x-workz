class ElevatorExecutor {

	public static void main(String[] args) {

		Elevator.createElevator(
				"Otis",
				"Gen2",
				10,
				15,
				2.5,
				"Passenger",
				true,
				5,
				"01-01-2023",
				"Commercial Building"
		);

		Elevator.getElevatorDetails();
	}
}