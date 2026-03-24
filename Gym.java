class Gym {

    private String equipments[] = new String[16];
    int index;

    public boolean addEquipment(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.equipments.length) {
                this.equipments[index] = value;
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

    public void getEquipments() {
        for(String val : equipments) {
            System.out.println(val);
        }
    }
}
