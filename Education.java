
class Education {

    int educationId;
    String institution;
    String degree;
    String field;
    int durationYears;
    int startYear;
    int endYear;
    String grade;
    String city;
    String country;
    int studentCount;
    int teacherCount;
    double campusSize;
    String mode;
    String accreditation;
    String ranking;
    int language;
    String department;
    String scholarship;
    String rating;

    public Education(int educationId, String institution, String degree, String field, int durationYears, int startYear, int endYear, String grade, String city, String country, int studentCount, int teacherCount, double campusSize, String mode, String accreditation, String ranking, int language, String department, String scholarship, String rating) {
        this.educationId=educationId;
        this.institution=institution;
        this.degree=degree;
        this.field=field;
        this.durationYears=durationYears;
        this.startYear=startYear;
        this.endYear=endYear;
        this.grade=grade;
        this.city=city;
        this.country=country;
        this.studentCount=studentCount;
        this.teacherCount=teacherCount;
        this.campusSize=campusSize;
        this.mode=mode;
        this.accreditation=accreditation;
        this.ranking=ranking;
        this.language=language;
        this.department=department;
        this.scholarship=scholarship;
        this.rating=rating;
    }

    public void displayDetails() {
        System.out.println("educationId: "+this.educationId);
        System.out.println("institution: "+this.institution);
        System.out.println("degree: "+this.degree);
        System.out.println("field: "+this.field);
        System.out.println("durationYears: "+this.durationYears);
        System.out.println("startYear: "+this.startYear);
        System.out.println("endYear: "+this.endYear);
        System.out.println("grade: "+this.grade);
        System.out.println("city: "+this.city);
        System.out.println("country: "+this.country);
        System.out.println("studentCount: "+this.studentCount);
        System.out.println("teacherCount: "+this.teacherCount);
        System.out.println("campusSize: "+this.campusSize);
        System.out.println("mode: "+this.mode);
        System.out.println("accreditation: "+this.accreditation);
        System.out.println("ranking: "+this.ranking);
        System.out.println("language: "+this.language);
        System.out.println("department: "+this.department);
        System.out.println("scholarship: "+this.scholarship);
        System.out.println("rating: "+this.rating);
    }
}
