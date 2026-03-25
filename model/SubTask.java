package model;
public class SubTask {

    String id;
    String title;
    Status status;

    public SubTask(String id, String title) {
        this.id = id;
        this.title = title;
        this.status = Status.OPEN;
    }

    public void updateStatus(Status newStatus) {
        this.status = newStatus;
    }

    public boolean isCompleted() {
        return this.status == Status.COMPLETED;
    }

}
