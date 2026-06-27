package util;

public class IdGenerator {

    private static int bookId = 1000;
    private static int memberId = 5000;
    private static int transactionId = 1;

    private IdGenerator() {

    }

    public static int generateBookId() {
        return ++bookId;
    }

    public static int generateMemberId() {
        return ++memberId;
    }

    public static int generateTransactionId() {
        return ++transactionId;
    }

}