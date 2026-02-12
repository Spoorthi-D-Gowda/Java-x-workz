class Fan {

    static boolean isRunning;

    static boolean onOrOff() {
        if (isRunning == false) {
            isRunning = true;
            System.out.println("Fan is ON");
        } else {
            isRunning = false;
            System.out.println("Fan is OFF");
        }
        return isRunning;
    }
}