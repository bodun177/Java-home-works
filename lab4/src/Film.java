import java.util.Objects;

public abstract class Film implements IRatable, Cloneable, Comparable<Film> {
    private int id;
    private String title;
    private int year;
    private String studio;
    private String director;
    private Genre genre;

    public Film(int id, String title, int year, String studio, String director, Genre genre) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.studio = studio;
        this.director = director;
        this.genre = genre;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getStudio() { return studio; }
    public String getDirector() { return director; }
    public Genre getGenre() { return genre; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setYear(int year) { this.year = year; }
    public void setStudio(String studio) { this.studio = studio; }
    public void setDirector(String director) { this.director = director; }
    public void setGenre(Genre genre) { this.genre = genre; }

    public abstract void printInfo();

    public void print() {
        System.out.println("Film base class");
    }

    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", studio='" + studio + '\'' +
                ", director='" + director + '\'' +
                ", genre=" + genre +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return id == film.id &&
                year == film.year &&
                Objects.equals(title, film.title) &&
                Objects.equals(studio, film.studio) &&
                Objects.equals(director, film.director) &&
                genre == film.genre;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, year, studio, director, genre);
    }

    @Override
    public int compareTo(Film o) {
        return Integer.compare(this.year, o.year);
    }

    @Override
    public Film clone() {
        try {
            return (Film) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
