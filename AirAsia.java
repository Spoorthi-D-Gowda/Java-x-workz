class AirAsia {

    private String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.passengers.length) {
                this.passengers[index] = value;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println(value + " is invalid");
        }
        return isAdded;
    }

    public void getPassengers() {
        for(String val : passengers) {
            System.out.println(val);
        }
    }
}
