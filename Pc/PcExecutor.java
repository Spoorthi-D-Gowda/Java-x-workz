class PcExecutor {

    public static void main(String[] args) {

        Hardware h1 = new Hardware(1,"Intel Core i9","Processor","Intel","5.2GHz");
        Hardware h2 = new Hardware(2,"AMD Ryzen 9","Processor","AMD","4.9GHz");
        Hardware h3 = new Hardware(3,"Nvidia RTX 4090","GPU","Nvidia","24GB");
        Hardware h4 = new Hardware(4,"AMD Radeon RX 7900","GPU","AMD","20GB");
        Hardware h5 = new Hardware(5,"Samsung 980 Pro","SSD","Samsung","1TB");
        Hardware h6 = new Hardware(6,"WD Black SN850","SSD","Western Digital","1TB");
        Hardware h7 = new Hardware(7,"Corsair Vengeance","RAM","Corsair","32GB");
        Hardware h8 = new Hardware(8,"G.Skill Trident Z","RAM","G.Skill","32GB");
        Hardware h9 = new Hardware(9,"ASUS ROG Maximus","Motherboard","ASUS","Z790");
        Hardware h10 = new Hardware(10,"MSI MPG Carbon","Motherboard","MSI","B650");
        Hardware h11 = new Hardware(11,"Seagate Barracuda","HDD","Seagate","2TB");
        Hardware h12 = new Hardware(12,"Kingston NV2","SSD","Kingston","1TB");
        Hardware h13 = new Hardware(13,"Cooler Master Hyper 212","CPU Cooler","CoolerMaster","Air Cooling");
        Hardware h14 = new Hardware(14,"NZXT Kraken X63","CPU Cooler","NZXT","Liquid Cooling");
        Hardware h15 = new Hardware(15,"Corsair RM850","Power Supply","Corsair","850W");
        Hardware h16 = new Hardware(16,"EVGA SuperNova 750","Power Supply","EVGA","750W");
        Hardware h17 = new Hardware(17,"ASUS TUF RTX 4070","GPU","Nvidia","12GB");
        Hardware h18 = new Hardware(18,"Gigabyte Aorus Elite","Motherboard","Gigabyte","Z690");
        Hardware h19 = new Hardware(19,"Crucial Ballistix","RAM","Crucial","16GB");
        Hardware h20 = new Hardware(20,"Samsung 870 EVO","SSD","Samsung","2TB");


        Pc p1 = new Pc(101,"Gaming Beast","Gaming PC","USA","Windows 11",h1);
        Pc p2 = new Pc(102,"Creator Studio","Workstation","USA","Windows 11",h2);
        Pc p3 = new Pc(103,"Ultra Gaming","Gaming PC","USA","Windows 11",h3);
        Pc p4 = new Pc(104,"Radeon Build","Gaming PC","USA","Windows 11",h4);
        Pc p5 = new Pc(105,"Speed Machine","Gaming PC","USA","Windows 11",h5);
        Pc p6 = new Pc(106,"Pro Editor","Workstation","USA","Windows 11",h6);
        Pc p7 = new Pc(107,"Extreme Gamer","Gaming PC","USA","Windows 11",h7);
        Pc p8 = new Pc(108,"Streaming Rig","Streaming PC","USA","Windows 11",h8);
        Pc p9 = new Pc(109,"ROG Monster","Gaming PC","USA","Windows 11",h9);
        Pc p10 = new Pc(110,"MSI Dominator","Gaming PC","USA","Windows 11",h10);
        Pc p11 = new Pc(111,"Storage King","Workstation","USA","Windows 10",h11);
        Pc p12 = new Pc(112,"Developer PC","Workstation","USA","Linux",h12);
        Pc p13 = new Pc(113,"Cool Build","Gaming PC","USA","Windows 11",h13);
        Pc p14 = new Pc(114,"Liquid Beast","Gaming PC","USA","Windows 11",h14);
        Pc p15 = new Pc(115,"Power Tower","Gaming PC","USA","Windows 11",h15);
        Pc p16 = new Pc(116,"Energy Saver","Office PC","USA","Windows 10",h16);
        Pc p17 = new Pc(117,"RTX Gamer","Gaming PC","USA","Windows 11",h17);
        Pc p18 = new Pc(118,"Aorus Pro","Gaming PC","USA","Windows 11",h18);
        Pc p19 = new Pc(119,"Budget Build","Office PC","India","Windows 10",h19);
        Pc p20 = new Pc(120,"SSD Monster","Gaming PC","USA","Windows 11",h20);


        p1.getPcDetails();
        p2.getPcDetails();
        p3.getPcDetails();
        p4.getPcDetails();
        p5.getPcDetails();
        p6.getPcDetails();
        p7.getPcDetails();
        p8.getPcDetails();
        p9.getPcDetails();
        p10.getPcDetails();
        p11.getPcDetails();
        p12.getPcDetails();
        p13.getPcDetails();
        p14.getPcDetails();
        p15.getPcDetails();
        p16.getPcDetails();
        p17.getPcDetails();
        p18.getPcDetails();
        p19.getPcDetails();
        p20.getPcDetails();

    }
}