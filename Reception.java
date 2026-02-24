class Reception {

    static void book(String patientName, String symptom, String email, long mobile) {

        System.out.println("Reception received booking request");
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);

        Hospital.bookAppointment(patientName, symptom);
    }
}