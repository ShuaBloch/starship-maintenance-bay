import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        JobsStatus jobStatus=new JobsStatus();


        Scanner scanner =new Scanner(System.in);
        JobService jobService=new JobService(jobStatus,scanner);


        boolean sistem=true;

        ExecutorService executor = Executors.newFixedThreadPool(3);



        while (sistem){

            printMenu();
            int choice=scanner.nextInt();
            scanner.nextLine();
            if (choice==1){
                jobService.addMaintenanceJob();
            }
            if (choice==2){
                jobService.getReadyMauntanceJob();
            }
            if (choice==3){
                System.out.println("Please insert the id");
                String id =scanner.nextLine();
                jobService.compleatedMainTanceJob(id);
            }
            if (choice==0){
                sistem=false;
            }
            Job job=jobStatus.firstJobWaiting();

            if (job!=null){
                System.out.println(job.getStatus());
                executor.submit(new Unit(job));
            }
        }




    }
    public static void printMenu() {
        System.out.println("        STARSHIP MAINTENANCE BYE  SYSTEM");
        System.out.println();
        System.out.println("1. to enter a job");
        System.out.println("2. For a list completed works");
        System.out.println("3. To remove a starship from the list");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }
}