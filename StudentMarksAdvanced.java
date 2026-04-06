import java.util.Scanner;

public class StudentMarksAdvanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        int[] marks = new int[5];
        int choice;
        boolean isEntered = false;

        do {
            System.out.println("\n===== Advanced Student System =====");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Display Students");
            System.out.println("3. Total & Average");
            System.out.println("4. Highest (Topper)");
            System.out.println("5. Search Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Pass/Fail Count");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    for (int i = 0; i < 5; i++) {
                        System.out.print("Enter name of student " + (i + 1) + ": ");
                        names[i] = sc.nextLine();

                        System.out.print("Enter marks: ");
                        marks[i] = sc.nextInt();
                        sc.nextLine();
                    }
                    isEntered = true;
                    break;

                case 2:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        for (int i = 0; i < 5; i++) {
                            System.out.println(names[i] + " - " + marks[i] + " (" + getGrade(marks[i]) + ")");
                        }
                    }
                    break;

                case 3:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        int total = 0;
                        for (int m : marks) total += m;
                        double avg = total / 5.0;

                        System.out.println("Total = " + total);
                        System.out.println("Average = " + avg);
                    }
                    break;

                case 4:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        int max = marks[0];
                        int index = 0;

                        for (int i = 1; i < 5; i++) {
                            if (marks[i] > max) {
                                max = marks[i];
                                index = i;
                            }
                        }

                        System.out.println("Topper: " + names[index] + " (" + max + ")");
                    }
                    break;

                case 5:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        System.out.print("Enter name to search: ");
                        String search = sc.nextLine();
                        boolean found = false;

                        for (int i = 0; i < 5; i++) {
                            if (names[i].equalsIgnoreCase(search)) {
                                System.out.println("Found: " + names[i] + " - " + marks[i] +
                                        " Grade: " + getGrade(marks[i]));
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println("Student not found!");
                        }
                    }
                    break;

                case 6:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        // Bubble Sort
                        for (int i = 0; i < 4; i++) {
                            for (int j = 0; j < 4 - i; j++) {
                                if (marks[j] < marks[j + 1]) {
                                    // swap marks
                                    int temp = marks[j];
                                    marks[j] = marks[j + 1];
                                    marks[j + 1] = temp;

                                    // swap names
                                    String t = names[j];
                                    names[j] = names[j + 1];
                                    names[j + 1] = t;
                                }
                            }
                        }

                        System.out.println("Sorted by Marks (Descending)");
                    }
                    break;

                case 7:
                    if (!isEntered) {
                        System.out.println("Enter data first!");
                    } else {
                        int pass = 0, fail = 0;

                        for (int m : marks) {
                            if (m >= 50) pass++;
                            else fail++;
                        }

                        System.out.println("Pass: " + pass);
                        System.out.println("Fail: " + fail);
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }

    // Grade function (makes your code cleaner 👍)
    static String getGrade(int mark) {
        if (mark >= 90) return "A";
        else if (mark >= 75) return "B";
        else if (mark >= 50) return "C";
        else return "Fail";
    }
}