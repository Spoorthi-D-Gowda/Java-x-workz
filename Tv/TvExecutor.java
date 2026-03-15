class TvExecutor {

    public static void main(String[] args) {

        Channel c1 = new Channel(1,"Star Plus","Entertainment","India","Hindi");
        Channel c2 = new Channel(2,"Colors TV","Entertainment","India","Hindi");
        Channel c3 = new Channel(3,"Zee TV","Entertainment","India","Hindi");
        Channel c4 = new Channel(4,"Sony TV","Entertainment","India","Hindi");
        Channel c5 = new Channel(5,"Sun TV","Entertainment","India","Tamil");
        Channel c6 = new Channel(6,"Gemini TV","Entertainment","India","Telugu");
        Channel c7 = new Channel(7,"Udaya TV","Entertainment","India","Kannada");
        Channel c8 = new Channel(8,"Asianet","Entertainment","India","Malayalam");
        Channel c9 = new Channel(9,"Star Sports","Sports","India","English");
        Channel c10 = new Channel(10,"Sony Sports","Sports","India","English");
        Channel c11 = new Channel(11,"Discovery","Documentary","USA","English");
        Channel c12 = new Channel(12,"National Geographic","Documentary","USA","English");
        Channel c13 = new Channel(13,"Cartoon Network","Kids","USA","English");
        Channel c14 = new Channel(14,"Pogo","Kids","India","English");
        Channel c15 = new Channel(15,"Nickelodeon","Kids","USA","English");
        Channel c16 = new Channel(16,"CNN","News","USA","English");
        Channel c17 = new Channel(17,"BBC News","News","UK","English");
        Channel c18 = new Channel(18,"NDTV","News","India","English");
        Channel c19 = new Channel(19,"Times Now","News","India","English");
        Channel c20 = new Channel(20,"Republic TV","News","India","English");


        Tv t1 = new Tv(101,"Samsung Smart TV","Electronics","South Korea","LED",c1);
        Tv t2 = new Tv(102,"LG OLED TV","Electronics","South Korea","OLED",c2);
        Tv t3 = new Tv(103,"Sony Bravia","Electronics","Japan","LED",c3);
        Tv t4 = new Tv(104,"Panasonic TV","Electronics","Japan","LED",c4);
        Tv t5 = new Tv(105,"Mi Smart TV","Electronics","China","LED",c5);
        Tv t6 = new Tv(106,"OnePlus TV","Electronics","China","QLED",c6);
        Tv t7 = new Tv(107,"TCL Smart TV","Electronics","China","LED",c7);
        Tv t8 = new Tv(108,"Realme TV","Electronics","China","LED",c8);
        Tv t9 = new Tv(109,"Samsung QLED","Electronics","South Korea","QLED",c9);
        Tv t10 = new Tv(110,"Sony OLED","Electronics","Japan","OLED",c10);
        Tv t11 = new Tv(111,"LG NanoCell","Electronics","South Korea","LED",c11);
        Tv t12 = new Tv(112,"Vu Premium TV","Electronics","India","LED",c12);
        Tv t13 = new Tv(113,"Thomson TV","Electronics","France","LED",c13);
        Tv t14 = new Tv(114,"Kodak Smart TV","Electronics","USA","LED",c14);
        Tv t15 = new Tv(115,"Philips Smart TV","Electronics","Netherlands","LED",c15);
        Tv t16 = new Tv(116,"Sharp Aquos","Electronics","Japan","LED",c16);
        Tv t17 = new Tv(117,"Hisense TV","Electronics","China","LED",c17);
        Tv t18 = new Tv(118,"Skyworth TV","Electronics","China","LED",c18);
        Tv t19 = new Tv(119,"Motorola TV","Electronics","USA","LED",c19);
        Tv t20 = new Tv(120,"Nokia Smart TV","Electronics","Finland","LED",c20);


        t1.getTvDetails();
        t2.getTvDetails();
        t3.getTvDetails();
        t4.getTvDetails();
        t5.getTvDetails();
        t6.getTvDetails();
        t7.getTvDetails();
        t8.getTvDetails();
        t9.getTvDetails();
        t10.getTvDetails();
        t11.getTvDetails();
        t12.getTvDetails();
        t13.getTvDetails();
        t14.getTvDetails();
        t15.getTvDetails();
        t16.getTvDetails();
        t17.getTvDetails();
        t18.getTvDetails();
        t19.getTvDetails();
        t20.getTvDetails();

    }
}