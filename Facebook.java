class Facebook {

    static void createAccount(String name, long mobile, String password) {

        System.out.println("Facebook Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(password);
    }
}
class SpotifyExecuter{
	public static void main(String[] args) {
		Facebook.createAccount("Spoorthi", 9876543210L, "fb123");
    
	}
}
