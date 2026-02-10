class MethodYouTube {

    public static void main(String[] args) {
        createAccount("TechWorld", "yt@gmail.com", "Education");
    }

    static void createAccount(String channel, String email, String category) {

        System.out.println("YouTube Account Created");
        System.out.println(channel);
        System.out.println(email);
        System.out.println(category);
    }
}
