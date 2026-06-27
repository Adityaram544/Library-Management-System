package util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private ValidationUtil() {

    }

    public static boolean isValidEmail(String email) {

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        return Pattern.matches(regex, email);

    }

    public static boolean isValidPhone(String phone) {

        return phone.matches("\\d{10}");

    }

    public static boolean isValidISBN(String isbn) {

        return isbn.matches("\\d{13}");

    }

    public static boolean isEmpty(String value) {

        return value == null || value.trim().isEmpty();

    }

}