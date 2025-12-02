public class UserInterface implements Subscriber {

    @Override
    public void update(String eventMessage) {
        System.out.println("[UserInterface] Повідомлення користувачу: " + eventMessage);
    }
}
