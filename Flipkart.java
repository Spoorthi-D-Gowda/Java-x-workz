class Flipkart {
	
    static void createAccount(String name, long mobile, String password) {

        System.out.println("Flipkart Account Created");
        System.out.println(name);
        System.out.println(mobile);
        System.out.println(password);
    }
}
class FlipkartExecuter{
	public static void main(String[] args) {
		Flipkart.createAccount("Spoorthi", 9876543210L, "fk123");
    
	}
}
