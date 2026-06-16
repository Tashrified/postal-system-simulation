import java.util.Queue;
import java.util.LinkedList;
public class Truck {
    private double currentWeight = 0.0;
    private final double MAX_WEIGHT = 100.00;
    Queue<Mail> processedMail = new LinkedList<Mail>();
    Queue<Mail> unprocessedMail = new LinkedList<Mail>();
    int route;
    boolean isOnRoute = false;

    public Truck(int i) {
        setRoute(i);
    }

    public void onRoute() {
        System.out.println("Truck is leaving on route " + route + " with  " + processedMail.size() + " mail.");
        isOnRoute = true;
        while (!(processedMail.isEmpty())) {
            currentWeight -= processedMail.peek().getWeight();
            processedMail.remove();
            if ((Math.random() * 3) > 1) {
                unprocessedMail.add(new Mail());
            }
        }
        System.out.println("Returning truck that was on route " + route + " with  " + unprocessedMail.size() + " new mail.");
        isOnRoute = false;
    }

    public void emptyTruck(PostOffice po) {
        while (!(unprocessedMail.isEmpty())) {
            po.addMail(unprocessedMail.remove());
        }
    }

    public void setRoute(int i) {
        route = i;
    }

    public int getRoute() {
        return route;
    }

    public double getWeight() {
        return currentWeight;
    }

    public void setWeight(double weight) {
        currentWeight = weight;
    }

    public double getMAX_WEIGHT() {
        return MAX_WEIGHT;
    }

    public Queue<Mail> getProcessedMail() {
        return processedMail;
    }

    public boolean getIsOnRoute() {
        return isOnRoute;
    }
}