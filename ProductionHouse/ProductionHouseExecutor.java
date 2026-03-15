class ProductionHouseExecutor {

    public static void main(String[] args) {

        Movie m1 = new Movie(1,"RRR","Action","India","2022");
        Movie m2 = new Movie(2,"Baahubali","Epic","India","2015");
        Movie m3 = new Movie(3,"Avatar","SciFi","USA","2009");
        Movie m4 = new Movie(4,"Titanic","Romance","USA","1997");
        Movie m5 = new Movie(5,"Inception","SciFi","USA","2010");
        Movie m6 = new Movie(6,"Interstellar","SciFi","USA","2014");
        Movie m7 = new Movie(7,"The Dark Knight","Action","USA","2008");
        Movie m8 = new Movie(8,"KGF","Action","India","2018");
        Movie m9 = new Movie(9,"KGF Chapter 2","Action","India","2022");
        Movie m10 = new Movie(10,"Pushpa","Action","India","2021");
        Movie m11 = new Movie(11,"Dangal","Sports","India","2016");
        Movie m12 = new Movie(12,"3 Idiots","Comedy","India","2009");
        Movie m13 = new Movie(13,"Jurassic Park","Adventure","USA","1993");
        Movie m14 = new Movie(14,"Frozen","Animation","USA","2013");
        Movie m15 = new Movie(15,"Lion King","Animation","USA","1994");
        Movie m16 = new Movie(16,"Spider Man","Action","USA","2002");
        Movie m17 = new Movie(17,"Iron Man","Action","USA","2008");
        Movie m18 = new Movie(18,"Doctor Strange","Fantasy","USA","2016");
        Movie m19 = new Movie(19,"Black Panther","Action","USA","2018");
        Movie m20 = new Movie(20,"Avengers Endgame","Action","USA","2019");


        ProductionHouse p1 = new ProductionHouse(101,"DVV Entertainment","Film Production","India","Hyderabad",m1);
        ProductionHouse p2 = new ProductionHouse(102,"Arka Media","Film Production","India","Hyderabad",m2);
        ProductionHouse p3 = new ProductionHouse(103,"20th Century Fox","Film Production","USA","Hollywood",m3);
        ProductionHouse p4 = new ProductionHouse(104,"Paramount Pictures","Film Production","USA","Hollywood",m4);
        ProductionHouse p5 = new ProductionHouse(105,"Warner Bros","Film Production","USA","Hollywood",m5);
        ProductionHouse p6 = new ProductionHouse(106,"Legendary Pictures","Film Production","USA","Hollywood",m6);
        ProductionHouse p7 = new ProductionHouse(107,"Warner Bros","Film Production","USA","Hollywood",m7);
        ProductionHouse p8 = new ProductionHouse(108,"Hombale Films","Film Production","India","Bangalore",m8);
        ProductionHouse p9 = new ProductionHouse(109,"Hombale Films","Film Production","India","Bangalore",m9);
        ProductionHouse p10 = new ProductionHouse(110,"Mythri Movie Makers","Film Production","India","Hyderabad",m10);
        ProductionHouse p11 = new ProductionHouse(111,"Aamir Khan Productions","Film Production","India","Mumbai",m11);
        ProductionHouse p12 = new ProductionHouse(112,"Vinod Chopra Films","Film Production","India","Mumbai",m12);
        ProductionHouse p13 = new ProductionHouse(113,"Universal Pictures","Film Production","USA","Hollywood",m13);
        ProductionHouse p14 = new ProductionHouse(114,"Disney Studios","Film Production","USA","California",m14);
        ProductionHouse p15 = new ProductionHouse(115,"Disney Studios","Film Production","USA","California",m15);
        ProductionHouse p16 = new ProductionHouse(116,"Marvel Studios","Film Production","USA","California",m16);
        ProductionHouse p17 = new ProductionHouse(117,"Marvel Studios","Film Production","USA","California",m17);
        ProductionHouse p18 = new ProductionHouse(118,"Marvel Studios","Film Production","USA","California",m18);
        ProductionHouse p19 = new ProductionHouse(119,"Marvel Studios","Film Production","USA","California",m19);
        ProductionHouse p20 = new ProductionHouse(120,"Marvel Studios","Film Production","USA","California",m20);


        p1.getProductionHouseDetails();
        p2.getProductionHouseDetails();
        p3.getProductionHouseDetails();
        p4.getProductionHouseDetails();
        p5.getProductionHouseDetails();
        p6.getProductionHouseDetails();
        p7.getProductionHouseDetails();
        p8.getProductionHouseDetails();
        p9.getProductionHouseDetails();
        p10.getProductionHouseDetails();
        p11.getProductionHouseDetails();
        p12.getProductionHouseDetails();
        p13.getProductionHouseDetails();
        p14.getProductionHouseDetails();
        p15.getProductionHouseDetails();
        p16.getProductionHouseDetails();
        p17.getProductionHouseDetails();
        p18.getProductionHouseDetails();
        p19.getProductionHouseDetails();
        p20.getProductionHouseDetails();

    }
}