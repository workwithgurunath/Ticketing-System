package model;
import java.util.*;
 
public abstract class Ticket {
    public String id;
    public String title;
    public Status status;
    public List<SubTask> subTasks;
 
    Ticket(String id, String title) {
        this.id = id;
        this.title = title;
        this.status = Status.OPEN;
        this.subTasks = new ArrayList<>();
    }
 
    abstract List<Status> getFlow();
 
    public void updateStatus(Status newStatus) {
        List<Status> flow = getFlow();
 
        int curr = flow.indexOf(status);
        int next = flow.indexOf(newStatus);
 
        if (next == curr + 1) {
            status = newStatus;
        } else {
            System.out.println("Invalid transition from " + status + " to " + newStatus);
        }
    }
 
   public void addSubTask(SubTask subTask) {
        if(subTask == null) return ;
        subTasks.add(subTask);
    }

    public void removeSubTask(SubTask subTask) {
        if(subTask == null) return ;
        subTasks.remove(subTask);
    }
 
    public boolean allSubTasksDone() {
        for (SubTask st : subTasks) {
            if (!st.isCompleted()) return false;
        }
        return true;
    }
}