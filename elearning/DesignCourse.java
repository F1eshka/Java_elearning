package elearning;

public class DesignCourse extends Course {
    String designTool;

    public DesignCourse(String title, String instructor, int totalLessons, double price, String designTool) {
        super(title, instructor, totalLessons, price);
        this.designTool = designTool;
    }

    @Override
    public void learn() {
        System.out.println("Малюємо макет у " + designTool);
    }

    @Override
    public String getLevel() {
        return "Початковий";
    }
}