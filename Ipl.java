class Ipl {

    Player player;

    public void setDetails(Player player) {
        this.player = player;
    }

    public void getDetails() {
        System.out.println("id: " + player.id);
        System.out.println("name: " + player.name);
        System.out.println("team: " + player.team);
        System.out.println("runs: " + player.runs);
        System.out.println("strikeRate: " + player.strikeRate);
        System.out.println("----------------------");
    }

    Ipl(Player player) { this.player = player; }

    Ipl() {}
}
