class PhonePe {

    private String insuranceNames[] = new String[27];
    int index;

    public boolean addInsurance(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.insuranceNames.length) {
                this.insuranceNames[index] = value;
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

    public void getInsurance() {
        for(String val : insuranceNames) {
            System.out.println(val);
        }
    }
}
