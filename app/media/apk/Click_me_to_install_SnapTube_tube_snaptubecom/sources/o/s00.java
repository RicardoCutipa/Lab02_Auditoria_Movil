package o;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class s00 {
    public static final int[] i = {1, 6, 13, 18, 25, 30};
    public final String a;
    public String b;
    public boolean c;
    public RxFragment d;
    public gu4 e;
    public p34 f;
    public List g;
    public qr7 h;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            s00.this.f(list);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Failed to request banner", th));
        }
    }

    /* loaded from: classes4.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public List call(ListPageResponse listPageResponse) {
            return listPageResponse.card;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        public d() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(ListPageResponse listPageResponse) {
            boolean z;
            List<Card> list;
            if (listPageResponse != null && (list = listPageResponse.card) != null && !list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes4.dex */
    public static class e {
        public final s00 a = new s00();

        public e a(gu4 gu4Var) {
            this.a.e = gu4Var;
            return this;
        }

        public s00 b(RxFragment rxFragment) {
            this.a.d = rxFragment;
            return this.a;
        }

        public e c(p34 p34Var) {
            this.a.f = p34Var;
            return this;
        }

        public e d(String str) {
            this.a.b = str;
            this.a.i(Uri.parse(str).getBooleanQueryParameter("carousel", false));
            return this;
        }
    }

    public final void f(List list) {
        if (!this.c) {
            return;
        }
        this.g = list;
        List t = this.e.t();
        if (t != null && !t.isEmpty()) {
            Iterator it2 = t.iterator();
            while (it2.hasNext()) {
                if (((Card) it2.next()).cardId.intValue() == 1165) {
                    it2.remove();
                }
            }
            ArrayList arrayList = new ArrayList(t);
            int i2 = 0;
            while (true) {
                int[] iArr = i;
                if (i2 >= iArr.length || i2 >= list.size()) {
                    break;
                }
                int size = arrayList.size();
                int i3 = iArr[i2];
                if (size < i3) {
                    break;
                }
                arrayList.add(i3, (Card) list.get(i2));
                i2++;
            }
            gu4 gu4Var = this.e;
            gu4Var.J(arrayList, gu4Var.v());
        }
    }

    public void g(List list, boolean z, boolean z2, int i2) {
        List list2 = this.g;
        if (list2 != null && !list2.isEmpty()) {
            f(this.g);
        }
    }

    public void h() {
        if (!this.c) {
            return;
        }
        List list = this.g;
        if (list != null && !list.isEmpty()) {
            return;
        }
        if (this.e.t() != null && !this.e.t().isEmpty()) {
            return;
        }
        qr7 qr7Var = this.h;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.h.unsubscribe();
        }
        this.h = this.f.d(this.a, null, i.length, false, CacheControl.NORMAL).W(yh.c()).C(new d()).S(new c()).g(this.d.B2(FragmentEvent.DESTROY_VIEW)).s0(new a(), new b());
    }

    public void i(boolean z) {
        this.c = z;
    }

    public s00() {
        this.a = Uri.parse("/list/banners").buildUpon().appendQueryParameter(TtmlNode.TAG_STYLE, "staggered").build().toString();
    }
}
