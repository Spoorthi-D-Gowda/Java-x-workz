class Fan {

    Capacitor capacitor;

    public void setDetails(Capacitor capacitor) {
        this.capacitor = capacitor;
    }

    public void getDetails() {
        System.out.println("id: " + capacitor.id);
        System.out.println("type: " + capacitor.type);
        System.out.println("capacity: " + capacitor.capacity);
        System.out.println("material: " + capacitor.material);
        System.out.println("voltage: " + capacitor.voltage);
        System.out.println("----------------------");
    }

    Fan(Capacitor capacitor) { this.capacitor = capacitor; }

    Fan() {}
}
