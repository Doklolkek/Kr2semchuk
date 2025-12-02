public class Main {

    public static void main(String[] args) {

        EventManager manager = EventManager.getInstance();

        manager.subscribe(new LogModule());
        manager.subscribe(new UserInterface());

        AuthModule auth = new AuthModule();

        auth.loginUser();
        System.out.println("----------------------");
        auth.logoutUser();
    }
}
