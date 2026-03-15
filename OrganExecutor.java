class OrganExecutor {

    public static void main(String[] args) {

        Organ o1 = new Organ(1,"Heart","Circulatory System",300.0,"Pumps Blood","Cardiac Cells","Coronary Artery","Autonomic Nerves","Chest","Cone","Medium","Healthy","Human",true,45,"None","Medical Lab","USA","Human",4.9);
        o1.displayDetails();

        Organ o2 = new Organ(2,"Liver","Digestive System",1500.0,"Detoxification","Hepatocytes","Hepatic Artery","Vagus Nerve","Abdomen","Wedge","Large","Healthy","Human",true,40,"Fatty Liver","Research Center","UK","Human",4.6);
        o2.displayDetails();

        Organ o3 = new Organ(3,"Kidney","Urinary System",160.0,"Filter Blood","Nephron Cells","Renal Artery","Renal Nerve","Lower Back","Bean","Small","Healthy","Human",true,38,"None","Health Institute","India","Human",4.5);
        o3.displayDetails();

        Organ o4 = new Organ(4,"Lungs","Respiratory System",1000.0,"Gas Exchange","Alveolar Cells","Pulmonary Artery","Phrenic Nerve","Chest","Spongy","Large","Healthy","Human",true,35,"Asthma","Pulmonary Lab","Canada","Human",4.4);
        o4.displayDetails();

        Organ o5 = new Organ(5,"Brain","Nervous System",1400.0,"Control Body","Neurons","Carotid Artery","Cranial Nerves","Head","Oval","Medium","Healthy","Human",false,50,"None","Neuro Lab","Germany","Human",4.8);
        o5.displayDetails();

        Organ o6 = new Organ(6,"Stomach","Digestive System",200.0,"Digest Food","Epithelial Cells","Gastric Artery","Vagus Nerve","Abdomen","J-Shaped","Medium","Healthy","Human",true,32,"Ulcer","Digestive Lab","Japan","Human",4.2);
        o6.displayDetails();

        Organ o7 = new Organ(7,"Pancreas","Digestive System",90.0,"Produce Enzymes","Acinar Cells","Pancreatic Artery","Autonomic Nerves","Abdomen","Leaf","Small","Healthy","Human",true,41,"Pancreatitis","Medical Center","Australia","Human",4.3);
        o7.displayDetails();

        Organ o8 = new Organ(8,"Spleen","Lymphatic System",150.0,"Filter Blood","Lymphocytes","Splenic Artery","Splenic Nerve","Upper Abdomen","Oval","Small","Healthy","Human",true,36,"None","Health Research","France","Human",4.1);
        o8.displayDetails();

        Organ o9 = new Organ(9,"Intestine","Digestive System",1200.0,"Absorb Nutrients","Enterocytes","Mesenteric Artery","Enteric Nerves","Abdomen","Long Tube","Large","Healthy","Human",true,33,"IBS","Medical Research","Italy","Human",4.0);
        o9.displayDetails();

        Organ o10 = new Organ(10,"Skin","Integumentary System",3500.0,"Protect Body","Keratinocytes","Dermal Vessels","Sensory Nerves","Whole Body","Flat","Large","Healthy","Human",false,28,"None","Dermatology Lab","Spain","Human",4.4);
        o10.displayDetails();

    }
}