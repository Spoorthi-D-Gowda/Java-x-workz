class WashingMachine {

    static boolean isRunning;

    static boolean onOrOff() {
        if (isRunning == false) {
            isRunning = true;
            System.out.println("Washing Machine is ON");
        } else {
            isRunning = false;
            System.out.println("Washing Machine is OFF");
        }
        return isRunning;
    }
}