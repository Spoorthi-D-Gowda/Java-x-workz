class Printer {

    static boolean isPrinting;

    static boolean onOrOff() {
        if (isPrinting == false) {
            isPrinting = true;
            System.out.println("Printer is ON");
        } else {
            isPrinting = false;
            System.out.println("Printer is OFF");
        }
        return isPrinting;
    }
}