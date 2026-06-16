import java.util.Queue;
import java.util.LinkedList;
public class PostOffice {
    private Queue<Mail> unprocessedMailQueue = new LinkedList<Mail>();
    private Queue<Mail> processedMailQueue = new LinkedList<Mail>();
    Truck[] trucks;
    
    public PostOffice () {
        trucks = new Truck[] {new Truck(1), new Truck(2), new Truck(3)};
    }

    /**
     * Takes the mail and puts it into a queue based on whether it is processed or not.
     * @param m The mail to be added.
     */
    public void addMail(Mail m) {
        if (m.getIsProcessed()) {
            //System.out.println("Adding mail to processed mail Queue");//DEBUG
            processedMailQueue.add(m);
        } else {
            //System.out.println("Adding mail to unprocessed mail Queue");//DEBUG
            unprocessedMailQueue.add(m);
        }
    }

    /**
     * This fills out the mail's attributes before being put into the processed queue.
     * @param mQueue The unprocessed mail queue.
     */
    public void processMail(Queue<Mail> mQueue) {
        System.out.println("Processing mail...");
        while (!(mQueue.isEmpty())) {
            Mail m = mQueue.peek();
            int volume = m.getLength() * m.getWidth() * m.getHeight();
            m.setType(setMailType(volume));
            m.setWeight(setMailWeight(m.getType()));
            m.setIsProcessed(true);
            addMail(m);
            mQueue.remove();
        }
    }

    /**
     * This class iterates through the current processed mail queue and puts them onto a truck's queue based on the zip code.
     * The Trucks are then sent on their routes.
     * @param mQueue The processed mail queue to be iterated over.
     */
    public void sendToTruks(Queue<Mail> mQueue) {
        int length = mQueue.size();
        for (int i = 0; i < length; i++) {
            Mail m = mQueue.peek();
            int zipCode = m.getZipCode();
            for (int j = 0; j < trucks.length; j++) {
                if (zipCode == trucks[j].getRoute() && trucks[j].getIsOnRoute() == false) {
                    if ((trucks[j].getWeight() + m.getWeight() <= trucks[j].getMAX_WEIGHT())) {
                        //System.out.println("Adding mail to truck on route " + trucks[j].getRoute());//DEBUG
                        trucks[j].getProcessedMail().add(m);
                        trucks[j].setWeight(trucks[j].getWeight() + m.getWeight());
                    } else {
                        mQueue.add(m);
                        System.out.println("Truck full, going on route " + trucks[j].getRoute());
                        trucks[j].onRoute();
                        trucks[j].emptyTruck(this);
                    }
                }
            }
            mQueue.remove();
        }
        System.out.println("\n\nSending remaining trucks...\n\n");
        for (int i = 0; i < trucks.length; i++) {
            if (!(trucks[i].isOnRoute)) {
                trucks[i].onRoute();
                trucks[i].emptyTruck(this);
            }
        }
        System.out.println("\n\nProcessed Mail: " + processedMailQueue.size());
        System.out.println("Unprocessed Mail: " + unprocessedMailQueue.size());
    }

    /**
     * Gives the mail a classification based on the volume.
     * @param volume The volume of the mail.
     * @return The given type of mail.
     */
    private String setMailType(int volume) {
        if (volume <= 5) {
            return "Envelope";
        } else if (volume <= 25) {
            return "Small Package";
        } else {
            return "Big Package";
        }
    }

    /**
     * Gives the mail a weight based on the type of package.
     * @param type The type of the mail.
     * @return The weight of the mail.
     */
    private double setMailWeight(String type) {
        switch (type) {
            case "Envelope":
                return 5.0;
            case "Small Package":
                return 25.0;
            case "Big Package":
                return 50.0;
            default:
                return -99.99;
        }
    }

    public Queue<Mail> getUnprocessedMailQueue() {
        return unprocessedMailQueue;
    }

    public Queue<Mail> getProcessedMailQueue() {
        return processedMailQueue;
    }
}