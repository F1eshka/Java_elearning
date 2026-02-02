package elearning;

public class Student implements CourseProgressListener {
    String name;
    String email;
    int completedCourses = 0;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void onEnrollmentSuccess(String courseName, String studentName) {
        System.out.println("\n✉️  [Email для " + name + " (" + email + ")]");
        System.out.println("🎉 Ви успішно записались на курс: \"" + courseName + "\"");
    }

    @Override
    public void onLessonCompleted(String courseName, int lessonNumber, int totalLessons) {
        int percent = (int) ((double) lessonNumber / totalLessons * 100);
        System.out.println("\n✉️  [Email для " + name + " (" + email + ")]");
        System.out
                .println("✅ Урок " + lessonNumber + " з " + totalLessons + " курсу \"" + courseName + "\" завершено!");
        System.out.println("📊 Прогрес: " + percent + "%");
    }

    @Override
    public void onCourseCompleted(String courseName, String certificate) {
        completedCourses++;
        System.out.println("\n✉️  [Email для " + name + " (" + email + ")]");
        System.out.println("🎓 Вітаємо! Ви завершили курс \"" + courseName + "\"!");
        System.out.println("📜 Ваш сертифікат: " + certificate);
    }

    @Override
    public void onQuizFailed(String courseName, int score, int passingScore) {
        System.out.println("\n✉️  [Email для " + name + " (" + email + ")]");
        System.out.println("❌ Тест провалено. Ваш бал: " + score + ". Потрібно: " + passingScore);
    }
}