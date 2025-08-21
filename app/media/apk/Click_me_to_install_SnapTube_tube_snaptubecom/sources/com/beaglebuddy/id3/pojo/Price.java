package com.beaglebuddy.id3.pojo;

import com.beaglebuddy.id3.enums.Currency;
/* loaded from: classes.dex */
public class Price {
    private String amount;
    private Currency currency;

    public Price() {
        this(Currency.USD, "0.00");
    }

    public String getAmount() {
        return this.amount;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public void setAmount(String str) {
        if (str.matches("^\\d+\\.?\\d*$")) {
            this.amount = str;
            return;
        }
        throw new IllegalArgumentException(str + " is not valid amount.");
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public String toString() {
        return this.currency.toString() + this.amount;
    }

    public Price(Currency currency, String str) throws IllegalArgumentException {
        setCurrency(currency);
        setAmount(str);
    }
}
