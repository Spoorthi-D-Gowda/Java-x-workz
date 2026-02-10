class MethodGoogle {

    public static void main(String[] args) {
        createAccount("Spoorthi", "spoorthi@gmail.com", "12345");
    }

    static void createAccount(String name, String email, String password) {

        System.out.println("Google Account Created");
        System.out.println(name);
        System.out.println(email);
        System.out.println(password);
    }
}
