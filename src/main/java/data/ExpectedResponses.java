package data;

public final class ExpectedResponses {

    public static final int OK = 200;
    public static final int ACCEPTED = 202;
    public static final int BAD_REQUEST = 400;
    public static final int UNAUTHORIZED = 401;
    public static final int FORBIDDEN = 403;

    public static final String CREATE_MISSING = "Email, password and name are required fields";
    public static final String DUPLICATE_USER = "User already exists";
    public static final String LOGIN_INCORRECT = "email or password are incorrect";
    public static final String INGREDIENTS_MISSING = "Ingredient ids must be provided";

    private ExpectedResponses() {
    }
}