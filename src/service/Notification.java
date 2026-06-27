package service;

import interfaces.NotificationService;

public class Notification implements NotificationService {

    @Override
    public void sendIssueNotification(String member,
                                      String book) {

        System.out.println("Book Issued Successfully!");
        System.out.println("Member : " + member);
        System.out.println("Book   : " + book);

    }

    @Override
    public void sendReturnNotification(String member,
                                       String book, double fine) {

        System.out.println("Book Returned Successfully!");
        System.out.println("Member : " + member);
        System.out.println("Book   : " + book);
        System.out.println("Fine : ₹" + fine);
    }

}