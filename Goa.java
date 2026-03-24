class Goa {

    private String beachNames[] = new String[19];
    int index;

    public boolean addBeach(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.beachNames.length) {
                this.beachNames[index] = value;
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

    public void getBeaches() {
        for(String val : beachNames) {
            System.out.println(val);
        }
    }
}
