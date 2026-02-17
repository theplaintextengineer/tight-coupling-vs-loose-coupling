package provider;

public class ConsoleProvider {
  public void logNotification(String message) {
    System.out.println("[Notification]: %s".formatted(message));
  }
}
