public class LogModule implements Subscriber {

    @Override
    public void update(String eventMessage) {
        System.out.println("[LogModule] Логування події: " + eventMessage);
    }
}
