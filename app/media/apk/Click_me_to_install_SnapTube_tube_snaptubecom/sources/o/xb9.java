package o;

import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public final class xb9 {
    public static final xb9 a = new xb9();
    public static final je4 b = new je4(50);

    public final void a(Card card) {
        cr3.f(card, "card");
        b.put(b(card), card);
    }

    public final String b(Card card) {
        String h = ri0.h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        Integer num = card.cardId;
        return num + "#" + h;
    }
}
