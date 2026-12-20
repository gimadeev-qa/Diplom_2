package data;

import java.util.List;

public final class OrderData {

    public static final String ORDERS_PATH = "/api/orders";

    // Захардкоженные валидные хеши ингредиентов (булка и начинка)
    public static final String BUN_HASH = "6ae327a87e8698001b542b38";
    public static final String FILLING_HASH = "6ae327a87e8698001b542b3f";
    public static final List<String> VALID_INGREDIENTS = List.of(BUN_HASH, FILLING_HASH);

    // Заведомо несуществующий хеш для негативного сценария
    public static final String INVALID_INGREDIENT_HASH = "invalid_hash_0000";

    private OrderData() {
    }
}