class PenDriveExecutor {

    public static void main(String[] args) {

        // External Array Declaration
        String[] colors1 = {"Black", "Silver"};
        String[] devices1 = {"Laptop", "Desktop"};
        String[] features1 = {"USB3.0", "WaterResistant"};

        String[] colors2 = {"Red", "Black"};
        String[] devices2 = {"Laptop", "Tablet"};
        String[] features2 = {"USB2.0", "Compact"};

        String[] colors3 = {"Blue", "White"};
        String[] devices3 = {"Laptop", "SmartTV"};
        String[] features3 = {"FastTransfer", "Durable"};

        String[] colors4 = {"Grey", "Black"};
        String[] devices4 = {"Desktop", "Laptop"};
        String[] features4 = {"MetalBody", "USB3.1"};

        // Instance 1
        PenDrive p1 = new PenDrive();
        p1.brand = "SanDisk";
        p1.storage = 64;
        p1.price = 700;
        p1.type = "USB";
        p1.working = true;
        p1.colors = colors1;
        p1.devices = devices1;
        p1.features = features1;

        // Instance 2
        PenDrive p2 = new PenDrive();
        p2.brand = "HP";
        p2.storage = 32;
        p2.price = 500;
        p2.type = "USB";
        p2.working = true;
        p2.colors = colors2;
        p2.devices = devices2;
        p2.features = features2;

        // Instance 3
        PenDrive p3 = new PenDrive();
        p3.brand = "Sony";
        p3.storage = 128;
        p3.price = 1200;
        p3.type = "USB";
        p3.working = true;
        p3.colors = colors3;
        p3.devices = devices3;
        p3.features = features3;

        // Instance 4
        PenDrive p4 = new PenDrive();
        p4.brand = "Kingston";
        p4.storage = 256;
        p4.price = 2000;
        p4.type = "USB";
        p4.working = true;
        p4.colors = colors4;
        p4.devices = devices4;
        p4.features = features4;

        // Printing PenDrive 1
        System.out.println(p1.brand);
        System.out.println(p1.storage);
        System.out.println(p1.price);
        System.out.println(p1.type);
        System.out.println(p1.working);

        for(String color : p1.colors){
            System.out.println(color);
        }

        for(String device : p1.devices){
            System.out.println(device);
        }

        for(String feature : p1.features){
            System.out.println(feature);
        }

        System.out.println("-------------");

        // Printing PenDrive 2
        System.out.println(p2.brand);
        System.out.println(p2.storage);
        System.out.println(p2.price);
        System.out.println(p2.type);
        System.out.println(p2.working);

        for(String color : p2.colors){
            System.out.println(color);
        }

        for(String device : p2.devices){
            System.out.println(device);
        }

        for(String feature : p2.features){
            System.out.println(feature);
        }

        System.out.println("-------------");

        // Printing PenDrive 3
        System.out.println(p3.brand);
        System.out.println(p3.storage);
        System.out.println(p3.price);
        System.out.println(p3.type);
        System.out.println(p3.working);

        for(String color : p3.colors){
            System.out.println(color);
        }

        for(String device : p3.devices){
            System.out.println(device);
        }

        for(String feature : p3.features){
            System.out.println(feature);
        }

        System.out.println("-------------");

        // Printing PenDrive 4
        System.out.println(p4.brand);
        System.out.println(p4.storage);
        System.out.println(p4.price);
        System.out.println(p4.type);
        System.out.println(p4.working);

        for(String color : p4.colors){
            System.out.println(color);
        }

        for(String device : p4.devices){
            System.out.println(device);
        }

        for(String feature : p4.features){
            System.out.println(feature);
        }

    }
}