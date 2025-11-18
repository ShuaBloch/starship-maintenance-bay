import java.util.List;
import java.util.UUID;

public class Job {
    private String id;

    private String starshipIdentifier;
    private int bayNumber;
    private List <Task> tasks;


    private Status status;

    public Job(String starshipIdentifier, int bayNumber, List<Task> tasks,Status status) {
        this.id= UUID.randomUUID().toString();
        this.starshipIdentifier = starshipIdentifier;
        this.bayNumber = bayNumber;
        this.tasks = tasks;

        this.status=status;
    }

    public String getId() {
        return id;
    }

    public String getStarshipIdentifier() {
        return starshipIdentifier;
    }

    public int getBayNumber() {
        return bayNumber;
    }

    public List<Task> getTasks() {
        return tasks;
    }


    public Status getStatus() {
        return status;
    }



    public void setStarshipIdentifier(String starshipIdentifier) {
        this.starshipIdentifier = starshipIdentifier;
    }

    public void setBayNumber(int bayNumber) {
        this.bayNumber = bayNumber;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }



    public void setStatus(Status status) {
        this.status = status;
    }


}
