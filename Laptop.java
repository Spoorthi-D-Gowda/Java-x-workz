class Laptop {

    static boolean isStarted;

    static boolean onOrOff() {
        if (isStarted == false) {
            isStarted = true;
            System.out.println("Laptop is ON");
        } else {
            isStarted = false;
            System.out.println("Laptop is OFF");
        }
        return isStarted;
    }
}