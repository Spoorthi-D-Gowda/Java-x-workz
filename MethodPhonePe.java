class MethodPhonePe {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "SBI");
    }

    static void createAccount(String name, long mobile, String bank) {

        System.out.println("PhonePe Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(bank);
    }
}
