package o;

import android.text.TextUtils;
import com.snaptube.mixed_list.data.CacheControl;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class bf7 implements x93 {
    public p34 a;
    public String b;
    public final List c = new ArrayList();
    public final List d = new LinkedList();
    public String e;
    public String f;
    public ListPageResponse g;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            bf7.this.g = listPageResponse;
            bf7.this.f = listPageResponse.nextOffset;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(ListPageResponse listPageResponse) {
            boolean z;
            if (listPageResponse != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public ListPageResponse call(ListPageResponse listPageResponse) {
            if (listPageResponse != null && bf7.this.c != null && bf7.this.c.size() > 0) {
                ListPageResponse.Builder newBuilder = listPageResponse.newBuilder();
                newBuilder.card = bf7.this.c;
                return newBuilder.build();
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(ListPageResponse listPageResponse) {
            Card q = bf7.this.q(listPageResponse, this.a);
            if (q == null && listPageResponse.nextOffset != null) {
                return bf7.this.n(this.a);
            }
            return rx.c.O(q);
        }
    }

    public bf7(p34 p34Var) {
        this.a = p34Var;
    }

    @Override // o.x93
    public rx.c c(boolean z) {
        return l(true, 0, this.f);
    }

    @Override // o.x93
    public void clear() {
        this.c.clear();
        this.e = null;
        this.g = null;
    }

    public void k() {
        this.f = null;
    }

    public rx.c l(boolean z, int i, String str) {
        boolean z2;
        CacheControl cacheControl;
        if (str != null) {
            this.e = str;
            this.g = null;
        }
        rx.c m = m();
        p34 p34Var = this.a;
        String str2 = this.b;
        String str3 = this.e;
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
        return rx.c.j(m, p34Var.d(str2, str3, 4, z2, cacheControl)).C(new b()).D().w(new a()).W(yh.c());
    }

    public final rx.c m() {
        return rx.c.O(this.g).S(new c());
    }

    public final rx.c n(String str) {
        return c(false).F(new d(str));
    }

    public List o() {
        return this.c;
    }

    public rx.c p(String str) {
        if (TextUtils.isEmpty(str)) {
            return rx.c.O(null);
        }
        this.d.clear();
        k();
        return n(str);
    }

    public final Card q(ListPageResponse listPageResponse, String str) {
        this.d.addAll(listPageResponse.card);
        s(this.d);
        Iterator it2 = this.d.iterator();
        Card card = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Card card2 = (Card) it2.next();
            if (card == null && card2.cardId.intValue() == 1159) {
                card = card2;
            }
            if (str.equals(ri0.E(card2))) {
                int indexOf = this.d.indexOf(card2) + 1;
                if (indexOf < this.d.size()) {
                    return (Card) this.d.get(indexOf);
                }
                if (listPageResponse.nextOffset == null) {
                    return card;
                }
            }
        }
        return null;
    }

    public void r(String str) {
        if (str != null) {
            if (TextUtils.equals(this.b, str)) {
                return;
            }
            clear();
            this.b = str;
            return;
        }
        throw new IllegalArgumentException("URL EMPTY");
    }

    public void s(List list) {
        this.c.clear();
        this.c.addAll(list);
    }
}
