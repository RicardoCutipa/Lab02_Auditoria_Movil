package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes3.dex */
public class hi0 implements bj2 {
    public static final String d = String.valueOf(-1);
    public boolean b;
    public Set c = new HashSet();
    public SharedPreferences a = GlobalConfig.getAppContext().getSharedPreferences("filtered_card_hash_code", 0);

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, d)) {
            return false;
        }
        return true;
    }

    @Override // o.bj2
    public void a(String str) {
        if (f(str)) {
            return;
        }
        this.c.add(str);
    }

    @Override // o.bj2
    public Card b(Card card) {
        if (!this.b) {
            g();
            this.b = true;
        }
        if (this.c.isEmpty()) {
            return card;
        }
        String num = Integer.toString(ri0.F(card));
        if (f(num)) {
            return card;
        }
        if (this.c.contains(num)) {
            return null;
        }
        if (card.cardId.intValue() == 2012) {
            return e(card);
        }
        return card;
    }

    @Override // o.bj2
    public void c(String str) {
        if (f(str)) {
            return;
        }
        this.a.edit().putString(str, MBridgeConstans.ENDCARD_URL_TYPE_PL).apply();
    }

    @Override // o.bj2
    public void d(String str) {
        if (f(str)) {
            return;
        }
        this.c.remove(str);
    }

    public final Card e(Card card) {
        List<Card> list;
        if (card == null || (list = card.subcard) == null || list.isEmpty()) {
            return null;
        }
        int size = card.subcard.size();
        ArrayList arrayList = new ArrayList(size);
        for (Card card2 : card.subcard) {
            String num = Integer.toString(ri0.F(card2));
            if (f(num) || !this.c.contains(num)) {
                arrayList.add(card2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == size) {
            return card;
        }
        return new Card.Builder().cardId(card.cardId).cardType(card.cardType).action(card.action).annotation(card.annotation).subcard(arrayList).build();
    }

    public final void g() {
        for (Map.Entry<String, ?> entry : this.a.getAll().entrySet()) {
            this.c.add(entry.getKey());
        }
    }
}
