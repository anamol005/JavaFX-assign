package assign_7_4.controller;

import assign_7_4.dao.CurrencyDao;
import assign_7_4.dao.TransactionDao;
import assign_7_4.entity.Currency;
import assign_7_4.entity.Transaction;
import assign_7_4.view.CurrencyView;
import javafx.scene.control.TextInputDialog;

import java.util.List;
import java.util.Optional;

public class CurrencyController {

    private CurrencyView view;
    private CurrencyDao currencyDao;
    private TransactionDao transactionDao;

    public CurrencyController(CurrencyView view) {
        this.view = view;

        currencyDao = new CurrencyDao();
        transactionDao = new TransactionDao();

        updateCurrencies();

        view.getConvertButton().setOnAction(event -> convert());
        view.getAddCurrencyButton().setOnAction(event -> addCurrency());
    }

    private void updateCurrencies() {
        List<Currency> currencies = currencyDao.findAll();

        view.getFromCurrency().getItems().setAll(currencies);
        view.getToCurrency().getItems().setAll(currencies);
    }

    private void convert() {
        try {
            double amount = Double.parseDouble(
                    view.getAmountField().getText()
            );

            Currency from = view.getFromCurrency().getValue();
            Currency to = view.getToCurrency().getValue();

            if (from == null || to == null) {
                view.getResultLabel().setText("Select both currencies.");
                return;
            }

            double result = amount / from.getRate() * to.getRate();

            view.getResultLabel().setText(
                    String.format("%.2f %s", result, to.getAbbreviation())
            );

            Transaction transaction =
                    new Transaction(amount, from, to);

            transactionDao.persist(transaction);

        } catch (NumberFormatException e) {
            view.getResultLabel().setText("Enter a valid amount.");
        } catch (Exception e) {
            view.getResultLabel().setText("Could not complete conversion.");
        }
    }

    private void addCurrency() {
        TextInputDialog abbreviationDialog =
                new TextInputDialog();

        abbreviationDialog.setHeaderText("Currency abbreviation");
        Optional<String> abbreviation =
                abbreviationDialog.showAndWait();

        if (abbreviation.isEmpty()) {
            return;
        }

        TextInputDialog nameDialog = new TextInputDialog();
        nameDialog.setHeaderText("Currency name");

        Optional<String> name = nameDialog.showAndWait();

        if (name.isEmpty()) {
            return;
        }

        TextInputDialog rateDialog = new TextInputDialog();
        rateDialog.setHeaderText("Currency rate");

        Optional<String> rate = rateDialog.showAndWait();

        if (rate.isEmpty()) {
            return;
        }

        try {
            Currency currency = new Currency(
                    abbreviation.get().toUpperCase(),
                    name.get(),
                    Double.parseDouble(rate.get())
            );

            currencyDao.persist(currency);
            updateCurrencies();

        } catch (Exception e) {
            view.getResultLabel().setText("Could not add currency.");
        }
    }
}