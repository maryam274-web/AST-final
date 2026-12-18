package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double SAVE10_RATE = 0.10;
    private static final double SAVE20_RATE = 0.20;
    private static final double SAVE20_MIN_SUBTOTAL = 100.0;
    private static final double SHIPPING_FEE = 5.0;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String discountCode;

    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        int newQuantity = items.getOrDefault(name, 0) + quantity;
        if (newQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException(
                    "Cannot have more than " + MAX_QUANTITY_PER_ITEM + " of " + name);
        }
        items.put(name, newQuantity);
    }

    public void removeItem(String name) {
        items.remove(name);
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return subtotal;
    }

    public void applyDiscountCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.discountCode = code;
    }

    private double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(discountCode)) {
            return subtotal * (1 - SAVE10_RATE);
        }
        if ("SAVE20".equals(discountCode) && subtotal >= SAVE20_MIN_SUBTOTAL) {
            return subtotal * (1 - SAVE20_RATE);
        }
        return subtotal;
    }

    public double getShippingFee() {
    if (items.isEmpty()) {
        return 0;
    }
    return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0 : SHIPPING_FEE;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShippingFee();
    }
}