package o;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.premium.R;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchResultListFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import o.wf3;
/* loaded from: classes4.dex */
public final class kx4 implements wf3 {
    public static final a m = new a(null);
    public final SearchResultListFragment a;
    public final String b;
    public final String c;
    public final String d;
    public final cz4 e;
    public final cz4 f;
    public final cz4 g;
    public wy6 h;
    public nw6 i;
    public k07 j;
    public boolean k;
    public final rd5 l;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            kx4.this.l().o3().getItemViewType(i);
            return 1;
        }
    }

    public kx4(SearchResultListFragment searchResultListFragment, String str, String str2, String str3) {
        cr3.f(searchResultListFragment, "fragment");
        cr3.f(str, "query");
        cr3.f(str2, "queryFrom");
        cr3.f(str3, "from");
        this.a = searchResultListFragment;
        this.b = str;
        this.c = str2;
        this.d = str3;
        cz4 cz4Var = new cz4();
        cz4Var.p("search_video");
        this.e = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.f = cz4Var2;
        cz4 cz4Var3 = new cz4();
        this.g = cz4Var3;
        rd5 rd5Var = new rd5() { // from class: o.jx4
            @Override // o.rd5
            public final void onChanged(Object obj) {
                kx4.o(kx4.this, (String) obj);
            }
        };
        this.l = rd5Var;
        cz4Var.i(searchResultListFragment, rd5Var);
        cz4Var2.i(searchResultListFragment, rd5Var);
        cz4Var3.i(searchResultListFragment, rd5Var);
    }

    public static final void o(kx4 kx4Var, String str) {
        cr3.f(kx4Var, "this$0");
        cr3.f(str, "it");
        kx4Var.a.k5();
        kx4Var.a.O5();
        kx4Var.p();
        Context context = kx4Var.a.getContext();
        if (z35.B(kx4Var.a.getContext())) {
            if (!kx4Var.a.o3().u()) {
                boolean z = false;
                kx4Var.a.P5(false);
                gu4 o3 = kx4Var.a.o3();
                RecyclerView w3 = kx4Var.a.w3();
                if (w3 != null) {
                    z = w3.isComputingLayout();
                }
                o3.r(true, z);
                kx4Var.a.E0();
                return;
            }
            return;
        }
        q48.l(context, R.string.network_check_tips);
    }

    @Override // o.wf3
    public RecyclerView.LayoutManager a(Context context) {
        cr3.f(context, "context");
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 1);
        exposureGridLayoutManager.setSpanSizeLookup(new b());
        return exposureGridLayoutManager;
    }

    @Override // o.wf3
    public Card b(SearchResult.Entity entity) {
        cr3.f(entity, "entity");
        return j().b(entity);
    }

    @Override // o.wf3
    public void c(View view, RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        wf3.a.a(this, view, recyclerView, adapter);
    }

    @Override // o.wf3
    public void d(boolean z) {
        j().d(z);
    }

    @Override // o.wf3
    public rx.c e(th3 th3Var, String str, String str2, String str3) {
        cr3.f(th3Var, "engine");
        return j().e(th3Var, str, (String) this.f.f(), (String) this.g.f());
    }

    @Override // o.wf3
    public void f(List list, boolean z, boolean z2, int i) {
        cr3.f(list, "cards");
        j().f(list, z, z2, i);
    }

    @Override // o.wf3
    public List g(List list, boolean z) {
        cr3.f(list, "cards");
        return i(list);
    }

    public final List i(List list) {
        if (b07.a.d() && !this.k && !ru0.c(list)) {
            ArrayList arrayList = new ArrayList();
            Card build = new Card.Builder().cardId(30004).build();
            cr3.e(build, "Builder().cardId(CardId.…H_CONDITION_CARD).build()");
            arrayList.add(build);
            arrayList.addAll(list);
            this.k = true;
            return arrayList;
        }
        return list;
    }

    public final wf3 j() {
        String str = (String) this.e.f();
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1903875447) {
                if (hashCode != 465436452) {
                    if (hashCode == 894001516 && str.equals("search_channel")) {
                        if (this.i == null) {
                            this.i = new nw6(this.b, this.c, this.d);
                        }
                        nw6 nw6Var = this.i;
                        cr3.c(nw6Var);
                        return nw6Var;
                    }
                } else if (str.equals("search_video")) {
                    if (this.j == null) {
                        this.j = new k07(this.a, this.b, this.d);
                    }
                    k07 k07Var = this.j;
                    cr3.c(k07Var);
                    return k07Var;
                }
            } else if (str.equals("search_playlist")) {
                if (this.h == null) {
                    this.h = new wy6(this.a, this.b, this.c, this.d);
                }
                wy6 wy6Var = this.h;
                cr3.c(wy6Var);
                return wy6Var;
            }
        }
        cz4 cz4Var = this.e;
        throw new IllegalArgumentException("illegal search type = " + cz4Var);
    }

    public final cz4 k() {
        return this.g;
    }

    public final SearchResultListFragment l() {
        return this.a;
    }

    public final cz4 m() {
        return this.e;
    }

    public final cz4 n() {
        return this.f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
        r5.a.o3().H(r2, null, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            r5 = this;
            com.snaptube.search.view.SearchResultListFragment r0 = r5.a
            o.gu4 r0 = r0.o3()
            java.util.List r0 = r0.t()
            boolean r1 = o.ru0.c(r0)
            if (r1 == 0) goto L11
            return
        L11:
            int r1 = r0.size()
            r2 = 0
        L16:
            if (r2 >= r1) goto L55
            java.lang.Object r3 = r0.get(r2)
            com.wandoujia.em.common.protomodel.Card r3 = (com.wandoujia.em.common.protomodel.Card) r3
            java.lang.Integer r3 = r3.cardId
            if (r3 != 0) goto L23
            goto L2b
        L23:
            int r3 = r3.intValue()
            r4 = 9
            if (r3 == r4) goto L56
        L2b:
            java.lang.Object r3 = r0.get(r2)
            com.wandoujia.em.common.protomodel.Card r3 = (com.wandoujia.em.common.protomodel.Card) r3
            java.lang.Integer r3 = r3.cardId
            if (r3 != 0) goto L36
            goto L3e
        L36:
            int r3 = r3.intValue()
            r4 = 11
            if (r3 == r4) goto L56
        L3e:
            java.lang.Object r3 = r0.get(r2)
            com.wandoujia.em.common.protomodel.Card r3 = (com.wandoujia.em.common.protomodel.Card) r3
            java.lang.Integer r3 = r3.cardId
            if (r3 != 0) goto L49
            goto L52
        L49:
            int r3 = r3.intValue()
            r4 = 10
            if (r3 != r4) goto L52
            goto L56
        L52:
            int r2 = r2 + 1
            goto L16
        L55:
            r2 = -1
        L56:
            if (r2 < 0) goto L63
            com.snaptube.search.view.SearchResultListFragment r0 = r5.a
            o.gu4 r0 = r0.o3()
            r1 = 0
            r3 = 1
            r0.H(r2, r1, r3)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.kx4.p():void");
    }
}
