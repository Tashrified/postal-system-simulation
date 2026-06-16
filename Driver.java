public class Driver {
    public static void main(String[] args) {
        PostOffice postOffice = new PostOffice();
        generateMail(postOffice);
        postOffice.processMail(postOffice.getUnprocessedMailQueue());
        postOffice.sendToTruks(postOffice.getProcessedMailQueue());
    }

    public static void generateMail(PostOffice po) {
        int amount = (int) (Math.random() * 50) + 1;
        System.out.println("\n\nGenerating " + amount + " mail...\n\n");
        for (int i = 0; i < amount; i++) {
            po.addMail(new Mail());
        }
    }
}
