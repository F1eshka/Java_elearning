package elearning;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Анна", "anna@example.com");
        Student s2 = new Student("Богдан", "bogdan@example.com");
        Student s3 = new Student("Вікторія", "vicky@example.com");

        Course javaCourse = new ProgrammingCourse("Java для початківців", "Петро Іваненко", 5, 200.0, "Java");
        Course pythonCourse = new ProgrammingCourse("Python Start", "Олена Сидорчук", 10, 150.0, "Python");
        Course designCourse = new DesignCourse("UI/UX Design", "Марія К.", 8, 300.0, "Figma");
        Course businessCourse = new BusinessCourse("Marketing 101", "Джон Доу", 12, 100.0, "Маркетинг");

        Course[] allCourses = { javaCourse, pythonCourse, designCourse, businessCourse };
        Student[] allStudents = { s1, s2, s3 };

        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║     📚 ПЛАТФОРМА ОНЛАЙН-НАВЧАННЯ          ║");
        System.out.println("╚═══════════════════════════════════════════╝");

        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("📝 ЗАПИС НА КУРСИ");
        System.out.println("═══════════════════════════════════════════");

        javaCourse.enroll(s1);
        javaCourse.enroll(s2);
        designCourse.enroll(s3);
        pythonCourse.enroll(s1);

        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("📖 ПРОЦЕС НАВЧАННЯ");
        System.out.println("═══════════════════════════════════════════");

        for (int i = 1; i <= javaCourse.totalLessons; i++) {
            javaCourse.completeLesson(i, s1);
        }

        javaCourse.completeLesson(1, s2);
        javaCourse.completeLesson(2, s2);

        for (int i = 1; i <= designCourse.totalLessons; i++) {
            designCourse.completeLesson(i, s3);
        }

        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("📊 СТАТИСТИКА ПЛАТФОРМИ");
        System.out.println("═══════════════════════════════════════════");

        int totalCompleted = 0;
        for (Student s : allStudents) {
            totalCompleted += s.completedCourses;
        }

        Course mostPopular = allCourses[0];
        for (Course c : allCourses) {
            if (c.studentsEnrolled > mostPopular.studentsEnrolled) {
                mostPopular = c;
            }
        }

        System.out.println("👨‍🎓 Всього студентів: " + allStudents.length);
        System.out.println("📚 Всього курсів: " + allCourses.length);
        System.out.println("✅ Завершених курсів: " + totalCompleted);
        System.out.println(
                "🏆 Найпопулярніший курс: " + mostPopular.title + " (" + mostPopular.studentsEnrolled + " студенти)");
    }
}