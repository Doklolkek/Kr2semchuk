import java.util.ArrayList;
import java.util.List;

public class EventManager {

    private static EventManager instance;

    private EventManager() {}

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    private List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void notifyAll(String message) {
        for (Subscriber s : subscribers) {
            s.update(message);
        }
    }
}
