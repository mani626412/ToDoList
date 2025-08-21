import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ToDOLists toDOLists = new ToDOLists();
        int choice;

        do{
            System.out.println("/n---ToDOList Menu-----");
            System.out.println("1. Add the Task");
            System.out.println("2. View Task");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Remove Task");
            System.out.println("Exit");
            System.out.println("Enter Your Choice!");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter task description");
                    String desc = scan.nextLine();
                    toDOLists.addTask(desc);
                    break;
                case 2:
                    toDOLists.showTask();
                    break;
                case 3:
                    System.out.println("Enter the Task number mark as completed: ");
                    int completeIndex = scan.nextInt() -1;
                    toDOLists.markTaskCompleted(completeIndex);
                    break;
                case 4:
                    System.out.println("Enter the task number to remove:");
                    int removeIndex = scan.nextInt()-1;
                    toDOLists.removeTask(removeIndex);
                    break;
                case 5:
                    System.out.println("Existing program");
                    break;
                default:
                    System.out.println("Invalid choice!");

            }


        }while (choice != 5);
        scan.close();
    }
}