package model;
import java.util.Arrays;
import java.util.List;

public class Story extends Ticket {

    public Story(String id, String title) {
        super(id, title);
    }
 
    List<Status> getFlow() {
        return Arrays.asList(
                Status.OPEN,
                Status.IN_PROGRESS,
                Status.TESTING,
                Status.IN_REVIEW,
                Status.DEPLOYED
        );
    }
 
    @Override
    public void updateStatus(Status newStatus) {
        if (newStatus == Status.DEPLOYED && !allSubTasksDone()) {
            System.out.println("Cannot deploy. Subtasks not completed.");
            return;
        }
        super.updateStatus(newStatus);
    }
}