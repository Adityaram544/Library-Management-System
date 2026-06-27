package interfaces;

public interface NotificationService {

    void sendIssueNotification(String member, String book);

    void sendReturnNotification(String member, String book, double fine);

}