import java.util.Objects;

public class Action extends Film {
    private int explosions;

    public Action(int id, String title, int year, String studio, String director, Genre genre, int explosions) {
        super(id, title, year, studio, director, genre);
        this.explosions = explosions;
    }

    @Override
    public int calculateRating() {
        return explosions > 5 ? 8 : 6;
    }

    @Override
    public void printInfo() {
        System.out.println("This is an action film with " + explosions + " explosions!");
    }

    @Override
    public String toString() {
        return "Action{" + super.toString() +
                ", explosions=" + explosions +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Action action)) return false;
        if (!super.equals(o)) return false;
        return explosions == action.explosions;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), explosions);
    }
}
