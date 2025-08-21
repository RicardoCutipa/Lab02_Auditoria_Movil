package o;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class z89 {
    public static Card a() {
        return ei0.x().w(2026).a(null).k();
    }

    public static Card b(String str, int i, Card card) {
        return ei0.x().w(2025).a(str).B(card.subcard).e(20072, card.subcard.get(0).cardId.intValue()).i(20071, false).e(20070, i).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, ri0.B(card)).f(20074, System.nanoTime()).k();
    }

    public static Card c(Card card) {
        String str;
        String B = ri0.B(card);
        if (TextUtils.isEmpty(B)) {
            return null;
        }
        CardAnnotation c = ri0.c(card, 20012);
        if (c != null) {
            str = c.action;
        } else {
            str = "";
        }
        ei0 g = ei0.x().w(2024).a(card.action).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, B);
        if (!TextUtils.isEmpty(str)) {
            g.b(20012, R$string.all, str);
        }
        String x = ri0.x(card);
        if (!TextUtils.isEmpty(x)) {
            g.g(20026, x);
        }
        return g.k();
    }

    public static List d(String str, int i, Card card) {
        if (card != null && !ru0.c(card.subcard)) {
            ArrayList arrayList = new ArrayList();
            int size = card.subcard.size();
            Card c = c(card);
            if (c != null) {
                arrayList.add(c);
            }
            for (int i2 = 0; i2 < i && i2 < size; i2++) {
                arrayList.add(card.subcard.get(i2));
            }
            if (i < size) {
                arrayList.add(b(str, i, card));
            } else {
                arrayList.add(a());
            }
            return arrayList;
        }
        return null;
    }
}
