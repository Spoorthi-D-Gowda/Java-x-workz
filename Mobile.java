class Mobile {

    static boolean isActive;

    static boolean onOrOff() {
        if (isActive == false) {
            isActive = true;
            System.out.println("Mobile is ON");
        } else {
            isActive = false;
            System.out.println("Mobile is OFF");
        }
        return isActive;
    }
}