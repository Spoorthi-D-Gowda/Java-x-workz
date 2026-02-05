class Hotstar {
    public static void main(String[] args) {

        // English Movies (20)
        String[] englishMovies = {
            "Avengers","Inception","Titanic","Avatar","Interstellar",
            "Joker","Batman","Superman","Spiderman","Ironman",
            "Thor","Hulk","Doctor Strange","Deadpool","Logan",
            "Matrix","Gladiator","Rocky","Skyfall","Tenet"
        };

        // Hindi Movies (20)
        String[] delhiMovies = {
            "Dangal","PK","3 Idiots","Lagaan","Sholay",
            "Krrish","Sultan","Chak De India","War","Raees",
            "Ghajini","Don","Barfi","Andhadhun","Drishyam",
            "Bajrangi Bhaijaan","Padmaavat","Dilwale","Kabir Singh","Tanu Weds Manu"
        };

        // Tamil Movies (20)
        String[] tamilNaduMovies = {
            "Vikram","Master","Leo","Kaithi","Jailer",
            "Bigil","Theri","Mersal","Sarkar","Ghajini",
            "Thuppakki","Kaththi","24","Beast","Valimai",
            "Petta","Asuran","Jai Bhim","Soorarai Pottru","Visaranai"
        };

        // Telugu Movies (20)
        String[] andhraPradeshMovies = {
            "RRR","Baahubali","Pushpa","Magadheera","Eega",
            "Jersey","Srimanthudu","Rangasthalam","Athadu","Pokiri",
            "Gabbar Singh","Julayi","Kick","Leader","Temper",
            "Ala Vaikunta","Sye","Khaidi","Attarintiki Daredi","Arya"
        };

        // Kannada Movies (20)
        String[] karnatakaMovies = {
            "KGF","KGF 2","Kantara","Ugramm","Tagaru",
            "RangiTaranga","Lucia","Bell Bottom","Charlie 777","Roberrt",
            "Rajakumara","Yuvarathnaa","Mungaru Male","Milana","Gaalipata",
            "Raaj","Anjaniputra","Kotigobba","Avane Srimannarayana","Birbal"
        };

        System.out.println("Karnataka Movies:");
        for (String movies : karnatakaMovies) {
            System.out.println(movies);
        }

        System.out.println("\nAndhra Pradesh Movies:");
        for (String movies : andhraPradeshMovies) {
            System.out.println(movies);
        }

        System.out.println("\nTamil Nadu Movies:");
        for (String movies : tamilNaduMovies) {
            System.out.println(movies);
        }

        System.out.println("\nDelhi (Hindi) Movies:");
        for (String movies : delhiMovies) {
            System.out.println(movies);
        }

        System.out.println("\nEnglish Movies:");
        for (String movies : englishMovies) {
            System.out.println(movies);
        }
    }
}
