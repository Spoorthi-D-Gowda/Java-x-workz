class Train {

    int trainNumber;
    String trainName;
    String source;
    String destination;
    Boggy boggy;

    Train(int trainNumber, String trainName, String source, String destination, Boggy boggy) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.boggy = boggy;
    }

    void getTrainDetails() {

        System.out.println("Train Number: " + trainNumber);
        System.out.println("Train Name: " + trainName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);

        System.out.println("---- Boggy Details ----");
        boggy.getBoggyDetails();

        System.out.println("-----------------------");
    }
}