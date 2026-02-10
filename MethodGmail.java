class MethodGmail {

    public static void main(String[] args) {
        createAccount("Spoorthi", "spoorthi@gmail.com", "rec@gmail.com");
    }

    static void createAccount(String name, String email, String recovery) {

        System.out.println("Gmail Account Created");
        System.out.println(name);
        System.out.println(email);
        System.out.println(recovery);
    }
}
