class RCB {

    private String playerNames[] = new String[15];
    int index;

    public boolean addPlayer(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.playerNames.length) {
                this.playerNames[index] = value;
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

    public void getPlayers() {
        for(String val : playerNames) {
            System.out.println(val);
        }
    }
}
