class MethodZomato {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "Bangalore");
    }

    static void createAccount(String name, long mobile, String city) {

        System.out.println("Zomato Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(city);
    }
}
