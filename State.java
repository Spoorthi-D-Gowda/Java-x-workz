class State {

    private String highwayNames[] = new String[9];
    int index;

    public boolean addHighway(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.highwayNames.length) {
                this.highwayNames[index] = value;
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

    public void getHighways() {
        for(String val : highwayNames) {
            System.out.println(val);
        }
    }
}
