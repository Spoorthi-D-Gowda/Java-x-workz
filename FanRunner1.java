class FanRunner1 {
    public static void main(String[] args) {

        Capacitor obj = new Capacitor();
        obj.id = 101;
        obj.type = "Electrolytic";
        obj.capacity = 5;
        obj.material = "Aluminum";
        obj.voltage = 220.0;

        Fan m = new Fan();
        m.capacitor = obj;

        m.getDetails();
    }
}
