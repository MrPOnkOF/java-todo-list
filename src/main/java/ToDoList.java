import java.util.ArrayList;


public class ToDoList {
    private ArrayList<Task> tasks =  new ArrayList<>();


    public void addDefaultTasks() {
        addTask("Learn some Java", Priority.HIGH);
        addTask("Prepare for a test", Priority.HIGH);
    }


    public void addTask(String name, Priority priority) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Task name cannot be empty");
        }
        Task newTask = new Task(name, priority);
        tasks.add(newTask);
    }


    public void printTasks() {
        for (int i = 0; i < tasks.size(); i++) {
            Task currentTask = tasks.get(i);
            String status = currentTask.isCompleted() ? " -- Status: Completed: " : " -- Status: Not completed";
            int taskIndex = i + 1;
            System.out.println(taskIndex + ". " + currentTask.getName()
                    + status + " -- Priority: " + currentTask.getPriority());
        }

    }

    public Task getTask(int TaskNumber){
        return tasks.get(TaskNumber - 1);
    }

    public int getTaskCount(){
        return tasks.size();
    }

    public void clearTasks(){
        tasks.clear();
    }

    // COMPLETION OF TASKS

    public void completedTask(int taskNumber) {
        int index = taskNumber - 1;
        if (index >= 0 && index < tasks.size()) {
            Task currentTask = tasks.get(index);
            currentTask.setCompleted(true);
            System.out.println(currentTask.getName() + " is now completed.");
        } else {
            System.out.println("This number is not in the list");
        }

    }
    public boolean switchCompletedTask(int taskNumber) {
        int index = taskNumber - 1;
        if (index >= 0 && index < tasks.size()) {
            Task currentTask = tasks.get(index);
            currentTask.setCompleted(!currentTask.isCompleted());
            if (currentTask.isCompleted()){
                System.out.println(currentTask.getName() + " Is now completed.");
                return true;
            }
            else{
                System.out.println(currentTask.getName() + " Is now uncompleted.");
                return true;
            }
        }return  false;
    }
    public void showCompletedTasks() {
        int completedTaskCount = 0;
        for (int index = 0; index < tasks.size(); index++) {
            Task currentTask = tasks.get(index);
            if (currentTask.isCompleted()) {
                completedTaskCount++;
                String status = " -- Status: Completed ";
                String priority = " -- Priority: " + currentTask.getPriority();
                int taskIndex = index + 1;
                System.out.println(taskIndex + ". " + currentTask.getName() + status
                        + priority);
            }
        }
        if  (completedTaskCount > 0) {
            System.out.println("Total tasks completed: " + completedTaskCount);
        }
        else{
            System.out.println("No completed tasks in the list yet.");
        }
    }

    public boolean changeName(int taskNumber, String newName){
        int index = taskNumber - 1;
            if (index >= 0 && index < tasks.size()) {
                Task currentTask = tasks.get(index);
                    String oldName = currentTask.getName();
                    currentTask.setName(newName);
                    System.out.println(oldName + " is now changed on:  " + currentTask.getName());
                return true;
            } else {
                System.out.println("This number is not in the list");
        }return false;
    }
    public boolean changePriority(int taskNumber, Priority newPriority){
        int index = taskNumber - 1;
        if (index >= 0 && index < tasks.size()) {
            Task currentTask = tasks.get(index);
            String oldPriority = currentTask.getPriority().toString();
            currentTask.setPriority(newPriority);
                System.out.println(oldPriority + " is now changed on:  " + currentTask.getPriority());
                return true;

        } else {
            System.out.println("This number is not in the list");
        }return false;
    }

    public void removeTask(int taskNumber) {
        int index = taskNumber - 1;
        if (index >= 0 && index < tasks.size()) {
            Task currentTask = tasks.get(index);
            String name = currentTask.getName();
            tasks.remove(index);
            System.out.println(name + " is now removed.");
        }else{
            System.out.println("This number is not in the list");
        }
    }
    public int removeAllCompletedTasks(){
        int i = 0;
        for (int index = 0; index < tasks.size(); index++) {
            if (tasks.get(index).isCompleted()){
                tasks.remove(index);
                index -= 1;
                i++;
            }
        }
        System.out.println("Tasks removed in total: " + i);
        return i;
    }
    public int removeAllTasks(){
        int removeCount = tasks.size();
        tasks.clear();
        System.out.println("Tasks removed in total: " + removeCount);
        return removeCount;
    }
        public void findTask(String nameOfTask) {
            boolean found = false;
            if (nameOfTask == null || nameOfTask.isBlank()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }
            for (int index = 0; index < tasks.size(); index++) {
                Task currentTask = tasks.get(index);
                String priority = " -- Priority: " + currentTask.getPriority();
                if (currentTask.getName().toLowerCase().contains(nameOfTask.toLowerCase())) {
                    found = true;
                    System.out.println(currentTask.getName() + priority + " -- is found.");
                }
            }if (!found) {
                System.out.println("This name is not found the list");
            }
        }

    public void removeTaskByName(String nameOfTask) {
        if (nameOfTask == null || nameOfTask.isBlank()){
            throw new IllegalArgumentException("Task name cannot be empty");
        }
        for(int index = 0; index < tasks.size(); index++){
            Task currentTask = tasks.get(index);
                if(currentTask.getName().toLowerCase().contains(nameOfTask.toLowerCase())){
                tasks.remove(index);
                System.out.println(currentTask.getName() + ": Is now removed");
                return;
            }
        }
            System.out.println(nameOfTask + ": Is not found. The task is not removed");
    }

}

