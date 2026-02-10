class MethodFacebook {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "fb123");
    }

    static void createAccount(String name, long mobile, String password) {

        System.out.println("Facebook Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(password);
    }
}
