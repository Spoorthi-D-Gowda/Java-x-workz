class Cricket{

String player;
String team;
int runs;
int wickets;
int matches;
int sixes;
int fours;
int catches;
int stumpings;
int strikeRate;
int average;
int age;
int jerseyNo;
String role;
String country;
int centuries;
int halfCenturies;
int economy;
int ranking;
String format;

Cricket(){
System.out.println("Default Cricket constructor");
}

Cricket(String player,String team,int runs,int wickets,int matches,int sixes,int fours,int catches,int stumpings,int strikeRate,int average,int age,int jerseyNo,String role,String country,int centuries,int halfCenturies,int economy,int ranking,String format){

this.player=player;
this.team=team;
this.runs=runs;
this.wickets=wickets;
this.matches=matches;
this.sixes=sixes;
this.fours=fours;
this.catches=catches;
this.stumpings=stumpings;
this.strikeRate=strikeRate;
this.average=average;
this.age=age;
this.jerseyNo=jerseyNo;
this.role=role;
this.country=country;
this.centuries=centuries;
this.halfCenturies=halfCenturies;
this.economy=economy;
this.ranking=ranking;
this.format=format;

}

}