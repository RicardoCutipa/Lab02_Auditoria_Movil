package o;

import android.content.Context;
import android.content.SharedPreferences;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class zv0 implements gq3 {
    public final Context a;

    public zv0(Context context) {
        this.a = context;
    }

    @Override // o.gq3
    public List a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (b((Card) it2.next())) {
                it2.remove();
            }
        }
        return arrayList;
    }

    public final boolean b(Card card) {
        if (card == null) {
            return true;
        }
        if (card.cardId.intValue() == 3000 && !c(card)) {
            return true;
        }
        return false;
    }

    public final boolean c(Card card) {
        CardAnnotation c = ri0.c(card, 20017);
        if (c == null) {
            return false;
        }
        String str = c.stringValue;
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("com.snaptube.mixed_list", 0);
        long j = sharedPreferences.getLong("KEY_ALERT_CARD_CLOSE_TIME_PREFIX_" + str, 0L);
        long j2 = sharedPreferences.getLong("KEY_ALERT_CARD_HIDE_DURATION_PREFIX_" + str, 0L);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (j != 0 && j + j2 >= currentTimeMillis) {
            return false;
        }
        return true;
    }
}
