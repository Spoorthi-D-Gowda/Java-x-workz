class SwiggyExecutor {

    public static void main(String[] args) {

        String foodName = "oreo shake";

        System.out.println(foodName + " price is: " + Swiggy.search(foodName));

    }
}
