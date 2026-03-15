class BrainExecutor {

    public static void main(String[] args) {

        Brain b1 = new Brain(1,"Human",1.4,1200.0,86000000000L,"Cerebrum","Thinking","Left",25,"Healthy",98.5,750.0,85.0,90.0,120.0,"Balanced","None","Neuro Lab","USA",4.8);
        b1.displayDetails();

        Brain b2 = new Brain(2,"Chimpanzee",0.4,400.0,6000000000L,"Cerebrum","Problem Solving","Right",15,"Healthy",97.0,420.0,70.0,80.0,95.0,"Balanced","None","Primate Lab","UK",4.5);
        b2.displayDetails();

        Brain b3 = new Brain(3,"Dolphin",1.6,1500.0,37000000000L,"Cerebral Cortex","Communication","Left",12,"Healthy",99.1,600.0,78.0,88.0,110.0,"Stable","None","Marine Research","Australia",4.7);
        b3.displayDetails();

        Brain b4 = new Brain(4,"Elephant",5.0,5000.0,257000000000L,"Cerebellum","Memory","Right",30,"Healthy",98.0,900.0,90.0,85.0,100.0,"Stable","None","Wildlife Lab","India",4.6);
        b4.displayDetails();

        Brain b5 = new Brain(5,"Dog",0.07,70.0,2250000000L,"Cerebrum","Learning","Left",6,"Healthy",96.5,150.0,60.0,75.0,80.0,"Balanced","None","Veterinary Lab","USA",4.3);
        b5.displayDetails();

        Brain b6 = new Brain(6,"Cat",0.03,30.0,300000000L,"Cerebrum","Reflex","Right",4,"Healthy",97.8,120.0,55.0,70.0,75.0,"Stable","None","Vet Research","Canada",4.2);
        b6.displayDetails();

        Brain b7 = new Brain(7,"Mouse",0.0004,0.4,75000000L,"Hippocampus","Navigation","Left",2,"Healthy",95.0,20.0,40.0,60.0,65.0,"Balanced","None","Bio Lab","Germany",4.0);
        b7.displayDetails();

        Brain b8 = new Brain(8,"Octopus",0.05,50.0,500000000L,"Optic Lobe","Vision","Right",3,"Healthy",97.2,200.0,65.0,82.0,92.0,"Stable","None","Marine Lab","Japan",4.4);
        b8.displayDetails();

        Brain b9 = new Brain(9,"Parrot",0.02,20.0,250000000L,"Cortex","Speech","Left",5,"Healthy",96.9,90.0,58.0,77.0,83.0,"Balanced","None","Avian Research","Brazil",4.1);
        b9.displayDetails();

        Brain b10 = new Brain(10,"Crow",0.015,15.0,200000000L,"Cortex","Problem Solving","Right",4,"Healthy",96.7,85.0,60.0,80.0,88.0,"Stable","None","Bird Lab","Sweden",4.3);
        b10.displayDetails();

    }
}