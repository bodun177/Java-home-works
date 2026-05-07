public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private String groupNumber;
    private double averageScore;
    private Grade grades;

    public Student(String lastName, String firstName, int age, String group) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
        this.groupNumber = group;
        this.grades = new Grade();
    }

    public void setGrade(String subject, int score) {
        grades.setGrade(subject, score);
        calculateAverage();
    }

    private void calculateAverage() {
        this.averageScore = grades.getAverage();
    }

    public void showInfo() {
        System.out.println("Студент: " + lastName + " " + firstName);
        System.out.println("Вік: " + age);
        System.out.println("Група: " + groupNumber);
        System.out.println("Оцінки:");
        grades.showGrades();
        System.out.println("Середній бал: " + averageScore);
    }

    public class Grade {
        private int math;
        private int english;
        private int physics;

        public void setGrade(String subject, int score) {
            switch (subject.toLowerCase()) {
                case "math":
                    math = score;
                    break;
                case "physics":
                    physics = score;
                    break;
                case "english":
                    english = score;
                    break;
                default:
                    System.out.println("Невідомий предмет!");
            }
        }

        public double getAverage() {
            return (math + english + physics) / 3.0;
        }

        public void showGrades() {
            System.out.println("  Математика: " + math);
            System.out.println("  Фізика: " + physics);
            System.out.println("  Англійська: " + english);
        }
    }
}
