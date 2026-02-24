class Nurse {

    static void basicCheck(String patientName, String symptom, int bp, boolean sugar) {

        System.out.println("Nurse is checking patient: " + patientName);
        System.out.println("Symptom: " + symptom);
        System.out.println("BP: " + bp);
        System.out.println("Sugar level issue: " + sugar);

        Doctor.treat(patientName, symptom);
    }
}