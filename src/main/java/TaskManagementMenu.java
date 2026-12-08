import java.util.Scanner;

public class TaskManagementMenu {

    private final Scanner scan;

    public TaskManagementMenu(Scanner scan){
        this.scan = scan;
    }

    private int readInt(){
        while(true){
            try{
                return Integer.parseInt(scan.nextLine());
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid number");
            }
        }
    }

    public void askToSwitchTask(ToDoList todoList) {
        System.out.println("Which task status would you like to switch?");
        int taskNumber = readInt();
        todoList.switchCompletedTask(taskNumber);
    }

    public void askToChangeTheNameById(ToDoList todoList){
        System.out.print("\nWhich task name would you like to change?" +
                "\nWrite the number of the task: ");
        int inputTaskNumber = readInt();
        while(true) {
            try {
                System.out.println("Write new name of the task: ");
                String inputTaskName = scan.nextLine();
                todoList.changeName(inputTaskNumber, inputTaskName);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void askToChangePriorityById(ToDoList todoList){
        System.out.print("\nWhich task priority would you like to change?" +
                "\nWrite the number of the task: ");
        int inputTaskNumber = readInt();
        while(true) {
            try {
                System.out.println("Write new priority of the task: ");
                String inputTaskPriority = scan.nextLine();
                Priority newPriority = Priority.valueOf(inputTaskPriority.trim().toUpperCase());
                boolean changed = todoList.changePriority(inputTaskNumber, newPriority);
                if (changed) {
                    break;
                } else{
                    return;
                }
            }catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    // ============= REMOVING TASKS =============

    public void askToRemoveTaskById(ToDoList todoList) {
        System.out.println("Which task would you like to remove?");
        int inputTaskNumber = readInt();
        todoList.removeTask(inputTaskNumber);
    }

    public void askToRemoveTaskByName(ToDoList todoList){
        try {
            System.out.println("Which task would you like to remove?");
            String inputTaskName = scan.nextLine();
            todoList.removeTaskByName(inputTaskName);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    public void askToRemoveAllCompletedTasks(ToDoList todoList){
        todoList.removeAllCompletedTasks();
    }

    public void askToRemoveAllTasks(ToDoList todoList){
        todoList.removeAllTasks();
    }

    public void askToRemoveTask(ToDoList toDoList) {
        String options = ("========== CHOOSE OPTION ==========\n" +
                "\n1. Remove Task By ID" +
                "\n2. Remove Task By Name" +
                "\n3. Remove All Completed Tasks" +
                "\n4. Remove All Tasks" +
                "\n0. Back");
        while (true) {
            System.out.println(options);
            final int userChoice;
            try {
                String userInput = scan.nextLine();
                userChoice = Integer.parseInt(userInput);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
                continue;
            }

            switch (userChoice) {
                case 0:
                    return;
                case 1:
                    askToRemoveTaskById(toDoList);
                    break;
                case 2:
                    askToRemoveTaskByName(toDoList);
                    break;
                case 3:
                    askToRemoveAllCompletedTasks(toDoList);
                    break;
                case 4:
                    askToRemoveAllTasks(toDoList);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ============= END OF REMOVING TASKS =============



    public void showMenu(ToDoList todoList){
        String taskManagement = "========== TASK MANAGEMENT ==========\n" +
                "1. Switch task status\n" +
                "2. Change task name\n" +
                "3. Change task priority\n" +
                "4. Remove task\n" +
                "0. Back \n"
                ;
        while(true){
            System.out.println(taskManagement);
            final int userChoice;
            try{
                String userInput = scan.nextLine();
                userChoice = Integer.parseInt(userInput);
            }catch(NumberFormatException e){
                System.out.println("Please enter a valid number");
                continue;
            }


            switch (userChoice) {
                case 0:
                    return;
                case 1:
                    askToSwitchTask(todoList);
                    break;
                case 2:
                    askToChangeTheNameById(todoList);
                    break;
                case 3:
                    askToChangePriorityById(todoList);
                    break;
                case 4:
                    askToRemoveTask(todoList);
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }


}