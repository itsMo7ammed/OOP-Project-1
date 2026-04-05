import java.util.Scanner;

public class StudentMarksApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String studentName = "";
        String studentId = "";
        int numberOfCourses = 0;
        int[] marks = null;
        
        boolean hasDetails = false;
        boolean hasMarks = false;
        
        int choice;

        do {
                        System.out.println("\nMenu:");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Enter Marks");
            System.out.println("3. Display Marks Info.");
            System.out.println("4. Display Student Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("\nEnter Student Name: ");
                    String rawName = input.nextLine().trim();
                    studentName = convertToTitleCase(rawName); 

                    while (true) {
                        System.out.print("Enter ID Number: ");
                        studentId = input.nextLine().trim();
                        if (studentId.matches("4\\d{8}")) {
                            break; 
                        } else {
                            System.out.println("Invalid ID! KKU ID must start with 4 and be exactly 9 digits.");
                        }
                    }

                    while (true) {
                        System.out.print("How many courses last semester? ");
                        numberOfCourses = input.nextInt();
                        if (numberOfCourses > 0 && numberOfCourses <= 5) {
                            break; 
                        } else {
                            System.out.println("Invalid number! Maximum number of courses should not exceed 5.");
                        }
                    }

                    marks = new int[numberOfCourses]; 
                    hasDetails = true;
                    hasMarks = false; 
                    break;

                case 2:
                  
                    if (!hasDetails) {
                        System.out.println("\nPlease enter student details first (Option 1).");
                        break;
                    }
                    
                    System.out.println("\nEnter Marks for " + numberOfCourses + " subjects:");
                    for (int i = 0; i < numberOfCourses; i++) {
                        while (true) {
                            int mark = input.nextInt();
                            if (mark >= 0 && mark <= 100) {
                                marks[i] = mark;
                                break;
                            } else {
                                System.out.println("Invalid mark! Mark must be between 0 and 100. Try again:");
                            }
                        }
                    }
                    hasMarks = true;
                    
                    displayMarksInfo(marks, numberOfCourses);
                    break;

                case 3:
                    if (!hasMarks) {
                        System.out.println("\nPlease enter marks first (Option 2).");
                    } else {
                        displayMarksInfo(marks, numberOfCourses);
                    }
                    break;

                case 4:
                    if (!hasDetails) {
                        System.out.println("\nNo student details found. Please choose Option 1.");
                    } else {
                        System.out.println("\nName: " + studentName);
                        System.out.println("KKU ID: " + studentId);
                        if (hasMarks) {
                            displayMarksInfo(marks, numberOfCourses);
                        } else {
                            System.out.println("Marks not entered yet.");
                        }
                    }
                    break;

                case 5:
                                        System.out.println("\nExiting the software...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please enter a number between 1 and 5.");
            }
        } while (choice != 5);

        input.close();
    }

   
    private static String convertToTitleCase(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;
        
        for (char c : text.toCharArray()) {
            if (Character.isSpaceChar(c)) {
                capitalizeNext = true;
                result.append(c);
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }

   
    private static void displayMarksInfo(int[] marks, int numberOfCourses) {
        System.out.println("\nCourse\tMark\tP/F");
        
        int total = 0;
        int max = marks[0];
        int min = marks[0];

        for (int i = 0; i < numberOfCourses; i++) {
            String status = (marks[i] >= 60) ? "Pass" : "Fail";
            System.out.println((i + 1) + "\t" + marks[i] + "\t" + status);
            
            total += marks[i];
            
            if (marks[i] > max) max = marks[i];
            if (marks[i] < min) min = marks[i];
        }

        double average = (double) total / numberOfCourses;
        
        System.out.printf("\nAvg:\t%.1f\n", average);
        System.out.println("Max:\t" + max);
        System.out.println("Min:\t" + min);
    }
}