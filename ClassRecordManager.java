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

        if ((firstGrade < 0 || firstGrade > 100)
                || (secondGrade < 0 || secondGrade > 100)
                || (thirdGrade < 0 || thirdGrade > 100)) {
            System.out.println("Invalid grade entry");

        } else {
            System.out.print("Grade 1: ");
            if (firstGrade >= PASSING_GRADE) {
                System.out.println("Passed");
            } else {
                System.out.println("Failed");
            }

            System.out.print("Grade 2: ");
            if (secondGrade >= PASSING_GRADE) {
                System.out.println("Passed");
            } else {
                System.out.println("Failed");
            }

            System.out.print("Grade 3: ");
            if (thirdGrade >= PASSING_GRADE) {
                System.out.println("Passed");
            } else {
                System.out.println("Failed");
            }

            boolean hasFailingGrade = (firstGrade < PASSING_GRADE)
                    || (secondGrade < PASSING_GRADE)
                    || (thirdGrade < PASSING_GRADE);

            if (hasFailingGrade) {
                System.out.println("Has a failing grade");
            } else {
                System.out.println("No failing grades");
            }
        }
    }
}
