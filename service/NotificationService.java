package service;

import provider.Provider;

public class NotificationService {
  private final Provider provider;

  public NotificationService(Provider provider) {
    this.provider = provider;
  }

  public void notify(String message) {
    provider.send(message);
  }
}
