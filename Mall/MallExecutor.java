class MallExecutor {

    public static void main(String[] args) {

        Shop s1 = new Shop(1,"Zara","Fashion","Spain","Clothing");
        Shop s2 = new Shop(2,"H&M","Fashion","Sweden","Clothing");
        Shop s3 = new Shop(3,"Nike","Sportswear","USA","Footwear");
        Shop s4 = new Shop(4,"Adidas","Sportswear","Germany","Footwear");
        Shop s5 = new Shop(5,"Apple Store","Electronics","USA","Gadgets");
        Shop s6 = new Shop(6,"Samsung Store","Electronics","South Korea","Mobiles");
        Shop s7 = new Shop(7,"Puma","Sportswear","Germany","Shoes");
        Shop s8 = new Shop(8,"Levis","Fashion","USA","Denim");
        Shop s9 = new Shop(9,"Reliance Trends","Fashion","India","Clothing");
        Shop s10 = new Shop(10,"Pantaloons","Fashion","India","Clothing");
        Shop s11 = new Shop(11,"Titan","Accessories","India","Watches");
        Shop s12 = new Shop(12,"Tanishq","Jewellery","India","Gold");
        Shop s13 = new Shop(13,"Hamleys","Toys","UK","Kids Toys");
        Shop s14 = new Shop(14,"Croma","Electronics","India","Appliances");
        Shop s15 = new Shop(15,"Miniso","Lifestyle","Japan","Accessories");
        Shop s16 = new Shop(16,"Marks & Spencer","Fashion","UK","Clothing");
        Shop s17 = new Shop(17,"Woodland","Footwear","India","Shoes");
        Shop s18 = new Shop(18,"Bata","Footwear","Czech Republic","Shoes");
        Shop s19 = new Shop(19,"Lifestyle","Fashion","UAE","Clothing");
        Shop s20 = new Shop(20,"Shoppers Stop","Retail","India","Fashion");


        Mall m1 = new Mall(101,"Orion Mall","Bangalore","Rajajinagar",s1);
        Mall m2 = new Mall(102,"Forum Mall","Bangalore","Koramangala",s2);
        Mall m3 = new Mall(103,"Garuda Mall","Bangalore","Magrath Road",s3);
        Mall m4 = new Mall(104,"UB City Mall","Bangalore","Vittal Mallya Road",s4);
        Mall m5 = new Mall(105,"Phoenix Marketcity","Bangalore","Whitefield",s5);
        Mall m6 = new Mall(106,"GT World Mall","Bangalore","Magadi Road",s6);
        Mall m7 = new Mall(107,"Esteem Mall","Bangalore","Hebbal",s7);
        Mall m8 = new Mall(108,"Total Mall","Bangalore","Sarjapur Road",s8);
        Mall m9 = new Mall(109,"Central Mall","Bangalore","Bellandur",s9);
        Mall m10 = new Mall(110,"Royal Meenakshi Mall","Bangalore","Bannerghatta Road",s10);
        Mall m11 = new Mall(111,"Inorbit Mall","Hyderabad","Hitech City",s11);
        Mall m12 = new Mall(112,"City Centre Mall","Kolkata","Salt Lake",s12);
        Mall m13 = new Mall(113,"DLF Mall","Delhi","Noida",s13);
        Mall m14 = new Mall(114,"Select Citywalk","Delhi","Saket",s14);
        Mall m15 = new Mall(115,"Express Avenue","Chennai","Royapettah",s15);
        Mall m16 = new Mall(116,"Lulu Mall","Kochi","Edappally",s16);
        Mall m17 = new Mall(117,"High Street Phoenix","Mumbai","Lower Parel",s17);
        Mall m18 = new Mall(118,"R City Mall","Mumbai","Ghatkopar",s18);
        Mall m19 = new Mall(119,"Amanora Mall","Pune","Hadapsar",s19);
        Mall m20 = new Mall(120,"Elante Mall","Chandigarh","Industrial Area",s20);


        m1.getMallDetails();
        m2.getMallDetails();
        m3.getMallDetails();
        m4.getMallDetails();
        m5.getMallDetails();
        m6.getMallDetails();
        m7.getMallDetails();
        m8.getMallDetails();
        m9.getMallDetails();
        m10.getMallDetails();
        m11.getMallDetails();
        m12.getMallDetails();
        m13.getMallDetails();
        m14.getMallDetails();
        m15.getMallDetails();
        m16.getMallDetails();
        m17.getMallDetails();
        m18.getMallDetails();
        m19.getMallDetails();
        m20.getMallDetails();

    }
}