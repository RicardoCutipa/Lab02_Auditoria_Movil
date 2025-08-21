package o;

import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public final class ji0 implements pu2 {
    public static final a c = new a(null);
    public static final ji0 d = new ji0(1174, 1204);
    public static final ji0 e = new ji0(1174, 15);
    public static final ji0 f = new ji0(1204, 15);
    public final int a;
    public final int b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ji0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // o.pu2
    /* renamed from: a */
    public ListPageResponse call(ListPageResponse listPageResponse) {
        List<Card> list;
        if (listPageResponse != null) {
            list = listPageResponse.card;
        } else {
            list = null;
        }
        if (list != null && listPageResponse.card.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Card card : listPageResponse.card) {
                Integer num = card.cardId;
                int i = this.a;
                if (num != null && num.intValue() == i) {
                    Card.Builder newBuilder = card.newBuilder();
                    newBuilder.cardId = Integer.valueOf(this.b);
                    arrayList.add(newBuilder.build());
                } else {
                    arrayList.add(card);
                }
            }
            return listPageResponse.newBuilder().card(arrayList).build();
        }
        return listPageResponse;
    }
}
