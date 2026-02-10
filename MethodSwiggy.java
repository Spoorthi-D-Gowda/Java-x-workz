class MethodSwiggy {

    public static void main(String[] args) {
        createAccount("Spoorthi", 9876543210L, "Rajajinagar");
    }

    static void createAccount(String name, long mobile, String location) {

        System.out.println("Swiggy Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(location);
    }
}
