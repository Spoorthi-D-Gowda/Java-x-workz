class Netflix {

    private String webSeries[] = new String[18];
    int index;

    public boolean addWebSeries(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.webSeries.length) {
                this.webSeries[index] = value;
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

    public void getWebSeries() {
        for(String val : webSeries) {
            System.out.println(val);
        }
    }
}
