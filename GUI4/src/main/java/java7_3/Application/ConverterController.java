package java7_3.Application;

import java7_3.Dao.CurrencyDao;
import java7_3.Entity.Currencies;
import java7_3.View.CurrencyView;
import java.util.List;

public class ConverterController {
    private CurrencyView view;
    private CurrencyDao currencyDao;

    public ConverterController(CurrencyView view, CurrencyDao currencyDao) {
        this.view = view;
        this.currencyDao = currencyDao;

    }

    public void handleConvertAction() {
        String sourceCode = view.getSourceCurrency();
        String targetCode = view.getTargetCurrency();
        String amountOne = view.getAmountOne();
        String amountTwo = view.getAmountTwo();

        try {
            if (!amountOne.isEmpty()) {
                double amount = Double.parseDouble(amountOne);
                int result = (int)(performConversion(amount, sourceCode, targetCode));
                view.setAmountTwo(result);
            } else if (!amountTwo.isEmpty()) {
                double amount = Double.parseDouble(amountTwo);
                int result = (int)(performConversion(amount, sourceCode, targetCode));
                view.setAmountOne(result);

            } else {
                view.showMessage("Please enter an amount");
            }
        } catch (RuntimeException e) {
            view.showMessage("Please enter a valid amount");
        }
    }

    public void handleClear() {
        view.clearFields();
    }

    public double performConversion(double amount, String sourceCode, String targetCode) {
        double sourceRate = currencyDao.getRate(sourceCode);
        double targetRate = currencyDao.getRate(targetCode);

        if (sourceRate == 0 || targetRate == 0) {
            throw new RuntimeException("Currency rate not found for conversion.");
        }

        double amountInUsd = amount / sourceRate;
        return amountInUsd * targetRate;
    }
    public List<String> getAllAbbreviations() {
        return currencyDao.getAllAbbreviations();
    }

    public void handleAddCurrency(String abbr, double rate) {
        if (abbr == null || abbr.isEmpty()) {
            view.showMessage("Currency abbreviation cannot be empty.");
            return;
        }

        if (rate <= 0) {
            view.showMessage("Rate must be a positive number.");
            return;
        }

        try {
            Currencies c = new Currencies(abbr, rate);
            currencyDao.persist(c);
            view.showMessage("Currency added: " + abbr);
            view.refreshCurrencyList(currencyDao.getAllAbbreviations());

        } catch (Exception e) {
            view.showMessage("Error inserting currency into database.");
            e.printStackTrace();
        }
    }

}