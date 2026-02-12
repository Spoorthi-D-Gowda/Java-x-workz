class Light {

    static boolean isGlow;

    static boolean onOrOff() {
        if (isGlow == false) {
            isGlow = true;
            System.out.println("Light is ON");
        } else {
            isGlow = false;
            System.out.println("Light is OFF");
        }
        return isGlow;
    }
}