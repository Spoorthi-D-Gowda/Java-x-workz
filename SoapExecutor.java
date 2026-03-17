class SoapExecutor {
    public static void main(String[] args) {

        // Default (already uses real data)
        Soap obj1 = new Soap();

        Soap obj2 = new Soap(
            "2",
            "Dove Cream Beauty Soap",
            "Dove",
            "60",
            "125g",
            "Mild",
            "White",
            "05-02-2025",
            "05-02-2027",
            "true",
            "Dry Skin",
            "India",
            "4.8",
            "150",
            "Moisturizing Cream, Glycerin",
            "false",
            "Bathing Soap",
            "Unilever",
            "12%",
            "Oval"
        );

        Soap obj3 = new Soap(
            "3",
            "Medimix Ayurvedic Soap",
            "Medimix",
            "50",
            "100g",
            "Herbal",
            "Green",
            "10-03-2025",
            "10-03-2027",
            "true",
            "Oily Skin",
            "India",
            "4.6",
            "180",
            "Neem, Tulsi, Aloe Vera",
            "true",
            "Ayurvedic Soap",
            "Cholayil Pvt Ltd",
            "8%",
            "Rectangle"
        );

        Soap obj4 = new Soap(
            "4",
            "Pears Transparent Soap",
            "Pears",
            "55",
            "125g",
            "Mild",
            "Amber",
            "15-01-2025",
            "15-01-2027",
            "false",
            "Sensitive Skin",
            "India",
            "4.4",
            "120",
            "Glycerin, Natural Oils",
            "false",
            "Glycerin Soap",
            "HUL",
            "6%",
            "Oval"
        );
    }
}