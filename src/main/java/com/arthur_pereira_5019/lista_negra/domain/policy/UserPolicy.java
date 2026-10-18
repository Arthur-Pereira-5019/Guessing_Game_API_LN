package com.arthur_pereira_5019.lista_negra.domain.policy;

public class UserPolicy {
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_PASSWORD_LENGTH = 128;
    public static final String UPPERCASE_REGEX = ".*[A-Z].*";
    public static final String LOWERCASE_REGEX = ".*[a-z].*";
    public static final String DIGIT_REGEX = ".*[0-9].*";
    public static final String SPECIAL_CHARACTER_REGEX = ".*[^a-zA-Z0-9].*";


    public static final int MIN_EMAIL_LENGTH = 4;
    public static final int MAX_EMAIL_LENGTH = 256;
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
}
