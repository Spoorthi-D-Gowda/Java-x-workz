class MapExecutor {

    public static void main(String[] args) {

        Map m1 = new Map(1,"World Map","Global",1.0,"National Geographic",2022,"English","Poster",120.0,true,500.50,"USA","Political","First","Mercator","Paper","Colorful","Global Coverage","High",4.6);
        m1.displayDetails();

        Map m2 = new Map(2,"India Map","India",0.5,"Survey of India",2021,"Hindi","Chart",90.0,false,300.75,"India","Political","Second","Lambert","Paper","Multicolor","Country Coverage","Medium",4.3);
        m2.displayDetails();

        Map m3 = new Map(3,"Asia Map","Asia",0.8,"Oxford Maps",2020,"English","Poster",100.0,true,450.60,"UK","Geographical","Third","Mercator","Canvas","Bright","Continent Coverage","High",4.5);
        m3.displayDetails();

        Map m4 = new Map(4,"Europe Map","Europe",0.7,"Rand McNally",2019,"French","Digital",80.0,true,350.40,"France","Political","Fourth","Robinson","Digital","Soft Colors","Regional Coverage","High",4.2);
        m4.displayDetails();

        Map m5 = new Map(5,"Africa Map","Africa",0.6,"Atlas Co",2018,"English","Poster",110.0,false,320.90,"South Africa","Physical","Fifth","Mercator","Paper","Bright","Continent Coverage","Medium",4.0);
        m5.displayDetails();

        Map m6 = new Map(6,"City Map","New York",0.3,"CityMaps Ltd",2023,"English","Digital",60.0,true,150.20,"USA","City Layout","Sixth","Lambert","Digital","Light","City Coverage","High",4.7);
        m6.displayDetails();

        Map m7 = new Map(7,"Tourist Map","Paris",0.2,"TourGuide",2022,"French","Brochure",50.0,true,120.75,"France","Tourist","Seventh","Mercator","Paper","Colorful","City Coverage","Medium",4.4);
        m7.displayDetails();

        Map m8 = new Map(8,"Railway Map","India Rail",0.4,"Indian Railways",2021,"English","Poster",95.0,false,210.60,"India","Transport","Eighth","Lambert","Paper","Bright","Nationwide","High",4.3);
        m8.displayDetails();

        Map m9 = new Map(9,"Historical Map","Ancient Rome",0.9,"History Atlas",2017,"Italian","Chart",85.0,false,275.10,"Italy","Historical","Ninth","Robinson","Canvas","Vintage","Empire Coverage","High",4.1);
        m9.displayDetails();

        Map m10 = new Map(10,"Weather Map","Global Weather",0.5,"Weather Channel",2024,"English","Digital",70.0,true,180.45,"USA","Climate","Tenth","Mercator","Digital","Dynamic","Global Coverage","Very High",4.8);
        m10.displayDetails();

    }
}