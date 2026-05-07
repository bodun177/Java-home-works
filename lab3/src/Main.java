import java.util.ArrayList;

class Main {
    public static void main(String[] args) {


        ArrayList<Film> flms = new ArrayList<>();


        Film flm1 = new Film("Iron Man", 1999, "Marvel","Kevin Faje");
        Film flm2 = new Film("Avatar", 2009, "20th Century Fox", "James Cameron");
        Film flm3  = new Film();
        Film flm4 = new Film();



        flms.add(flm1);
        flms.add(flm2);
        flms.add(flm3);
        flms.add(flm4);


        for (int i = 0; i < flms.size(); i++) {
            flms.get(i).Show();
        }
    }
}