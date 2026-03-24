class Wonderla {

    private String waterGames[] = new String[20];
    int index;

    public boolean addWaterGame(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.waterGames.length) {
                this.waterGames[index] = value;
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

    public void getWaterGames() {
        for(String val : waterGames) {
            System.out.println(val);
        }
    }
}
