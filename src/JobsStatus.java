import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class JobsStatus {
    private List<Job>jobs;

    public JobsStatus() {
        this.jobs =new LinkedList<>();
    }

    public void  addJob(Job job){

        jobs.add(job);
        System.out.println(jobs.size());

    }
    public Job firstJobWaiting(){
        System.out.println(jobs.size());
        if (jobs.isEmpty()){
            return null;
        }
        for (Job job:jobs) {

            if (job.getStatus()==Status.WAITING_FOR_WORK){
            return job;}
        }
        return null;
    }
    public boolean removeJob(String id){
        if (jobs.isEmpty()){
            System.out.println("The starship was not found.");
            return false;
        }
        for (Job job:jobs){
            if (job.getId().equals(id)){
                jobs.remove(job);
                return true;
            }
        }

        return false;

    }
    public  List<Job> getReadyStatusJob(){
        if (jobs.isEmpty()){
            System.out.println("No jobs found.");
            return null;
        }
        List<Job>readyJobs=new ArrayList<>();
        for (Job job:jobs){
            if (job.getStatus()==Status.READY){
                readyJobs.add(job);
            }
        }
        System.out.println(readyJobs.size());
        return readyJobs;
    }

}
