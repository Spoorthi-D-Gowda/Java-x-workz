class Crop {

    Farmer farmer;

    public void setDetails(Farmer farmer) {
        this.farmer = farmer;
    }

    public void getDetails() {
        System.out.println("id: " + farmer.id);
        System.out.println("name: " + farmer.name);
        System.out.println("landArea: " + farmer.landArea);
        System.out.println("cropType: " + farmer.cropType);
        System.out.println("income: " + farmer.income);
        System.out.println("----------------------");
    }

    Crop(Farmer farmer) { this.farmer = farmer; }

    Crop() {}
}
