class MethodPaytm {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "Completed");
    }

    static void createAccount(String name, long mobile, String kyc) {

        System.out.println("Paytm Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(kyc);
    }
}
