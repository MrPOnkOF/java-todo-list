public class Task {
    private String name;
    private boolean completed;
    private Priority priority;
    private int id;

    public Task(String name, Priority priority) {
        this.name = name;
        this.completed = false;
        this.priority = priority;
    }
    public String getName() {
        return name;
    }
    public boolean isCompleted() {
        return completed;
    }
    public Priority getPriority() {
        return priority;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    public void setPriority(Priority priority) {
        if (priority == null) {
        throw new IllegalArgumentException("Priority cannot be null");
        }
        this.priority = priority; }
    public void setName(String name){
        if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("New name cannot be empty");
    } this.name = name;
}
}
