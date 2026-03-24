class CricBuz {

    private String teamNames[] = new String[8];
    int index;

    public boolean addTeam(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.teamNames.length) {
                this.teamNames[index] = value;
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

    public void getTeams() {
        for(String val : teamNames) {
            System.out.println(val);
        }
    }
}
