/*
 * The class Film
 * */


public class Film {
    private static int counter = 0; // static counter for all films
    private int id; // unique id for each film

    private String title;
    private int year;
    private String studio;
    private String director;

    // constructor with parameters
    public Film(String title, int year, String studio, String director) {
        try {

            if (year <= 2000) { // check year
                throw new IllegalArgumentException("Your film is too old!");
            }

            id = ++counter; // assign unique id
            this.title = title;
            this.year = year;
            this.studio = studio;
            this.director = director;
        }
        catch (Exception e) {

            System.out.println("Film is too old!");

        }
    }


    public Film() {
        id = 0; // default id
        title = "Unknown";
        year = 0;
        studio = "Unknown";
        director = "Unknown";
    }

    // getters and setters
    public String getTitle() { return title; } // get title
    public void setTitle(String title) { this.title = title; } // set title

    public int getYear() { return year; } // get year
    public void setYear(int year) { this.year = year; } // set year

    public String getStudio() { return studio; } // get studio
    public void setStudio(String studio) { this.studio = studio; } // set studio

    public String getDirector() { return director; } // get director
    public void setDirector(String director) { this.director = director; } // set director

    public int getId() { return id; } // get id



    // method to show film info
    public void Show() {
        System.out.println("Film Details:");

        System.out.println("    Obj num: " + id);
        System.out.println("    Year: " + year);
        System.out.println("    Title: " + title);
        System.out.println("    Studio: " + studio);
        System.out.println("    Director: " + director);
    }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", studio='" + studio + '\'' +
                ", director='" + director + '\'' +
                '}';
    }

}


