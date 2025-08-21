package o;

import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.em.common.protomodel.VideoCardData;
/* loaded from: classes3.dex */
public final class jo8 extends iu4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo8(RxFragment rxFragment) {
        super(rxFragment);
        cr3.f(rxFragment, "fragment");
    }

    @Override // o.gu4, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        CardData cardData;
        CardAnnotation a;
        boolean z;
        Card s = s(i);
        String str = null;
        Object obj = null;
        str = null;
        if (s != null) {
            cardData = s.data;
        } else {
            cardData = null;
        }
        if (cardData instanceof VideoCardData) {
            CardData cardData2 = s.data;
            cr3.d(cardData2, "null cannot be cast to non-null type com.wandoujia.em.common.protomodel.VideoCardData");
            long playableItemId = ((VideoCardData) cardData2).getPlayableItemId();
            if (playableItemId == 0) {
                return super.getItemId(i);
            }
            return playableItemId;
        }
        Card s2 = s(i);
        if (s2 != null && (a = li0.a(s2, 20082)) != null) {
            ex3 b = ve6.b(String.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num = a.intValue;
                if (num != null && num.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                obj = Boolean.valueOf(z);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                obj = a.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                obj = a.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                obj = a.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                obj = a.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
            }
            str = (String) obj;
        }
        if (str != null && (!wq7.A(str))) {
            return str.hashCode();
        }
        return super.getItemId(i);
    }
}
