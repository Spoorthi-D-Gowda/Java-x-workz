class Museum {

    private String historicalMonuments[] = new String[16];
    int index;

    public boolean addMonument(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.historicalMonuments.length) {
                this.historicalMonuments[index] = value;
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

    public void getMonuments() {
        for(String val : historicalMonuments) {
            System.out.println(val);
        }
    }
}
