package assign_7_3.controller;

import assign_7_3.dao.CurrencyDao;
import assign_7_3.entity.Currency;
import java.util.List;

public class CurrencyController {

    private CurrencyDao dao = new CurrencyDao();

    public List<Currency> getCurrencies() {
        return dao.findAll();
    }

    public double convert(double amount, Currency from, Currency to) {
        Currency fromCurrency = dao.find(from.getAbbreviation());
        Currency toCurrency = dao.find(to.getAbbreviation());

        return amount / fromCurrency.getRate() * toCurrency.getRate();
    }

    public void addCurrency(String abbreviation, String name, double rate) {
        Currency currency = new Currency(abbreviation, name, rate);
        dao.persist(currency);
    }
}
