
class Google {

    int companyId;
    String companyName;
    String founder;
    int foundedYear;
    String headquarters;
    String ceo;
    String employees;
    String revenue;
    String searchEngine;
    String cloudService;
    String emailService;
    String videoPlatform;
    String mainProduct;
    String parentCompany;
    String country;
    String offices;
    String marketValue;
    int mainLanguage;
    String aiResearch;
    String popularService;

    public Google(int companyId, String companyName, String founder, int foundedYear, String headquarters, String ceo, String employees, String revenue, String searchEngine, String cloudService, String emailService, String videoPlatform, String mainProduct, String parentCompany, String country, String offices, String marketValue, int mainLanguage, String aiResearch, String popularService) {
        this.companyId=companyId;
        this.companyName=companyName;
        this.founder=founder;
        this.foundedYear=foundedYear;
        this.headquarters=headquarters;
        this.ceo=ceo;
        this.employees=employees;
        this.revenue=revenue;
        this.searchEngine=searchEngine;
        this.cloudService=cloudService;
        this.emailService=emailService;
        this.videoPlatform=videoPlatform;
        this.mainProduct=mainProduct;
        this.parentCompany=parentCompany;
        this.country=country;
        this.offices=offices;
        this.marketValue=marketValue;
        this.mainLanguage=mainLanguage;
        this.aiResearch=aiResearch;
        this.popularService=popularService;
    }

    public void displayDetails() {
        System.out.println("companyId: "+this.companyId);
        System.out.println("companyName: "+this.companyName);
        System.out.println("founder: "+this.founder);
        System.out.println("foundedYear: "+this.foundedYear);
        System.out.println("headquarters: "+this.headquarters);
        System.out.println("ceo: "+this.ceo);
        System.out.println("employees: "+this.employees);
        System.out.println("revenue: "+this.revenue);
        System.out.println("searchEngine: "+this.searchEngine);
        System.out.println("cloudService: "+this.cloudService);
        System.out.println("emailService: "+this.emailService);
        System.out.println("videoPlatform: "+this.videoPlatform);
        System.out.println("mainProduct: "+this.mainProduct);
        System.out.println("parentCompany: "+this.parentCompany);
        System.out.println("country: "+this.country);
        System.out.println("offices: "+this.offices);
        System.out.println("marketValue: "+this.marketValue);
        System.out.println("mainLanguage: "+this.mainLanguage);
        System.out.println("aiResearch: "+this.aiResearch);
        System.out.println("popularService: "+this.popularService);
    }
}
