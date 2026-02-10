class MethodNetflix {

    public static void main(String[] args) {
        createAccount("net@gmail.com", "Premium", "net123");
    }

    static void createAccount(String email, String plan, String password) {

        System.out.println("Netflix Account Created");
        System.out.println(email);
        System.out.println(plan);
        System.out.println(password);
    }
}
