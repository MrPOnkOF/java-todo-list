import java.util.Scanner;
//Идея, автоматическое присвоение номеров для методов,
// заранее только задавать в каждом методе название метода,
// но чтобы нумеровка была автоматической

public class ToDoBar {
    private final Scanner scan;
    public ToDoBar(Scanner scan){
        this.scan = scan;
    }

    public void start(ToDoList todoList, ToDoConsole console,
                      TaskManagementMenu taskManagementMenu){
        String options = "===============================" +
                "\n1 - show tasks " +
                "\n2 - show completed tasks " +
                "\n3 - task management menu" +
                "\n4 - add new task" +
                "\n5 - mark task as completed" +
                "\n6 - find task" +
                "\n9 - hide Menu" +
                "\n0 - exit";

    boolean showBar = true;
    while(true){
        if(showBar) {
            System.out.println(options);
        }else{
            System.out.println("Type 99 to show menu");
        }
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
                todoList.printTasks();
                break;
            case 2:
                todoList.showCompletedTasks();
                break;
            case 3:
                taskManagementMenu.showMenu(todoList);
                break;
            case 4:
                console.newTasks(todoList);
                break;
            case 5:
                console.askToCompleteTask(todoList);
                break;
            case 6:
                console.askToFoundTask(todoList);
                break;
            case 9:
                showBar = false;
                break;
            case 99:
                showBar = true;
                break;
            default:
                System.out.println("Invalid choice.");

            }
        }
    }
}
