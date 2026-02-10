class MethodAmazon {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "Bangalore");
    }

    static void createAccount(String name, long mobile, String address) {

        System.out.println("Amazon Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(address);
    }
}
