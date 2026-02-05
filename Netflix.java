class Netflix {
    public static void main(String[] args) {

        String[] englishMovies = {
            "Stranger Things","Money Heist","Dark","The Witcher","Breaking Bad",
            "Narcos","Ozark","Lucifer","Peaky Blinders","Squid Game",
            "You","The Crown","House of Cards","Vikings","Black Mirror",
            "The Sandman","Wednesday","Elite","Sex Education","Manifest"
        };

        String[] delhiMovies = {   // Hindi
            "Sacred Games","Delhi Crime","Jamtara","Lust Stories","Bulbbul",
            "Gunjan Saxena","Raazi","Badla","Drishyam","Andhadhun",
            "Stree","Article 15","Pink","Talaash","Dangal",
            "Chak De","PK","Barfi","Kahaani","Queen"
        };

        String[] tamilNaduMovies = {
            "96","Vada Chennai","Super Deluxe","Jigarthanda","Pizza",
            "Visaranai","Asuran","Pariyerum Perumal","Karnan","Soodhu Kavvum",
            "Vikram Vedha","Ratsasan","Kaala","Kabali","Aruvi",
            "Maanagaram","Sethupathi","Pisasu","Theeran","Thani Oruvan"
        };

        String[] andhraPradeshMovies = {
            "Arjun Reddy","Geetha Govindam","Dear Comrade","Jersey","Maharshi",
            "Srimanthudu","Pushpa","Bahubali","Rangasthalam","Athadu",
            "Pokiri","Gabbar Singh","Julayi","Temper","Leader",
            "Khaidi","Sye","Tagore","Arya","Magadheera"
        };

        String[] karnatakaMovies = {
            "Kantara","KGF","Ugramm","Lucia","Tagaru",
            "RangiTaranga","Charlie 777","Avane Srimannarayana","Birbal","Bell Bottom",
            "Roberrt","Yuvarathnaa","Mungaru Male","Milana","Gaalipata",
            "Raaj","Anjaniputra","Kotigobba","Rajakumara","Navagraha"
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
