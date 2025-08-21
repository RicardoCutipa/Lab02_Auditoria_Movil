package com.snaptube.premium.youtube;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.wandoujia.em.common.protomodel.Card;
import java.util.LinkedHashMap;
import java.util.Map;
import o.cr3;
import o.cz4;
import o.gt8;
import o.nf1;
/* loaded from: classes4.dex */
public final class b {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final C0449b a(FragmentActivity fragmentActivity) {
            cr3.f(fragmentActivity, "activity");
            return (C0449b) new n(fragmentActivity).a(C0449b.class);
        }

        public final Card b(FragmentActivity fragmentActivity, int i) {
            cr3.f(fragmentActivity, "activity");
            return (Card) ((C0449b) new n(fragmentActivity).a(C0449b.class)).t(i).f();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* renamed from: com.snaptube.premium.youtube.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0449b extends gt8 {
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
        }
    }

    public static final C0449b a(FragmentActivity fragmentActivity) {
        return a.a(fragmentActivity);
    }
}
