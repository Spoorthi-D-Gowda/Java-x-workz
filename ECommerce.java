class ECommerce {

    private String productNames[] = new String[26];
    int index;

    public boolean addProduct(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.productNames.length) {
                this.productNames[index] = value;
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

    public void getProducts() {
        for(String val : productNames) {
            System.out.println(val);
        }
    }
}
