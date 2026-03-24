class Television {

    private String channelNames[] = new String[17];
    int index;

    public boolean addChannel(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.channelNames.length) {
                this.channelNames[index] = value;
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

    public void getChannels() {
        for(String val : channelNames) {
            System.out.println(val);
        }
    }
}
