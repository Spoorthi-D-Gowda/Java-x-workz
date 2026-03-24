class Government {

    private String competitiveExamNames[] = new String[9];
    int index;

    public boolean addExam(String value) {
        boolean isAdded = false;

        if (value != null && !value.isEmpty()) {
            if (index < this.competitiveExamNames.length) {
                this.competitiveExamNames[index] = value;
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

    public void getExams() {
        for(String val : competitiveExamNames) {
            System.out.println(val);
        }
    }
}
