class ProgrammingLanguage {

    int programminglanguageId;
    String name;
    String category;
    String location;
    Syntax syntax;

    ProgrammingLanguage(int programminglanguageId, String name, String category, String location, Syntax syntax) {
        this.programminglanguageId = programminglanguageId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.syntax = syntax;
    }

    void getProgrammingLanguageDetails() {
        System.out.println("programminglanguageId: " + programminglanguageId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Syntax Details ----");
        syntax.getSyntaxDetails();
    }
}
