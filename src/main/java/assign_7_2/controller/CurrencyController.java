package assign_7_2.controller;

import assign_7_2.dao.CurrencyDao;
import assign_7_2.entity.Currency;
import java.sql.SQLException;
import java.util.ArrayList;

public class CurrencyController {
    private ArrayList<Currency> currencies;
    private CurrencyDao dao;

    public CurrencyController() {
        dao = new CurrencyDao();
        currencies = new ArrayList<>();

        currencies.add(new Currency("USD", "US Dollar", 0));
        currencies.add(new Currency("EUR", "Euro", 0));
        currencies.add(new Currency("GBP", "British Pound", 0));
        currencies.add(new Currency("NPR", "Nepalese Rupee", 0));
    }

    public ArrayList<Currency> getCurrencies() {
        return currencies;
    }

    public double convert(double amount, Currency from, Currency to)
            throws SQLException {

        double fromRate = dao.getRate(from.getAbbreviation());
        double toRate = dao.getRate(to.getAbbreviation());

        return amount / fromRate * toRate;
    }
}
