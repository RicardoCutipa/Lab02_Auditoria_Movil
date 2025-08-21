package com.snaptube.ads.base;

import com.mopub.mraid.ImpressionData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/snaptube/ads/base/Currency;", "", ImpressionData.CURRENCY, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCurrency", "()Ljava/lang/String;", "USD", "EUR", "GBP", "JPY", "CNY", "ads_base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public enum Currency {
    USD("USD"),
    EUR("EUR"),
    GBP("GBP"),
    JPY("JPY"),
    CNY("CNY");
    
    @NotNull
    private final String currency;

    Currency(String str) {
        this.currency = str;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }
}
