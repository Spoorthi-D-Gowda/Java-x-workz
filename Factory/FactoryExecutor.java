class FactoryExecutor {

    public static void main(String[] args) {

        Machine m1 = new Machine(1,"CNC Machine","Manufacturing","Germany","Siemens");
        Machine m2 = new Machine(2,"Lathe Machine","Manufacturing","Japan","Mazak");
        Machine m3 = new Machine(3,"Milling Machine","Manufacturing","USA","Bridgeport");
        Machine m4 = new Machine(4,"Drilling Machine","Industrial","Germany","Bosch");
        Machine m5 = new Machine(5,"Laser Cutter","Cutting","China","HSG");
        Machine m6 = new Machine(6,"3D Printer","Prototype","USA","Stratasys");
        Machine m7 = new Machine(7,"Hydraulic Press","Metal Forming","Germany","Schuler");
        Machine m8 = new Machine(8,"Injection Molding","Plastic","Japan","Sumitomo");
        Machine m9 = new Machine(9,"Packaging Machine","Packaging","Italy","IMA");
        Machine m10 = new Machine(10,"Conveyor System","Automation","USA","FlexLink");
        Machine m11 = new Machine(11,"Robotic Arm","Automation","Japan","Fanuc");
        Machine m12 = new Machine(12,"Grinding Machine","Finishing","Germany","Studer");
        Machine m13 = new Machine(13,"Welding Robot","Manufacturing","Japan","Yaskawa");
        Machine m14 = new Machine(14,"Stamping Machine","Metal","China","Yangli");
        Machine m15 = new Machine(15,"Bottle Filling","Packaging","Italy","Krones");
        Machine m16 = new Machine(16,"Food Processing","Food Industry","USA","GEA");
        Machine m17 = new Machine(17,"Textile Loom","Textile","India","Lakshmi");
        Machine m18 = new Machine(18,"Paper Cutter","Paper Industry","Sweden","Valmet");
        Machine m19 = new Machine(19,"Assembly Robot","Automation","Germany","KUKA");
        Machine m20 = new Machine(20,"Printing Press","Printing","Germany","Heidelberg");


        Factory f1 = new Factory(101,"Toyota Factory","Automobile","Japan","Aichi",m1);
        Factory f2 = new Factory(102,"Tesla Gigafactory","Automobile","USA","Texas",m2);
        Factory f3 = new Factory(103,"Foxconn Plant","Electronics","China","Shenzhen",m3);
        Factory f4 = new Factory(104,"Samsung Factory","Electronics","South Korea","Suwon",m4);
        Factory f5 = new Factory(105,"Boeing Factory","Aircraft","USA","Seattle",m5);
        Factory f6 = new Factory(106,"Intel Fab","Semiconductor","USA","Arizona",m6);
        Factory f7 = new Factory(107,"Tata Motors Plant","Automobile","India","Pune",m7);
        Factory f8 = new Factory(108,"Hyundai Plant","Automobile","South Korea","Ulsan",m8);
        Factory f9 = new Factory(109,"BMW Factory","Automobile","Germany","Munich",m9);
        Factory f10 = new Factory(110,"Mercedes Plant","Automobile","Germany","Stuttgart",m10);
        Factory f11 = new Factory(111,"Apple Assembly","Electronics","China","Zhengzhou",m11);
        Factory f12 = new Factory(112,"Sony Factory","Electronics","Japan","Tokyo",m12);
        Factory f13 = new Factory(113,"LG Plant","Electronics","South Korea","Seoul",m13);
        Factory f14 = new Factory(114,"Nike Factory","Footwear","Vietnam","Hanoi",m14);
        Factory f15 = new Factory(115,"Adidas Plant","Footwear","Germany","Herzogenaurach",m15);
        Factory f16 = new Factory(116,"Nestle Factory","Food","Switzerland","Vevey",m16);
        Factory f17 = new Factory(117,"PepsiCo Plant","Beverage","USA","Chicago",m17);
        Factory f18 = new Factory(118,"CocaCola Plant","Beverage","USA","Atlanta",m18);
        Factory f19 = new Factory(119,"Reliance Factory","Petrochemical","India","Jamnagar",m19);
        Factory f20 = new Factory(120,"ITC Factory","FMCG","India","Bangalore",m20);


        f1.getFactoryDetails();
        f2.getFactoryDetails();
        f3.getFactoryDetails();
        f4.getFactoryDetails();
        f5.getFactoryDetails();
        f6.getFactoryDetails();
        f7.getFactoryDetails();
        f8.getFactoryDetails();
        f9.getFactoryDetails();
        f10.getFactoryDetails();
        f11.getFactoryDetails();
        f12.getFactoryDetails();
        f13.getFactoryDetails();
        f14.getFactoryDetails();
        f15.getFactoryDetails();
        f16.getFactoryDetails();
        f17.getFactoryDetails();
        f18.getFactoryDetails();
        f19.getFactoryDetails();
        f20.getFactoryDetails();

    }
}