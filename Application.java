import provider.EmailProvider;
import service.NotificationService;

void main() {
  var provider = new EmailProvider();
  var notificationService = new NotificationService(provider);
  notificationService.notify("hey what's up everyone. now i'm using loose coupling.");
}