class TravelAgency {

    private String places[] = new String[17];
    int index;

    public boolean addPlace(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.places.length) {
                this.places[index] = value;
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

    public void getPlaces() {
        for(String val : places) {
            System.out.println(val);
        }
    }
}
