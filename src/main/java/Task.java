public class Task {
    private String name;
    private boolean completed;
    private Priority priority;
    private final int id;

    public Task(int id, String name, Priority priority) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can't be empty");
        }
        if (priority == null) {
            throw new IllegalArgumentException("Priority can't be null");
        }
        this.id = id;
        this.name = name;
        this.completed = false;
        this.priority = priority;
    }
    public int getId(){return id;}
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
