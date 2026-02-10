class Google {

    static void createAccount(String name, String email, String password) {

        System.out.println("Google Account Created");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }
}

class GoogleExecuter {

    public static void main(String[] args) {

       //invoke
        Google.createAccount("Spoorthi", "spoorthi@gmail.com", "12345");
    }
}
