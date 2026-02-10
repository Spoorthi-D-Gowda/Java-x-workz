class MethodSpotify {

    public static void main(String[] args) {
        createAccount("abc@gmail.com", 1234567891L);
    }

    static void createAccount(String email, long mobile) {

        System.out.println("Spotify Account Created");
        System.out.println(email);
        System.out.println(mobile);
    }
}
