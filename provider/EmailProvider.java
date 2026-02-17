package provider;

public class EmailProvider {
  public void mailNotification(String message) {
    System.out.println("[Mail Notification]: %s".formatted(message));
  }
}
