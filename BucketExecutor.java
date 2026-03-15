class BucketExecutor {

    public static void main(String[] args) {

        // -------- Default Constructor (25 instances) --------

        Bucket bucket1 = new Bucket();
        bucket1.brand = "Cello";
        bucket1.color = "Blue";
        bucket1.price = 250;
        bucket1.capacity = 10;
        bucket1.material = "Plastic";

        Bucket bucket2 = new Bucket();
        bucket2.brand = "Milton";
        bucket2.color = "Red";
        bucket2.price = 300;
        bucket2.capacity = 12;
        bucket2.material = "Plastic";

        Bucket bucket3 = new Bucket();
        bucket3.brand = "Supreme";
        bucket3.color = "Green";
        bucket3.price = 280;
        bucket3.capacity = 11;
        bucket3.material = "Plastic";

        Bucket bucket4 = new Bucket();
        bucket4.brand = "Nilkamal";
        bucket4.color = "Yellow";
        bucket4.price = 320;
        bucket4.capacity = 15;
        bucket4.material = "Plastic";

        Bucket bucket5 = new Bucket();
        bucket5.brand = "Prince";
        bucket5.color = "Black";
        bucket5.price = 270;
        bucket5.capacity = 10;
        bucket5.material = "Plastic";

        Bucket bucket6 = new Bucket();
        bucket6.brand = "Cello";
        bucket6.color = "Pink";
        bucket6.price = 260;
        bucket6.capacity = 12;
        bucket6.material = "Plastic";

        Bucket bucket7 = new Bucket();
        bucket7.brand = "Milton";
        bucket7.color = "White";
        bucket7.price = 290;
        bucket7.capacity = 14;
        bucket7.material = "Plastic";

        Bucket bucket8 = new Bucket();
        bucket8.brand = "Supreme";
        bucket8.color = "Grey";
        bucket8.price = 310;
        bucket8.capacity = 16;
        bucket8.material = "Plastic";

        Bucket bucket9 = new Bucket();
        bucket9.brand = "Nilkamal";
        bucket9.color = "Purple";
        bucket9.price = 330;
        bucket9.capacity = 15;
        bucket9.material = "Plastic";

        Bucket bucket10 = new Bucket();
        bucket10.brand = "Prince";
        bucket10.color = "Orange";
        bucket10.price = 300;
        bucket10.capacity = 13;
        bucket10.material = "Plastic";

        Bucket bucket11 = new Bucket();
        bucket11.brand = "Cello";
        bucket11.color = "Blue";
        bucket11.price = 250;
        bucket11.capacity = 10;
        bucket11.material = "Steel";

        Bucket bucket12 = new Bucket();
        bucket12.brand = "Milton";
        bucket12.color = "Red";
        bucket12.price = 320;
        bucket12.capacity = 15;
        bucket12.material = "Steel";

        Bucket bucket13 = new Bucket();
        bucket13.brand = "Supreme";
        bucket13.color = "Green";
        bucket13.price = 280;
        bucket13.capacity = 11;
        bucket13.material = "Steel";

        Bucket bucket14 = new Bucket();
        bucket14.brand = "Nilkamal";
        bucket14.color = "Yellow";
        bucket14.price = 340;
        bucket14.capacity = 17;
        bucket14.material = "Steel";

        Bucket bucket15 = new Bucket();
        bucket15.brand = "Prince";
        bucket15.color = "Black";
        bucket15.price = 300;
        bucket15.capacity = 14;
        bucket15.material = "Steel";

        Bucket bucket16 = new Bucket();
        bucket16.brand = "Cello";
        bucket16.color = "Pink";
        bucket16.price = 260;
        bucket16.capacity = 12;
        bucket16.material = "Steel";

        Bucket bucket17 = new Bucket();
        bucket17.brand = "Milton";
        bucket17.color = "White";
        bucket17.price = 310;
        bucket17.capacity = 16;
        bucket17.material = "Steel";

        Bucket bucket18 = new Bucket();
        bucket18.brand = "Supreme";
        bucket18.color = "Grey";
        bucket18.price = 295;
        bucket18.capacity = 13;
        bucket18.material = "Steel";

        Bucket bucket19 = new Bucket();
        bucket19.brand = "Nilkamal";
        bucket19.color = "Purple";
        bucket19.price = 330;
        bucket19.capacity = 15;
        bucket19.material = "Steel";

        Bucket bucket20 = new Bucket();
        bucket20.brand = "Prince";
        bucket20.color = "Orange";
        bucket20.price = 305;
        bucket20.capacity = 14;
        bucket20.material = "Steel";

        Bucket bucket21 = new Bucket();
        bucket21.brand = "Cello";
        bucket21.color = "Blue";
        bucket21.price = 250;
        bucket21.capacity = 10;
        bucket21.material = "Fiber";

        Bucket bucket22 = new Bucket();
        bucket22.brand = "Milton";
        bucket22.color = "Red";
        bucket22.price = 320;
        bucket22.capacity = 15;
        bucket22.material = "Fiber";

        Bucket bucket23 = new Bucket();
        bucket23.brand = "Supreme";
        bucket23.color = "Green";
        bucket23.price = 280;
        bucket23.capacity = 11;
        bucket23.material = "Fiber";

        Bucket bucket24 = new Bucket();
        bucket24.brand = "Nilkamal";
        bucket24.color = "Yellow";
        bucket24.price = 340;
        bucket24.capacity = 17;
        bucket24.material = "Fiber";

        Bucket bucket25 = new Bucket();
        bucket25.brand = "Prince";
        bucket25.color = "Black";
        bucket25.price = 300;
        bucket25.capacity = 14;
        bucket25.material = "Fiber";


        // -------- Parameterized Constructor (20 instances) --------

        Bucket b1 = new Bucket("Cello","Blue",250,10,"Plastic");
        Bucket b2 = new Bucket("Milton","Red",300,12,"Plastic");
        Bucket b3 = new Bucket("Supreme","Green",280,11,"Plastic");
        Bucket b4 = new Bucket("Nilkamal","Yellow",320,15,"Plastic");
        Bucket b5 = new Bucket("Prince","Black",270,10,"Plastic");
        Bucket b6 = new Bucket("Cello","Pink",260,12,"Plastic");
        Bucket b7 = new Bucket("Milton","White",290,14,"Plastic");
        Bucket b8 = new Bucket("Supreme","Grey",310,16,"Plastic");
        Bucket b9 = new Bucket("Nilkamal","Purple",330,15,"Plastic");
        Bucket b10 = new Bucket("Prince","Orange",300,13,"Plastic");
        Bucket b11 = new Bucket("Cello","Blue",250,10,"Steel");
        Bucket b12 = new Bucket("Milton","Red",320,15,"Steel");
        Bucket b13 = new Bucket("Supreme","Green",280,11,"Steel");
        Bucket b14 = new Bucket("Nilkamal","Yellow",340,17,"Steel");
        Bucket b15 = new Bucket("Prince","Black",300,14,"Steel");
        Bucket b16 = new Bucket("Cello","Pink",260,12,"Steel");
        Bucket b17 = new Bucket("Milton","White",310,16,"Steel");
        Bucket b18 = new Bucket("Supreme","Grey",295,13,"Steel");
        Bucket b19 = new Bucket("Nilkamal","Purple",330,15,"Steel");
        Bucket b20 = new Bucket("Prince","Orange",305,14,"Steel");

    }
}