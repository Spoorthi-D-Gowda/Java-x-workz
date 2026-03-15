class GoogleExecutor {

    public static void main(String[] args) {

        Google g1 = new Google(1,"Google","Larry Page",1998,"California","Sundar Pichai",150000,280.5,"Google Search",true,true,true,"Search Engine","Alphabet","USA",70,1800.5,"Java",true,"Gmail");
        g1.displayDetails();

        Google g2 = new Google(2,"YouTube","Chad Hurley",2005,"San Bruno","Neal Mohan",2000,29.0,"YouTube Search",true,true,true,"Video Platform","Google","USA",15,500.2,"Python",true,"YouTube Premium");
        g2.displayDetails();

        Google g3 = new Google(3,"DeepMind","Demis Hassabis",2010,"London","Demis Hassabis",1200,5.5,"AI Research",true,false,false,"Artificial Intelligence","Alphabet","UK",5,120.3,"Python",true,"AlphaGo");
        g3.displayDetails();

        Google g4 = new Google(4,"Waymo","Sebastian Thrun",2009,"Arizona","Tekedra Mawakana",2500,8.4,"Autonomous Navigation",true,false,false,"Self Driving Cars","Alphabet","USA",8,200.6,"C++",true,"Waymo One");
        g4.displayDetails();

        Google g5 = new Google(5,"Google Cloud","Thomas Kurian",2017,"California","Thomas Kurian",50000,95.0,"Cloud Search",true,true,false,"Cloud Platform","Alphabet","USA",30,600.5,"Go",true,"BigQuery");
        g5.displayDetails();

        Google g6 = new Google(6,"Android","Andy Rubin",2003,"California","Sameer Samat",30000,60.4,"Play Store Search",true,true,true,"Mobile OS","Google","USA",20,450.7,"Kotlin",true,"Android OS");
        g6.displayDetails();

        Google g7 = new Google(7,"Nest","Tony Fadell",2010,"California","Matt Rogers",1500,3.8,"Smart Home Search",true,false,false,"Smart Home Devices","Google","USA",10,90.4,"Java",true,"Nest Thermostat");
        g7.displayDetails();

        Google g8 = new Google(8,"Fitbit","James Park",2007,"California","James Park",2800,4.6,"Fitness Data Search",true,false,false,"Fitness Tracker","Google","USA",12,110.9,"JavaScript",true,"Fitbit App");
        g8.displayDetails();

        Google g9 = new Google(9,"Waze","Ehud Shabtai",2006,"Tel Aviv","Neha Parikh",700,1.2,"Navigation Search",true,false,false,"Navigation App","Google","Israel",6,70.5,"Java",true,"Waze App");
        g9.displayDetails();

        Google g10 = new Google(10,"Google Fiber","Kevin Lo",2012,"Kansas City","Dinni Jain",1800,2.3,"Network Services",true,true,false,"Fiber Internet","Alphabet","USA",4,55.6,"Python",true,"Fiber Internet");
        g10.displayDetails();

    }
}