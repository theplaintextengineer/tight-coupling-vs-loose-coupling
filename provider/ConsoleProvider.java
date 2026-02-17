package provider;

public class ConsoleProvider implements Provider {
  @Override
  public void send(String message) {
    System.out.println("[Notification]: %s".formatted(message));
  }
}
