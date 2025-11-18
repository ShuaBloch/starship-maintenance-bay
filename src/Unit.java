import java.util.List;

public class Unit implements Runnable{
        private int time ;
        Job job;

        public Unit(Job job){
            this.job=job;
            this.time=workingTimeCalcilation(job.getTasks());
        }
        @Override
        public void run() {
            job.setStatus(Status.IN_PROGRESS);
            System.out.println("start");
            try {

                Thread.sleep(time);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();

            }
            job.setStatus(Status.READY);
            System.out.println("completed");
        }
        public int workingTimeCalcilation(List<Task> tasks){
            int time=0;
            for (Task task:tasks) {
                time+=task.getTime();

            }
            return time;
        }
    }

