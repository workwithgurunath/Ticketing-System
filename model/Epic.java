package model;
import java.util.Arrays;
import java.util.List;

public class Epic extends Ticket {
 
    public Epic(String id, String title) {
        super(id, title);
    }
 
    List<Status> getFlow() {
        return Arrays.asList(
                Status.OPEN,
                Status.IN_PROGRESS,
                Status.COMPLETED
        );
    }
}