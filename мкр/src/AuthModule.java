public class AuthModule {

    private EventManager eventManager = EventManager.getInstance();

    public void loginUser() {
        eventManager.notifyAll("AuthModule: Користувач авторизувався");
    }

    public void logoutUser() {
        eventManager.notifyAll("AuthModule: Користувач вийшов із системи");
    }
}
