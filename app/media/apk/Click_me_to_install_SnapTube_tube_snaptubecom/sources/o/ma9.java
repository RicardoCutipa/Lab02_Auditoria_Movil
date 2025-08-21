package o;

import android.content.Context;
import android.content.Intent;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.app.d;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class ma9 implements xe5 {
    public final oa9 a;
    public Card b;
    public dl1 c;
    public re3 d;
    public Context e;
    @Inject
    p34 f;

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            List<Card> list;
            oa9 oa9Var = ma9.this.a;
            if (oa9Var.b == null) {
                oa9Var.a.clear();
            }
            if (listPageResponse != null && (list = listPageResponse.card) != null && list.size() > 0) {
                Card card = listPageResponse.card.get(0);
                if (card.cardId.intValue() == 1175) {
                    ma9.this.b = card;
                }
                ma9.this.a.a.addAll(listPageResponse.card);
            }
            ma9.this.n();
            if (listPageResponse != null) {
                ma9.this.a.b = listPageResponse.nextOffset;
            }
            ma9 ma9Var = ma9.this;
            ma9Var.e(ma9Var.c);
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void f(ma9 ma9Var);
    }

    public ma9(Context context, oa9 oa9Var, dl1 dl1Var) {
        this.e = context;
        k();
        this.a = oa9Var;
        this.c = dl1Var;
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        k();
    }

    public final boolean e(dl1 dl1Var) {
        if (dl1Var == null) {
            return false;
        }
        oa9 oa9Var = this.a;
        if (oa9Var.e + 1 < oa9Var.a.size()) {
            oa9 oa9Var2 = this.a;
            dl1Var.s((Card) oa9Var2.a.get(oa9Var2.e + 1));
            return true;
        }
        oa9 oa9Var3 = this.a;
        if (oa9Var3.e + 1 == oa9Var3.a.size()) {
            dl1Var.s(null);
        }
        return false;
    }

    public int f() {
        return this.a.e;
    }

    public String g() {
        return this.a.d;
    }

    public Card h() {
        return this.b;
    }

    public rx.c i(boolean z, int i) {
        boolean z2;
        CacheControl cacheControl;
        p34 p34Var = this.f;
        oa9 oa9Var = this.a;
        String str = oa9Var.c;
        String str2 = oa9Var.b;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            cacheControl = CacheControl.NORMAL;
        } else {
            cacheControl = CacheControl.NO_CACHE;
        }
        return p34Var.d(str, str2, 5, z2, cacheControl).w(new b());
    }

    public Card j() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        oa9 oa9Var = this.a;
        if (oa9Var != null && (copyOnWriteArrayList = oa9Var.a) != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator it2 = this.a.a.iterator();
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                String h = ri0.h(card, 20050);
                if (h != null && h.equals(this.a.d)) {
                    return card;
                }
            }
            return (Card) this.a.a.get(0);
        }
        return null;
    }

    public final void k() {
        ((d.b) this.e.getApplicationContext()).b().f(this);
    }

    public void l(dl1 dl1Var) {
        if (e(dl1Var) || this.a.b == null) {
            return;
        }
        q18.c(new a());
    }

    public void m(re3 re3Var) {
        this.d = re3Var;
    }

    public void n() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        oa9 oa9Var = this.a;
        if (oa9Var != null && (copyOnWriteArrayList = oa9Var.a) != null) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                Card card = (Card) it2.next();
                String h = ri0.h(card, 20050);
                if (h != null && h.equals(this.a.d)) {
                    oa9 oa9Var2 = this.a;
                    oa9Var2.e = oa9Var2.a.indexOf(card);
                    return;
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* loaded from: classes4.dex */
        public class b implements w3 {
            public b() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(Throwable th) {
                ProductionEnv.throwExceptForDebugging(th);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ma9.this.d != null) {
                ma9.this.d.W0();
            } else {
                ma9.this.i(true, 1).s0(new C0540a(), new b());
            }
        }

        /* renamed from: o.ma9$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0540a implements w3 {
            public C0540a() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(ListPageResponse listPageResponse) {
            }
        }
    }
}
