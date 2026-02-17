package provider;

public class EmailProvider implements Provider {
  @Override
  public void send(String message) {
    System.out.println("[Mail Notification]: %s".formatted(message));
  }
}
