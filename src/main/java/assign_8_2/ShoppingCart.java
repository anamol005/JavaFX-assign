package assign_8_2;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<String> names = new ArrayList<>();
    private ArrayList<Double> prices = new ArrayList<>();

    public void addItem(String name, double price) {
        names.add(name);
        prices.add(price);
    }

    public void removeItem(String name) {
        int index = names.indexOf(name);

        if (index != -1) {
            names.remove(index);
            prices.remove(index);
        }
    }

    public int getItemCount() {
        return names.size();
    }

    public double calculateTotal() {
        double total = 0;

        for (int i = 0; i < prices.size(); i++) {
            total = total + prices.get(i);
        }

        return total;
    }
}