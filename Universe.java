class Universe {

    private String galaxies[] = new String[17];
    int index;

    public boolean addGalaxy(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.galaxies.length) {
                this.galaxies[index] = value;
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

    public void getGalaxies() {
        for(String val : galaxies) {
            System.out.println(val);
        }
    }
}
