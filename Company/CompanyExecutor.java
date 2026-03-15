class CompanyExecutor {

    public static void main(String[] args) {

        Project p1 = new Project(1,"Windows OS","Software","Microsoft","USA");
        Project p2 = new Project(2,"Android OS","Software","Google","USA");
        Project p3 = new Project(3,"iPhone","Mobile","Apple","USA");
        Project p4 = new Project(4,"AWS Cloud","Cloud","Amazon","USA");
        Project p5 = new Project(5,"Azure Cloud","Cloud","Microsoft","USA");
        Project p6 = new Project(6,"Tesla Car","Automobile","Tesla","USA");
        Project p7 = new Project(7,"Galaxy Phone","Mobile","Samsung","South Korea");
        Project p8 = new Project(8,"PlayStation","Gaming","Sony","Japan");
        Project p9 = new Project(9,"Reliance Jio","Telecom","Reliance","India");
        Project p10 = new Project(10,"Airtel Network","Telecom","Airtel","India");
        Project p11 = new Project(11,"Infosys Finacle","Software","Infosys","India");
        Project p12 = new Project(12,"TCS BaNCS","Software","TCS","India");
        Project p13 = new Project(13,"Meta VR","Technology","Meta","USA");
        Project p14 = new Project(14,"SpaceX Rocket","Space","SpaceX","USA");
        Project p15 = new Project(15,"Starlink","Satellite","SpaceX","USA");
        Project p16 = new Project(16,"Flipkart Marketplace","Ecommerce","Flipkart","India");
        Project p17 = new Project(17,"Paytm Payments","Fintech","Paytm","India");
        Project p18 = new Project(18,"Ola Electric","EV","Ola","India");
        Project p19 = new Project(19,"Swiggy Delivery","Food Tech","Swiggy","India");
        Project p20 = new Project(20,"Uber Ride","Transport","Uber","USA");


        Company c1 = new Company(101,"Microsoft","Technology","USA","Redmond",p1);
        Company c2 = new Company(102,"Google","Technology","USA","California",p2);
        Company c3 = new Company(103,"Apple","Technology","USA","California",p3);
        Company c4 = new Company(104,"Amazon","Technology","USA","Seattle",p4);
        Company c5 = new Company(105,"Microsoft","Technology","USA","Redmond",p5);
        Company c6 = new Company(106,"Tesla","Automobile","USA","Texas",p6);
        Company c7 = new Company(107,"Samsung","Electronics","South Korea","Seoul",p7);
        Company c8 = new Company(108,"Sony","Electronics","Japan","Tokyo",p8);
        Company c9 = new Company(109,"Reliance","Conglomerate","India","Mumbai",p9);
        Company c10 = new Company(110,"Airtel","Telecom","India","Delhi",p10);
        Company c11 = new Company(111,"Infosys","IT","India","Bangalore",p11);
        Company c12 = new Company(112,"TCS","IT","India","Mumbai",p12);
        Company c13 = new Company(113,"Meta","Technology","USA","California",p13);
        Company c14 = new Company(114,"SpaceX","Space","USA","Texas",p14);
        Company c15 = new Company(115,"SpaceX","Space","USA","Texas",p15);
        Company c16 = new Company(116,"Flipkart","Ecommerce","India","Bangalore",p16);
        Company c17 = new Company(117,"Paytm","Fintech","India","Noida",p17);
        Company c18 = new Company(118,"Ola","Transport","India","Bangalore",p18);
        Company c19 = new Company(119,"Swiggy","Food Tech","India","Bangalore",p19);
        Company c20 = new Company(120,"Uber","Transport","USA","San Francisco",p20);


        c1.getCompanyDetails();
        c2.getCompanyDetails();
        c3.getCompanyDetails();
        c4.getCompanyDetails();
        c5.getCompanyDetails();
        c6.getCompanyDetails();
        c7.getCompanyDetails();
        c8.getCompanyDetails();
        c9.getCompanyDetails();
        c10.getCompanyDetails();
        c11.getCompanyDetails();
        c12.getCompanyDetails();
        c13.getCompanyDetails();
        c14.getCompanyDetails();
        c15.getCompanyDetails();
        c16.getCompanyDetails();
        c17.getCompanyDetails();
        c18.getCompanyDetails();
        c19.getCompanyDetails();
        c20.getCompanyDetails();

    }
}