class DiabetesExecutor {

    public static void main(String[] args) {

        Diabetes d1 = new Diabetes(1,"Ramesh",45,"Male","Type 2",2018,180.5,15.2,"Metformin","Dr. Kumar","Apollo Hospital","Bangalore","India","Low Sugar Diet","Morning Walk",3,"Yes","Medication","Stable",4.5);
        d1.displayDetails();

        Diabetes d2 = new Diabetes(2,"Sita",50,"Female","Type 1",2015,210.0,18.0,"Insulin","Dr. Mehta","Fortis Hospital","Delhi","India","Controlled Diet","Yoga",4,"No","Insulin Therapy","Under Control",4.2);
        d2.displayDetails();

        Diabetes d3 = new Diabetes(3,"Arjun",38,"Male","Type 2",2020,165.3,12.4,"Glimepiride","Dr. Sharma","Manipal Hospital","Bangalore","India","Balanced Diet","Gym",2,"Yes","Medication","Stable",4.0);
        d3.displayDetails();

        Diabetes d4 = new Diabetes(4,"Lakshmi",55,"Female","Type 2",2017,190.8,16.5,"Metformin","Dr. Reddy","Care Hospital","Hyderabad","India","Low Carb Diet","Walking",3,"Yes","Medication","Improving",4.3);
        d4.displayDetails();

        Diabetes d5 = new Diabetes(5,"John",60,"Male","Type 1",2012,220.7,19.3,"Insulin","Dr. Smith","Mayo Clinic","Minnesota","USA","Diabetic Diet","Cycling",4,"Yes","Insulin Therapy","Stable",4.6);
        d5.displayDetails();

        Diabetes d6 = new Diabetes(6,"Priya",42,"Female","Type 2",2019,175.6,14.1,"Metformin","Dr. Patel","Sterling Hospital","Ahmedabad","India","Balanced Diet","Yoga",2,"No","Medication","Stable",4.1);
        d6.displayDetails();

        Diabetes d7 = new Diabetes(7,"Rahul",48,"Male","Type 2",2016,185.0,15.9,"Glipizide","Dr. Singh","AIIMS","Delhi","India","Low Sugar Diet","Jogging",3,"Yes","Medication","Under Observation",4.2);
        d7.displayDetails();

        Diabetes d8 = new Diabetes(8,"Meena",52,"Female","Type 2",2014,195.4,17.0,"Metformin","Dr. Nair","Aster Hospital","Kochi","India","Controlled Diet","Walking",4,"Yes","Medication","Stable",4.4);
        d8.displayDetails();

        Diabetes d9 = new Diabetes(9,"David",47,"Male","Type 1",2013,205.2,18.7,"Insulin","Dr. Brown","Cleveland Clinic","Ohio","USA","Diabetic Diet","Swimming",4,"No","Insulin Therapy","Stable",4.5);
        d9.displayDetails();

        Diabetes d10 = new Diabetes(10,"Anita",40,"Female","Type 2",2021,160.8,11.6,"Metformin","Dr. Gupta","Max Hospital","Delhi","India","Low Carb Diet","Yoga",2,"Yes","Medication","Improving",4.3);
        d10.displayDetails();

    }
}