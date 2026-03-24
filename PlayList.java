class PlayList {

    private String songNames[] = new String[15];
    int index;

    public boolean addSong(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.songNames.length) {
                this.songNames[index] = value;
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

    public void getSongs() {
        for(String val : songNames) {
            System.out.println(val);
        }
    }
}
