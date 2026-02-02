package elearning;

public abstract class Course implements Learnable {
    String title;
    String instructor;
    int totalLessons;
    double price;
    int studentsEnrolled = 0;

    public Course(String title, String instructor, int totalLessons, double price) {
        this.title = title;
        this.instructor = instructor;
        this.totalLessons = totalLessons;
        this.price = price;
    }

    public void enroll(Student student) {
        studentsEnrolled++;
        student.onEnrollmentSuccess(title, student.name);
        System.out.println("📖 Викладач: " + instructor);
        System.out.println("⏱️  Тривалість: " + getDuration() + " годин");
        System.out.println("🎯 Рівень: " + getLevel());
    }

    public void completeLesson(int lessonNumber, Student student) {
        if (lessonNumber == totalLessons) {
            String cert = "CERT-" + title.toUpperCase().substring(0, 3) + "-" + System.currentTimeMillis();
            student.onCourseCompleted(title, cert);
        } else {
            student.onLessonCompleted(title, lessonNumber, totalLessons);
        }
    }

    @Override
    public int getDuration() {
        return totalLessons * 2;
    }
}