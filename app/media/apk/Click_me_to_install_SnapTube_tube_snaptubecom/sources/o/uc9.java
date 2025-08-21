package o;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.wandoujia.em.common.protomodel.Card;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class uc9 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final b a(FragmentActivity fragmentActivity) {
            cr3.f(fragmentActivity, "activity");
            return (b) new androidx.lifecycle.n(fragmentActivity).a(b.class);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends gt8 {
        public final Map a = new LinkedHashMap();

        public final void s(int i) {
            cz4 cz4Var = (cz4) this.a.remove(Integer.valueOf(i));
            if (cz4Var != null) {
                cz4Var.p(null);
            }
        }

        public final LiveData t(int i) {
            Map map = this.a;
            Integer valueOf = Integer.valueOf(i);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new cz4(null);
                map.put(valueOf, obj);
            }
            return (LiveData) obj;
        }

        public final void y(int i, Card card) {
            cr3.f(card, "card");
            Map map = this.a;
            Integer valueOf = Integer.valueOf(i);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new cz4(null);
                map.put(valueOf, obj);
            }
            ((cz4) obj).p(card);
            Map map2 = this.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (ri0.J((Card) ((cz4) entry.getValue()).f(), card)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (((Number) entry2.getKey()).intValue() != i) {
                    ((cz4) entry2.getValue()).p(card);
                }
            }
        }
    }

    public static final b a(FragmentActivity fragmentActivity) {
        return a.a(fragmentActivity);
    }
}
