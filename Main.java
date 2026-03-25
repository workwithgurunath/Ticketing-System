
import model.*;
import service.TicketService;

public class Main {

    public static void main(String[] args) {

        TicketService service = new TicketService();

        Story story = (Story) service.createTicket(TicketType.STORY, "T1", "Implement login feature");
        service.createTicket(TicketType.EPIC, "T2", "User authentication");
        service.createTicket(TicketType.ONCALL, "T3", "Fix production bug");
        System.out.println("tickts created");

        SubTask designTask = new SubTask("S1", "Design UI");
        SubTask apiTask = new SubTask("S2", "Develop API");
        story.addSubTask(designTask);
        story.addSubTask(apiTask);
        System.out.println("subtaks added to T1");

        // this shoudnt work, skipping steps
        service.updateStatus("T1", Status.TESTING);

        // proper flow now
        service.updateStatus("T1", Status.IN_PROGRESS);
        System.out.println("T1 status -> " + story.status);
        service.updateStatus("T1", Status.TESTING);
        System.out.println("T1 status -> " + story.status);
        service.updateStatus("T1", Status.IN_REVIEW);
        System.out.println("T1 status -> " + story.status);

        // wont work cuz subtasks pending
        service.updateStatus("T1", Status.DEPLOYED);

        // mark them done
        designTask.updateStatus(Status.COMPLETED);
        apiTask.updateStatus(Status.COMPLETED);
        System.out.println("subtasks done");

        // shud go thru now
        service.updateStatus("T1", Status.DEPLOYED);
        System.out.println("T1 final status -> " + story.status);

        // cleanup
        story.removeSubTask(designTask);

        // quick check for epic n oncall flows
        service.updateStatus("T2", Status.IN_PROGRESS);
        service.updateStatus("T2", Status.COMPLETED);
        System.out.println("T2 epic -> " + service.getTicket("T2").status);

        service.updateStatus("T3", Status.IN_PROGRESS);
        service.updateStatus("T3", Status.RESOLVED);
        System.out.println("T3 oncall -> " + service.getTicket("T3").status);

        // sprint stuff
        Sprint sprint = new Sprint("Sprint-1");
        sprint.addStory(story);
        sprint.printStories();
        sprint.removeStory(story);
    }
}
 