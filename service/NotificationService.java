package service;

import provider.ConsoleProvider;

public class NotificationService {
  public void notify(String message) {
    var consoleProvider = new ConsoleProvider();
    consoleProvider.logNotification(message);
  }
}
