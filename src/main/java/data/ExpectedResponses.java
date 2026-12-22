package data;

public final class ExpectedResponses {


    public static final String CREATE_MISSING = "Email, password and name are required fields";
    public static final String DUPLICATE_USER = "User already exists";
    public static final String LOGIN_INCORRECT = "email or password are incorrect";
    public static final String INGREDIENTS_MISSING = "Ingredient ids must be provided";

    private ExpectedResponses() {
    }
}