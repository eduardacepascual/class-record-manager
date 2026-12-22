public class ClassRecordManager {
    public static void main(String[] args) {
        System.out.println("Class Record Manager");
        System.out.println("====================");
        System.out.println("Welcome, Eduard Ace!");
        System.out.println();

        final int PASSING_GRADE = 75;
        String name = "Abby Sanchez";
        double firstGrade = 88.5;
        double secondGrade = 90;
        double thirdGrade = 79.25;

        System.out.println("Name: " + name);
        System.out.println("Grade 1: " + firstGrade);
        System.out.println("Grade 2: " + secondGrade);
        System.out.println("Grade 3: " + thirdGrade);

        System.out.println("Grade 1 point(s) above or below the passing grade: " + (firstGrade - PASSING_GRADE));
        System.out.println("Grade 2 point(s) above or below the passing grade: " + (secondGrade - PASSING_GRADE));
        System.out.println("Grade 3 point(s) above or below the passing grade: " + (thirdGrade - PASSING_GRADE));

        boolean allGradesPassed = (firstGrade >= PASSING_GRADE) && (secondGrade >= PASSING_GRADE) && (thirdGrade >= PASSING_GRADE);
        System.out.println("Did all three grades reach the passing grade: " + allGradesPassed);

        boolean hasFailingGrade = (firstGrade < PASSING_GRADE) || (secondGrade < PASSING_GRADE) || (thirdGrade < PASSING_GRADE);
        System.out.println("Is there at least one grade below the passing grade: " + hasFailingGrade);
    }
}
