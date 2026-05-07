import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Student st = new Student("Петренко", "Іван", 19, "ІПЗ-22");

        st.setGrade("math", 90);
        st.setGrade("physics", 85);
        st.setGrade("english", 95);

        st.showInfo();

    }


}