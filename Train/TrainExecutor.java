class TrainExecutor {

    public static void main(String[] args) {

        Boggy b1 = new Boggy(1,"Sleeper",72,"Blue","ICF");
        Boggy b2 = new Boggy(2,"AC",64,"White","BEML");
        Boggy b3 = new Boggy(3,"General",90,"Blue","BHEL");
        Boggy b4 = new Boggy(4,"AC",60,"Grey","BEML");
        Boggy b5 = new Boggy(5,"Sleeper",72,"Green","ICF");
        Boggy b6 = new Boggy(6,"General",100,"Blue","BHEL");
        Boggy b7 = new Boggy(7,"AC",64,"Red","BEML");
        Boggy b8 = new Boggy(8,"Sleeper",72,"Yellow","ICF");
        Boggy b9 = new Boggy(9,"General",95,"Blue","BHEL");
        Boggy b10 = new Boggy(10,"AC",60,"White","BEML");
        Boggy b11 = new Boggy(11,"Sleeper",72,"Blue","ICF");
        Boggy b12 = new Boggy(12,"General",100,"Grey","BHEL");
        Boggy b13 = new Boggy(13,"AC",64,"White","BEML");
        Boggy b14 = new Boggy(14,"Sleeper",72,"Green","ICF");
        Boggy b15 = new Boggy(15,"General",95,"Blue","BHEL");
        Boggy b16 = new Boggy(16,"AC",60,"Red","BEML");
        Boggy b17 = new Boggy(17,"Sleeper",72,"Yellow","ICF");
        Boggy b18 = new Boggy(18,"General",100,"Grey","BHEL");
        Boggy b19 = new Boggy(19,"AC",64,"White","BEML");
        Boggy b20 = new Boggy(20,"Sleeper",72,"Blue","ICF");


        Train t1 = new Train(101,"Shatabdi","Bangalore","Mysore",b1);
        Train t2 = new Train(102,"Rajdhani","Delhi","Mumbai",b2);
        Train t3 = new Train(103,"Express","Chennai","Madurai",b3);
        Train t4 = new Train(104,"Superfast","Hyderabad","Vizag",b4);
        Train t5 = new Train(105,"Intercity","Bangalore","Hubli",b5);
        Train t6 = new Train(106,"Passenger","Tumkur","Bangalore",b6);
        Train t7 = new Train(107,"Duronto","Delhi","Bangalore",b7);
        Train t8 = new Train(108,"Mail","Mysore","Chennai",b8);
        Train t9 = new Train(109,"JanShatabdi","Bangalore","Mangalore",b9);
        Train t10 = new Train(110,"GaribRath","Delhi","Patna",b10);
        Train t11 = new Train(111,"Express","Pune","Mumbai",b11);
        Train t12 = new Train(112,"Passenger","Belgaum","Hubli",b12);
        Train t13 = new Train(113,"Superfast","Chennai","Coimbatore",b13);
        Train t14 = new Train(114,"Mail","Bangalore","Chennai",b14);
        Train t15 = new Train(115,"Rajdhani","Delhi","Kolkata",b15);
        Train t16 = new Train(116,"Duronto","Mumbai","Delhi",b16);
        Train t17 = new Train(117,"Express","Hubli","Bangalore",b17);
        Train t18 = new Train(118,"Passenger","Mysore","Tumkur",b18);
        Train t19 = new Train(119,"Superfast","Chennai","Bangalore",b19);
        Train t20 = new Train(120,"Intercity","Bangalore","Chennai",b20);


        t1.getTrainDetails();
        t2.getTrainDetails();
        t3.getTrainDetails();
        t4.getTrainDetails();
        t5.getTrainDetails();
        t6.getTrainDetails();
        t7.getTrainDetails();
        t8.getTrainDetails();
        t9.getTrainDetails();
        t10.getTrainDetails();
        t11.getTrainDetails();
        t12.getTrainDetails();
        t13.getTrainDetails();
        t14.getTrainDetails();
        t15.getTrainDetails();
        t16.getTrainDetails();
        t17.getTrainDetails();
        t18.getTrainDetails();
        t19.getTrainDetails();
        t20.getTrainDetails();

    }
}