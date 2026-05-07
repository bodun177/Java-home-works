import java.util.Objects;

public class Fantacy extends Film {
    private String magicWorld;

    public Fantacy(int id, String title, int year, String studio, String director, Genre genre, String magicWorld) {
        super(id, title, year, studio, director, genre);
        this.magicWorld = magicWorld;
    }

    @Override
    public int calculateRating() {
        return 9; // умовно
    }

    @Override
    public void printInfo() {
        System.out.println("This is a fantasy film set in " + magicWorld);
    }

    @Override
    public String toString() {
        return "Fantacy{" + super.toString() +
                ", magicWorld='" + magicWorld + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Fantacy fantacy)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(magicWorld, fantacy.magicWorld);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), magicWorld);
    }
}
