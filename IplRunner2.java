class IplRunner2 {
    public static void main(String[] args) {

        Player obj = new Player();
        obj.id = 401;
        obj.name = "Virat Kohli";
        obj.team = "RCB";
        obj.runs = 7500;
        obj.strikeRate = 130.5;

        Ipl m = new Ipl();
        m.setDetails(obj);

        m.getDetails();
    }
}
