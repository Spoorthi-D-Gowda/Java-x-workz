class ArchitectExecutor {

    public static void main(String[] args) {
        Architect obj = new Architect();
        obj.addDesign("Modern");
        obj.addDesign("Contemporary");
        obj.addDesign("Minimalist");
        obj.addDesign("Industrial");
        obj.addDesign("Traditional");
        obj.addDesign("Scandinavian");
        obj.addDesign("Bohemian");
        obj.addDesign("Rustic");
        obj.addDesign("Art Deco");
        obj.addDesign("Mid Century");
        obj.addDesign("Transitional");

        obj.getDesigns();
    }
}
