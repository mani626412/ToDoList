import java.util.ArrayList;

public class ToDOLists {
    private ArrayList<Task> tasks;

    public ToDOLists(){
        tasks = new ArrayList<>();
    }
    public void addTask(String description){
        tasks.add(new Task(description));
        System.out.println("Task Added!");
    }
    public void showTask(){
        if(tasks.isEmpty()){
            System.out.println("No task yet");
            return;
        }
        for(int i = 0; i < tasks.size(); i++){
            System.out.println((i + 1) + " ." + tasks.get(i));
        }
    }
    public void markTaskCompleted(int index){
        if(index >= 0 && index < tasks.size()){
            tasks.get(index).markCompleted();
            System.out.println("Tasks marked as completed");
        }else{
            System.out.println("invalid Tasks Number!");
        }
    }
    public void removeTask(int index){
        if(index >= 0 && index < tasks.size()){
            tasks.remove(index);
            System.out.println("Task Removed!");
        }else{
            System.out.println("Invalid Task Number");
        }
    }
}

