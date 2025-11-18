import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JobService {
     JobsStatus jobsStatus;
     Scanner scanner;

    public JobService(JobsStatus jobsStatus, Scanner scanner) {
        this.jobsStatus = jobsStatus;
        this.scanner=scanner;
    }

    public void addMaintenanceJob(){
        System.out.println("Please enter the starship Identifier.");

          String starshipIdentifier=scanner.nextLine();

        System.out.println("Please enter the starship Identifier.");
          int bayNumber=scanner.nextInt();
          scanner.nextLine();
          List <Task> tasks =new ArrayList<>();
        System.out.println("Please enter the task numbers ");
        System.out.println("for Engine Diagnostic enter 1");
        System.out.println("for Hull Scan enter 2");
        System.out.println("for Life Support Check enter 3");
        System.out.println("for Refuel Check enter 4");
        int choiceTask=scanner.nextInt();
        scanner.nextLine();
        if (String.valueOf(choiceTask).contains(String.valueOf(1))){
            tasks.add(Task.engineDiagnostic);
        }
        if (String.valueOf(choiceTask).contains(String.valueOf(2))){
            tasks.add(Task.hullScan);
        }
        if (String.valueOf(choiceTask).contains(String.valueOf(3))){
            tasks.add(Task.lifeSupportCheck);
        }
        if (String.valueOf(choiceTask).contains(String.valueOf(4))){
            tasks.add(Task.refuel);
        }
        Status status=Status.WAITING_FOR_WORK;
        Job job=new Job(starshipIdentifier,bayNumber,tasks,status);



          tasks.add(Task.engineDiagnostic);
          tasks.add(Task.hullScan);
          tasks.add(Task.lifeSupportCheck);

         jobsStatus.addJob(job);
     }
    public List<Job> getReadyMauntanceJob(){
        return jobsStatus.getReadyStatusJob();
    }
    public boolean compleatedMainTanceJob(String id){
        return jobsStatus.removeJob(id);
    }






}
