class Architect {

    private String interiorDesignNames[] = new String[11];
    int index;

    public boolean addDesign(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.interiorDesignNames.length) {
                this.interiorDesignNames[index] = value;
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

    public void getDesigns() {
        for(String val : interiorDesignNames) {
            System.out.println(val);
        }
    }
}
