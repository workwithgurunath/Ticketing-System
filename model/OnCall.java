package model;
import java.util.Arrays;
import java.util.List;

public class OnCall extends Ticket {
 
    public OnCall(String id, String title) {
        super(id, title);
    }
 
    List<Status> getFlow() {
        return Arrays.asList(
                Status.OPEN,
                Status.IN_PROGRESS,
                Status.RESOLVED
        );
    }
}