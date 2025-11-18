public final class Task {
   private String name;
    private double price;
    private int time;

    private Task(String name, double price, int time) {
        this.name = name;
        this.price = price;
        this.time = time;
    }
    public static final Task engineDiagnostic=new Task("Engine diagnostic",5,500);

    public static final Task hullScan=new Task("hullScan",11,300);
    public static  final Task refuel=new Task("Refuel",3,400);
    public  static final Task lifeSupportCheck=new Task("Life Support Check",7,520);

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getTime() {
        return time;
    }
}
