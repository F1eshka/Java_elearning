package elearning;

public class BusinessCourse extends Course {
    String category;

    public BusinessCourse(String title, String instructor, int totalLessons, double price, String category) {
        super(title, instructor, totalLessons, price);
        this.category = category;
    }

    @Override
    public void learn() {
        System.out.println("Вивчаємо стратегії: " + category);
    }

    @Override
    public String getLevel() {
        return "Середній";
    }
}