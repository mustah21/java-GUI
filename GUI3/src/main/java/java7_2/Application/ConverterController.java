package java7_2.Application;

import java7_2.Dao.CurrencyDao;
import java7_2.Entity.Currencies;
import java7_2.View.CurrencyView;

import java.sql.SQLException;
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
                double amount = Double.parseDouble(amountOne);
                int result = (int)(performConversion(amount, sourceCode, targetCode));
                view.setAmountOne(result);

            } else {
                view.showMessage("Please enter an amount");
            }
        } catch (SQLException e) {
            view.showMessage("Please enter a valid amount");
        }
    }

    public void handleClear() {
        view.clearFields();
    }

    public double performConversion(double amount, String sourceCode, String targetCode) throws SQLException {
        double sourceRate = currencyDao.getRate(sourceCode);
        double targetRate = currencyDao.getRate(targetCode);

        if (sourceRate == 0 || targetRate == 0) {
            throw new SQLException("Currency rate not found for conversion.");
        }
        ;
        double amountInUsd = amount / sourceRate;

        return amountInUsd * targetRate;
    }
    public List<String> getAllAbbreviations() {
        return currencyDao.getAllAbbreviations();
    }

}