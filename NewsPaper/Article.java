class Article {

    int articleId;
    String name;
    String type;
    String origin;
    String brand;

    Article(int articleId, String name, String type, String origin, String brand) {
        this.articleId = articleId;
        this.name = name;
        this.type = type;
        this.origin = origin;
        this.brand = brand;
    }

    void getArticleDetails() {
        System.out.println("articleId: " + articleId);
        System.out.println("name: " + name);
        System.out.println("type: " + type);
        System.out.println("origin: " + origin);
        System.out.println("brand: " + brand);
    }
}
