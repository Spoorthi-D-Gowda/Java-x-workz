class CellExecutor {

    public static void main(String[] args) {

        Cell c1 = new Cell(1,"Neuron","Human",10.5,"Branched","Transmit Signals",true,500,"Lipid Bilayer",70.0,1.2,25,"Healthy",90.0,"DNA","Neuro Lab","USA","Neuroscience","SMP001",4.8);
        c1.displayDetails();

        Cell c2 = new Cell(2,"Red Blood Cell","Human",7.5,"Biconcave","Transport Oxygen",false,0,"Flexible Membrane",80.0,0.0,120,"Healthy",85.0,"DNA","Hematology Lab","UK","Blood Research","SMP002",4.6);
        c2.displayDetails();

        Cell c3 = new Cell(3,"White Blood Cell","Human",12.0,"Round","Immune Defense",true,300,"Plasma Membrane",75.0,0.8,10,"Healthy",88.0,"DNA","Immunology Lab","India","Immune Study","SMP003",4.5);
        c3.displayDetails();

        Cell c4 = new Cell(4,"Muscle Cell","Human",50.0,"Elongated","Contraction",true,800,"Sarcolemma",65.0,1.5,30,"Healthy",92.0,"DNA","Physiology Lab","Canada","Muscle Study","SMP004",4.4);
        c4.displayDetails();

        Cell c5 = new Cell(5,"Skin Cell","Human",30.0,"Flat","Protection",true,200,"Keratin Membrane",70.0,1.0,20,"Healthy",87.0,"DNA","Derm Lab","Germany","Dermatology","SMP005",4.3);
        c5.displayDetails();

        Cell c6 = new Cell(6,"Liver Cell","Human",20.0,"Polygonal","Detoxification",true,600,"Cell Membrane",72.0,1.3,40,"Healthy",89.0,"DNA","Hepatic Lab","Japan","Liver Study","SMP006",4.6);
        c6.displayDetails();

        Cell c7 = new Cell(7,"Plant Cell","Plant",40.0,"Rectangular","Photosynthesis",true,300,"Cell Wall",85.0,2.0,15,"Healthy",91.0,"Chloroplast DNA","Botany Lab","Brazil","Plant Biology","SMP007",4.5);
        c7.displayDetails();

        Cell c8 = new Cell(8,"Bacterial Cell","Bacteria",2.0,"Rod","Reproduction",false,50,"Peptidoglycan",60.0,3.5,5,"Active",70.0,"Circular DNA","Microbiology Lab","France","Bacteria Study","SMP008",4.1);
        c8.displayDetails();

        Cell c9 = new Cell(9,"Stem Cell","Human",15.0,"Round","Regeneration",true,400,"Plasma Membrane",78.0,1.8,12,"Healthy",95.0,"DNA","Stem Lab","Sweden","Stem Research","SMP009",4.9);
        c9.displayDetails();

        Cell c10 = new Cell(10,"Fat Cell","Human",80.0,"Round","Energy Storage",true,150,"Lipid Membrane",90.0,0.5,60,"Healthy",75.0,"DNA","Metabolic Lab","Australia","Metabolism Study","SMP010",4.2);
        c10.displayDetails();

    }
}