package elearning;

public class ProgrammingCourse extends Course {
    String programmingLanguage;

    public ProgrammingCourse(String title, String instructor, int totalLessons, double price,
            String programmingLanguage) {
        super(title, instructor, totalLessons, price);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void learn() {
        System.out.println("Пишемо код на " + programmingLanguage);
    }

    @Override
    public String getLevel() {
        if (programmingLanguage.equals("Java")) {
            return "Середній";
        } else {
            return "Початковий";
        }
    }
}