class PetShop {

    private String petAccessories[] = new String[20];
    int index;

    public boolean addAccessory(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.petAccessories.length) {
                this.petAccessories[index] = value;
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

    public void getAccessories() {
        for(String val : petAccessories) {
            System.out.println(val);
        }
    }
}
