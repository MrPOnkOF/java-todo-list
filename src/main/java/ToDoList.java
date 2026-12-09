import java.util.ArrayList;


public class ToDoList {
    private ArrayList<Task> tasks =  new ArrayList<>();
    private int nextTaskId = 1;


    public void addDefaultTasks() {
        addTask("Learn some Java", Priority.HIGH);
        addTask("Prepare for a test", Priority.HIGH);
    }


    public void addTask(String name, Priority priority) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Task name cannot be empty");
        }
        Task newTask = new Task(nextTaskId, name, priority);
        nextTaskId++;
        tasks.add(newTask);
    }


    public void printTasks() {
        for (Task currentTask : tasks) {
            String status = currentTask.isCompleted() ? " -- Status: Completed: " : " -- Status: Not completed";
            System.out.println(currentTask.getId() + ". " + currentTask.getName()
                    + status + " -- Priority: " + currentTask.getPriority());
        }

    }

    public Task getTask(int TaskNumber) {
        for (Task currentTask : tasks) {
            if (TaskNumber == currentTask.getId()) {
                return currentTask;
            }
        }
        throw new IllegalArgumentException("Task number " + TaskNumber + " is invalid");
    }

    public int getTaskCount(){
        return tasks.size();
    }

    public void clearTasks(){
        tasks.clear();
    }

    // COMPLETION OF TASKS

    public void completedTask(int taskNumber) {
        for (Task currentTask : tasks) {
            if (currentTask.getId() == taskNumber) {
                currentTask.setCompleted(true);
                System.out.println(currentTask.getName() + " is now completed.");
                return;
            }
        }
        System.out.println("This ID is not in the list");
    }
    public boolean switchCompletedTask(int taskNumber) {
        for (Task currentTask : tasks) {
            if (currentTask.getId() == taskNumber) {
                currentTask.setCompleted(!currentTask.isCompleted());
                if (currentTask.isCompleted()) {
                    System.out.println(currentTask.getName() + " Is now completed.");
                } else {
                    System.out.println(currentTask.getName() + " Is now uncompleted.");
                }
                return true;
            }
        }return false;
    }
    public void showCompletedTasks() {
        int completedTaskCount = 0;
        for (Task currentTask : tasks) {
            if (currentTask.isCompleted()) {
                completedTaskCount++;
                String status = " -- Status: Completed ";
                String priority = " -- Priority: " + currentTask.getPriority();
                System.out.println(currentTask.getId() + ". " + currentTask.getName() + status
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

    public boolean changeName(int taskNumber, String newName) {
        for (Task currentTask : tasks) {
            if (currentTask.getId() == taskNumber) {
                String oldName = currentTask.getName();
                currentTask.setName(newName);
                System.out.println(oldName + " is now changed on:  " + currentTask.getName());
                return true;
            }
        }
        System.out.println("This number is not in the list");
        return false;
    }

    public boolean changePriority(int taskNumber, Priority newPriority){
        for  (Task currentTask : tasks) {
            if (currentTask.getId() == taskNumber) {
                String oldPriority = currentTask.getPriority().toString();
                currentTask.setPriority(newPriority);
                System.out.println(oldPriority + " is now changed on:  " + currentTask.getPriority());
                return true;
            }
        }
        System.out.println("This number is not in the list");
        return false;
    }

    public void removeTask(int taskNumber) {
        for (int index = 0; index < tasks.size(); index++) {
            Task currentTask = tasks.get(index);

            if (currentTask.getId() == taskNumber) {
                tasks.remove(index);
                System.out.println(currentTask.getName() + " is now removed.");
                return;
            }
        }
        System.out.println("This ID is not in the list");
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

