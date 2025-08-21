package com.snaptube.search.view.provider;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.app.d;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchResultListFragment;
import com.snaptube.search.view.provider.SearchVideoWithTagsProvider;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.b;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.ei0;
import o.fb1;
import o.gu4;
import o.i14;
import o.im6;
import o.jv2;
import o.k07;
import o.ma8;
import o.nf1;
import o.p34;
import o.qu2;
import o.th3;
import o.tu2;
import o.vu2;
import o.wf3;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes4.dex */
public final class SearchVideoWithTagsProvider implements wf3 {
    public static final a i = new a(null);
    public static final Card j;
    public final SearchResultListFragment a;
    public final String b;
    public final String c;
    public final k07 d;
    public final String e;
    public Card f;
    public p34 g;
    public final i14 h;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final wf3 a(SearchResultListFragment searchResultListFragment, String str, String str2) {
            cr3.f(searchResultListFragment, "fragment");
            cr3.f(str, "query");
            cr3.f(str2, "from");
            return new SearchVideoWithTagsProvider(searchResultListFragment, str, str2, new k07(searchResultListFragment, str, str2), null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        Card build = new Card.Builder().cardId(-1).build();
        cr3.e(build, "Builder().cardId(CardId.INVALID_CARD).build()");
        j = build;
    }

    public /* synthetic */ SearchVideoWithTagsProvider(SearchResultListFragment searchResultListFragment, String str, String str2, k07 k07Var, nf1 nf1Var) {
        this(searchResultListFragment, str, str2, k07Var);
    }

    public static final wf3 o(SearchResultListFragment searchResultListFragment, String str, String str2) {
        return i.a(searchResultListFragment, str, str2);
    }

    public static final SearchResult p(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (SearchResult) jv2Var.invoke(obj, obj2);
    }

    public static final Boolean u(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final Card v(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Card) vu2Var.invoke(obj);
    }

    @Override // o.wf3
    public RecyclerView.LayoutManager a(Context context) {
        cr3.f(context, "context");
        return this.d.a(context);
    }

    @Override // o.wf3
    public Card b(SearchResult.Entity entity) {
        cr3.f(entity, "entity");
        return this.d.b(entity);
    }

    @Override // o.wf3
    public void c(View view, RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(recyclerView, "recyclerView");
        cr3.f(adapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        this.d.c(view, recyclerView, adapter);
    }

    @Override // o.wf3
    public void d(boolean z) {
        this.d.d(z);
    }

    @Override // o.wf3
    public c e(th3 th3Var, String str, String str2, String str3) {
        cr3.f(th3Var, "engine");
        if (r() && this.f == null && (str == null || str.length() == 0)) {
            c t = t();
            c e = this.d.e(th3Var, str, str2, str3);
            final SearchVideoWithTagsProvider$createObservable$1 searchVideoWithTagsProvider$createObservable$1 = new SearchVideoWithTagsProvider$createObservable$1(this);
            c S0 = c.S0(t, e, new qu2() { // from class: o.r07
                @Override // o.qu2
                public final Object a(Object obj, Object obj2) {
                    SearchResult p;
                    p = SearchVideoWithTagsProvider.p(jv2.this, obj, obj2);
                    return p;
                }
            });
            cr3.e(S0, "{\n        Observable.zip…mbineMultiResult)\n      }");
            return S0;
        }
        return this.d.e(th3Var, str, str2, str3);
    }

    @Override // o.wf3
    public void f(List list, boolean z, boolean z2, int i2) {
        List t;
        cr3.f(list, "cards");
        this.d.f(list, z, z2, i2);
        gu4 o3 = this.a.o3();
        if (o3 == null || (t = o3.t()) == null) {
            return;
        }
        Pair q = q(t);
        int intValue = ((Number) q.component1()).intValue();
        Card card = (Card) q.component2();
        if (intValue != 0 && intValue != -1) {
            o3.z(card);
            o3.k(0, card);
        }
    }

    @Override // o.wf3
    public List g(List list, boolean z) {
        Card card;
        cr3.f(list, "cards");
        List g = this.d.g(list, z);
        if (z && ma8.l(g) && (card = this.f) != null && !cr3.a(card, j)) {
            g.add(0, card);
        }
        return g;
    }

    public final SearchResult n(Card card, SearchResult searchResult) {
        this.f = card;
        return searchResult;
    }

    public final Pair q(List list) {
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            int i3 = i2 + 1;
            Card card = (Card) it2.next();
            Integer num = card.cardId;
            if (num != null && num.intValue() == 27) {
                return new Pair(Integer.valueOf(i2), card);
            }
            Integer num2 = card.cardId;
            if (num2 != null && num2.intValue() == 9) {
                return new Pair(-1, null);
            }
            i2 = i3;
        }
        return new Pair(-1, null);
    }

    public final boolean r() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public final Card s(ListPageResponse listPageResponse) {
        Card k = ei0.x().w(27).B(listPageResponse.card).k();
        cr3.e(k, "newBuilder()\n        .ca…se.card)\n        .build()");
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final rx.c t() {
        /*
            r6 = this;
            o.p34 r0 = r6.g
            java.lang.String r1 = r6.e
            r4 = 0
            com.snaptube.mixed_list.data.CacheControl r5 = com.snaptube.mixed_list.data.CacheControl.NORMAL
            r2 = 0
            r3 = 15
            rx.c r0 = r0.d(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L42
            com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1 r1 = new o.vu2() { // from class: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1
                static {
                    /*
                        com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1 r0 = new com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT  (r0 I:com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1) com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1.INSTANCE com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1.<init>():void");
                }

                @Override // o.vu2
                public final java.lang.Boolean invoke(com.wandoujia.em.common.protomodel.ListPageResponse r3) {
                    /*
                        r2 = this;
                        java.util.List<com.wandoujia.em.common.protomodel.Card> r3 = r3.card
                        r0 = 0
                        if (r3 == 0) goto Le
                        boolean r3 = r3.isEmpty()
                        r1 = 1
                        r3 = r3 ^ r1
                        if (r3 != r1) goto Le
                        r0 = 1
                    Le:
                        java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1.invoke(com.wandoujia.em.common.protomodel.ListPageResponse):java.lang.Boolean");
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        com.wandoujia.em.common.protomodel.ListPageResponse r1 = (com.wandoujia.em.common.protomodel.ListPageResponse) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            o.s07 r2 = new o.s07
            r2.<init>()
            rx.c r0 = r0.C(r2)
            if (r0 == 0) goto L42
            com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$2 r1 = new com.snaptube.search.view.provider.SearchVideoWithTagsProvider$requestRelatedTags$2
            r1.<init>(r6)
            o.t07 r2 = new o.t07
            r2.<init>()
            rx.c r0 = r0.S(r2)
            if (r0 == 0) goto L42
            com.wandoujia.em.common.protomodel.Card r1 = com.snaptube.search.view.provider.SearchVideoWithTagsProvider.j
            rx.c r0 = r0.p(r1)
            if (r0 == 0) goto L42
            com.snaptube.search.view.SearchResultListFragment r1 = r6.a
            com.trello.rxlifecycle.android.FragmentEvent r2 = com.trello.rxlifecycle.android.FragmentEvent.DESTROY_VIEW
            o.m24 r1 = r1.B2(r2)
            rx.c r0 = r0.g(r1)
            goto L43
        L42:
            r0 = 0
        L43:
            if (r0 != 0) goto L50
            com.wandoujia.em.common.protomodel.Card r0 = com.snaptube.search.view.provider.SearchVideoWithTagsProvider.j
            rx.c r0 = rx.c.O(r0)
            java.lang.String r1 = "just(sEmptyCard)"
            o.cr3.e(r0, r1)
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.search.view.provider.SearchVideoWithTagsProvider.t():rx.c");
    }

    public SearchVideoWithTagsProvider(SearchResultListFragment searchResultListFragment, String str, String str2, k07 k07Var) {
        this.a = searchResultListFragment;
        this.b = str;
        this.c = str2;
        this.d = k07Var;
        this.h = b.b(new tu2() { // from class: com.snaptube.search.view.provider.SearchVideoWithTagsProvider$isRelatedTagsEnabled$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                SearchResultListFragment searchResultListFragment2;
                searchResultListFragment2 = SearchVideoWithTagsProvider.this.a;
                Bundle arguments = searchResultListFragment2.getArguments();
                return Boolean.valueOf(arguments != null ? arguments.getBoolean("show_related_tag", true) : true);
            }
        });
        p34 o2 = ((d) fb1.c(searchResultListFragment.getActivity())).o();
        cr3.e(o2, "getUserScopeInjector<Use…ctivity).listDataSource()");
        this.g = o2;
        this.e = String.valueOf(im6.d(str, null, null, 4, null));
    }
}
