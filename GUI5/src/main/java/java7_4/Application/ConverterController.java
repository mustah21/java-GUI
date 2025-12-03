package java7_4.Application;

import java7_4.Dao.CurrencyDao;
import java7_4.Dao.TransactionDao;
import java7_4.Entity.Currencies;
import java7_4.Entity.Transaction;
import java7_4.View.CurrencyView;
import java.util.List;

public class ConverterController {
    private CurrencyView view;
    private CurrencyDao currencyDao;
    private TransactionDao transactionDao;


    public ConverterController(CurrencyView view, CurrencyDao currencyDao, TransactionDao transactionDao) {
        this.view = view;
        this.currencyDao = currencyDao;
        this.transactionDao = transactionDao;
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

                try {
                    Transaction t = new Transaction(result);
                    transactionDao.persist(t);
                    view.showMessage("Amount added in transactions: " + result);
                } catch (RuntimeException e) {
                    System.out.println("Cannot persist transaction");
                    e.printStackTrace();
                }


            } else if (!amountTwo.isEmpty()) {
                double amount = Double.parseDouble(amountTwo);
                int result = (int)(performConversion(amount, sourceCode, targetCode));
                view.setAmountOne(result);


                try {
                    Transaction t = new Transaction(result);
                    transactionDao.persist(t);
                    view.showMessage("Amount added in transactions: " + result);
                } catch (RuntimeException e) {
                    System.out.println("Cannot persist transaction");
                    e.printStackTrace();
                }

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