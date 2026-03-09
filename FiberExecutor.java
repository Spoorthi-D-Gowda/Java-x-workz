class FiberExecutor {
    public static void main(String[] args) {

        Fiber f1 = new Fiber();
        f1.name = "Optical Fiber";
        f1.length = 100;
        f1.vendor = "ABC";

        Fiber f2 = new Fiber();
        f2.name = "Plastic Fiber";
        f2.length = 200;
        f2.vendor = "XYZ";

        Fiber f3 = new Fiber();
        f3.name = "Glass Fiber";
        f3.length = 150;
        f3.vendor = "FiberTech";

        Fiber f4 = new Fiber();
        f4.name = "Hybrid Fiber";
        f4.length = 300;
        f4.vendor = "GlobalFiber";

        System.out.println(f1.name + " " + f1.length + " " + f1.vendor);
        System.out.println(f2.name + " " + f2.length + " " + f2.vendor);
        System.out.println(f3.name + " " + f3.length + " " + f3.vendor);
        System.out.println(f4.name + " " + f4.length + " " + f4.vendor);
    }
}