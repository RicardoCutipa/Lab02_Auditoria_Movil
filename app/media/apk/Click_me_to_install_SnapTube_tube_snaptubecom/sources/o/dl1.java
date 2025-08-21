package o;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.utils.RecommendVideoDistinctManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class dl1 implements w93 {
    public p34 a;
    public String b;
    public ListPageResponse c;
    public Card d;
    public bf7 e;
    public String f;
    public String g;
    public String h;
    public String i;
    public bj2 j;
    public oa9 k;
    public ma9 l;
    public boolean m = false;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            dl1.this.c = listPageResponse;
            dl1.this.u();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(ListPageResponse listPageResponse) {
            int i;
            if (TextUtils.isEmpty(dl1.this.h)) {
                return listPageResponse;
            }
            ListPageResponse.Builder newBuilder = listPageResponse.newBuilder();
            Iterator<Card> it2 = listPageResponse.card.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Card next = it2.next();
                    if (next.cardId.intValue() == 2012) {
                        i = listPageResponse.card.indexOf(next);
                        newBuilder.card.remove(next);
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            newBuilder.card.add(i, new Card.Builder().cardId(2015).build());
            return newBuilder.build();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Card card) {
            if (card != null) {
                dl1.this.s(card);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public final /* synthetic */ bf7 a;

        public d(bf7 bf7Var) {
            this.a = bf7Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            SnapTubeLogger.e(th);
            dl1.this.clear();
            this.a.clear();
        }
    }

    public dl1(p34 p34Var) {
        t(p34Var);
    }

    public static /* synthetic */ Boolean o(ListPageResponse listPageResponse) {
        boolean z;
        if (listPageResponse != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // o.x93
    public boolean a() {
        if (b() == null && this.k == null && this.i == null) {
            return false;
        }
        return true;
    }

    @Override // o.x93
    public bf7 b() {
        if (TextUtils.isEmpty(this.h)) {
            return null;
        }
        if (this.e == null) {
            this.e = new bf7(this.a);
        }
        this.e.r(this.h);
        return this.e;
    }

    @Override // o.x93
    public rx.c c(boolean z) {
        rx.c k;
        this.m = false;
        if (z) {
            k = rx.c.j(rx.c.O(this.c).C(new pu2() { // from class: o.cl1
                @Override // o.pu2
                public final Object call(Object obj) {
                    Boolean o2;
                    o2 = dl1.o((ListPageResponse) obj);
                    return o2;
                }
            }), k());
        } else {
            k = k();
        }
        return k.S(new b()).D();
    }

    @Override // o.x93
    public void clear() {
        this.c = null;
        this.d = null;
    }

    @Override // o.x93
    public void d() {
        if (!a()) {
            return;
        }
        if (this.k != null) {
            this.l.l(this);
            return;
        }
        bf7 b2 = b();
        b2.p(e()).W(yh.c()).s0(new c(), new d(b2));
    }

    @Override // o.rh3
    public String e() {
        String str = this.f;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // o.x93
    public void f(Intent intent) {
        oa9 oa9Var;
        String d2 = el1.d(intent);
        if (d2 == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("URL EMPTY"));
        }
        if (TextUtils.equals(this.b, d2)) {
            return;
        }
        Uri data = intent.getData();
        if (data != null) {
            this.f = data.getQueryParameter("url");
            this.g = data.getQueryParameter("specialId");
        }
        if (TextUtils.isEmpty(intent.getStringExtra("playlistUrl"))) {
            v(null, this.f);
        }
        if (!TextUtils.isEmpty(this.f) && (oa9Var = this.k) != null && this.l != null) {
            oa9Var.d = hb9.k(this.f);
            this.l.n();
        }
        if (TextUtils.isEmpty(this.g)) {
            this.h = null;
        } else {
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            if (TextUtils.isEmpty(stringExtra) && intent.getData() != null) {
                stringExtra = intent.getData().getQueryParameter(IntentUtil.POS);
            }
            this.h = Uri.parse("list/special/detail").buildUpon().appendQueryParameter("id", this.g).appendQueryParameter(IntentUtil.POS, stringExtra).build().toString();
        }
        this.b = d2;
    }

    public final Card j(List list, bj2 bj2Var) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Card card = (Card) it2.next();
            if (bj2Var == null || (card = bj2Var.b(card)) != null) {
                if (card.cardId.intValue() == 1005 || card.cardId.intValue() == 1174 || card.cardId.intValue() == 1204 || card.cardId.intValue() == 1178) {
                    String E = ri0.E(card);
                    if (TextUtils.isEmpty(E)) {
                        continue;
                    } else {
                        RecommendVideoDistinctManager recommendVideoDistinctManager = RecommendVideoDistinctManager.INSTANCE;
                        if (!recommendVideoDistinctManager.contain(E)) {
                            recommendVideoDistinctManager.put(E);
                            return card;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final rx.c k() {
        return this.a.d(this.b, null, -1, false, CacheControl.NORMAL).W(yh.c()).w(new a());
    }

    public String l() {
        return this.b;
    }

    public boolean m() {
        return this.m;
    }

    public final boolean n(Card card) {
        if (card.cardId.intValue() != 1159 && card.cardId.intValue() != 1003 && card.cardId.intValue() != 1178 && card.cardId.intValue() != 1204 && card.cardId.intValue() != 1174) {
            return false;
        }
        return true;
    }

    public void p(bj2 bj2Var) {
        this.j = bj2Var;
    }

    public void q() {
        this.m = true;
    }

    @Override // o.rh3
    public Card r() {
        return this.d;
    }

    public void s(Card card) {
        if (card != null && !n(card)) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("next card wrong:" + card));
        }
        if (card != null && TextUtils.isEmpty(card.action)) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("next card action empty:" + card));
        }
        this.d = card;
    }

    public void t(p34 p34Var) {
        this.a = p34Var;
    }

    public void u() {
        List<Card> list;
        ListPageResponse listPageResponse = this.c;
        if (listPageResponse == null || (list = listPageResponse.card) == null || list.isEmpty() || a()) {
            return;
        }
        this.d = j(this.c.card, this.j);
    }

    public ma9 v(String str, String str2) {
        this.i = str;
        this.f = str2;
        if (str == null) {
            this.k = null;
            this.l = null;
            return null;
        }
        oa9 oa9Var = this.k;
        if (oa9Var == null || !str.equals(oa9Var.c)) {
            oa9 oa9Var2 = new oa9();
            this.k = oa9Var2;
            oa9Var2.c = this.i;
        }
        this.l = new ma9(PhoenixApplication.y(), this.k, this);
        if (!TextUtils.isEmpty(this.f)) {
            this.k.d = hb9.k(this.f);
        }
        this.l.n();
        return this.l;
    }
}
