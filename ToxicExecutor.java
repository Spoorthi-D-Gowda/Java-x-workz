class ToxicExecutor {

    public static void main(String[] args) {

        Toxic t1 = new Toxic(1,"Cyanide","Poison",10,"Solid","White","Bitter Almond",26.0,"Lab","Mining",9,"Cool","High","ChemCorp","USA","HX01",27.0,634.0,"Reactive",4.5);
        t1.displayDetails();

        Toxic t2 = new Toxic(2,"Arsenic","Heavy Metal",9,"Solid","Grey","Odorless",74.9,"Natural","Pesticide",8,"Dry","Medium","ToxicLabs","India","HX02",817.0,614.0,"Moderate",4.1);
        t2.displayDetails();

        Toxic t3 = new Toxic(3,"Mercury","Heavy Metal",8,"Liquid","Silver","Metallic",200.5,"Mining","Thermometers",7,"Cool","High","MetalWorks","China","HX03",356.7,-38.8,"Reactive",4.3);
        t3.displayDetails();

        Toxic t4 = new Toxic(4,"Lead","Heavy Metal",7,"Solid","Bluish Grey","None",207.2,"Mining","Batteries",7,"Dry","Medium","LeadCorp","UK","HX04",1749.0,327.5,"Low",4.0);
        t4.displayDetails();

        Toxic t5 = new Toxic(5,"Chlorine","Gas",8,"Gas","Green","Pungent",70.9,"Chemical Plant","Water Treatment",8,"Cold","High","ChemSafe","Germany","HX05",-34.0,-101.0,"Highly Reactive",4.4);
        t5.displayDetails();

        Toxic t6 = new Toxic(6,"Ammonia","Gas",6,"Gas","Colorless","Sharp",17.0,"Industry","Fertilizer",6,"Cool","Medium","AgriChem","Canada","HX06",-33.3,-77.7,"Moderate",3.9);
        t6.displayDetails();

        Toxic t7 = new Toxic(7,"Benzene","Organic",7,"Liquid","Colorless","Sweet",78.1,"Petroleum","Solvent",7,"Cool","High","PetroChem","USA","HX07",80.1,5.5,"Reactive",4.2);
        t7.displayDetails();

        Toxic t8 = new Toxic(8,"Formaldehyde","Organic",6,"Liquid","Colorless","Strong",30.0,"Industry","Preservative",6,"Cool","Medium","BioChem","Japan","HX08",-19.0,-92.0,"Moderate",4.0);
        t8.displayDetails();

        Toxic t9 = new Toxic(9,"Sulfur Dioxide","Gas",7,"Gas","Colorless","Pungent",64.1,"Volcano","Food Preservative",7,"Cold","Medium","EnviroChem","Italy","HX09",-10.0,-72.7,"Reactive",4.1);
        t9.displayDetails();

        Toxic t10 = new Toxic(10,"Carbon Monoxide","Gas",9,"Gas","Colorless","Odorless",28.0,"Combustion","Fuel Emission",9,"Normal","High","GasTech","Australia","HX10",-191.5,-205.0,"Highly Reactive",4.6);
        t10.displayDetails();

    }
}