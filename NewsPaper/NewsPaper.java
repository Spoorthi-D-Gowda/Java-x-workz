class NewsPaper {

    int newspaperId;
    String name;
    String category;
    String location;
    Article article;

    NewsPaper(int newspaperId, String name, String category, String location, Article article) {
        this.newspaperId = newspaperId;
        this.name = name;
        this.category = category;
        this.location = location;
        this.article = article;
    }

    void getNewsPaperDetails() {
        System.out.println("newspaperId: " + newspaperId);
        System.out.println("name: " + name);
        System.out.println("category: " + category);
        System.out.println("location: " + location);
        System.out.println("---- Article Details ----");
        article.getArticleDetails();
    }
}
