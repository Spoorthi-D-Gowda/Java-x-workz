class LabourExecutor {
    public static void main(String[] args) {

        Labour l1 = new Labour();
        l1.name = "Ravi";
        l1.salary = 15000;
        l1.idProof = "Aadhar";

        Labour l2 = new Labour();
        l2.name = "Suresh";
        l2.salary = 18000;
        l2.idProof = "PAN";

        Labour l3 = new Labour();
        l3.name = "Ramesh";
        l3.salary = 20000;
        l3.idProof = "VoterID";

        Labour l4 = new Labour();
        l4.name = "Mahesh";
        l4.salary = 17000;
        l4.idProof = "DrivingLicense";

        System.out.println(l1.name + " " + l1.salary + " " + l1.idProof);
        System.out.println(l2.name + " " + l2.salary + " " + l2.idProof);
        System.out.println(l3.name + " " + l3.salary + " " + l3.idProof);
        System.out.println(l4.name + " " + l4.salary + " " + l4.idProof);
    }
}