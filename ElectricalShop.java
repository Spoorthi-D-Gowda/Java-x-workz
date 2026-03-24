class ElectricalShop {

    private String appliances[] = new String[20];
    int index;

    public boolean addAppliance(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.appliances.length) {
                this.appliances[index] = value;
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

    public void getAppliances() {
        for(String val : appliances) {
            System.out.println(val);
        }
    }
}
