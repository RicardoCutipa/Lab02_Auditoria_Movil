package com.snaptube.premium.playback.window;

import android.content.Intent;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.playback.window.SimilarVideosProvider;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bf7;
import o.cr3;
import o.li0;
import o.nf1;
import o.p34;
import o.vu0;
import o.vu2;
import o.w3;
import o.w93;
import o.wq7;
/* loaded from: classes4.dex */
public final class SimilarVideosProvider implements w93 {
    public static final a h = new a(null);
    public final String a;
    public p34 b;
    public final String c;
    public int d;
    public final ArrayList e;
    public String f;
    public boolean g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SimilarVideosProvider(String str) {
        cr3.f(str, "url");
        this.a = str;
        this.c = SimilarVideosProvider.class.getSimpleName();
        this.e = new ArrayList();
        this.g = true;
        p34 o2 = PhoenixApplication.B().b().o();
        cr3.e(o2, "getInstance().userComponent.listDataSource()");
        this.b = o2;
    }

    public static final void i(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // o.x93
    public boolean a() {
        return false;
    }

    @Override // o.x93
    public bf7 b() {
        return null;
    }

    @Override // o.x93
    public rx.c c(boolean z) {
        if (!this.g && this.d >= this.e.size()) {
            return rx.c.A();
        }
        int i = this.d;
        if (i < this.e.size()) {
            this.d++;
        }
        if (i < this.e.size() - 1) {
            return rx.c.A();
        }
        rx.c d = this.b.d(this.a, this.f, 5, false, CacheControl.NORMAL);
        if (d != null) {
            final SimilarVideosProvider$getDetailList$1 similarVideosProvider$getDetailList$1 = new SimilarVideosProvider$getDetailList$1(this);
            return d.w(new w3() { // from class: o.pa7
                @Override // o.w3
                public final void call(Object obj) {
                    SimilarVideosProvider.i(vu2.this, obj);
                }
            });
        }
        return null;
    }

    @Override // o.x93
    public void clear() {
        this.d = 0;
        this.e.clear();
        this.f = null;
        this.g = true;
    }

    @Override // o.x93
    public void d() {
    }

    @Override // o.rh3
    public String e() {
        return this.a;
    }

    @Override // o.x93
    public void f(Intent intent) {
    }

    public final void j(ListPageResponse listPageResponse) {
        boolean z;
        String str = listPageResponse.nextOffset;
        this.f = str;
        if (str != null) {
            z = !wq7.A(str);
        } else {
            z = false;
        }
        this.g = z;
        ArrayList arrayList = this.e;
        List<Card> list = listPageResponse.card;
        if (list == null) {
            list = vu0.j();
        }
        arrayList.addAll(list);
        ProductionEnv.debugLog(this.c, "Fetched page, hasNextPage: " + this.g + ", nextOffset: " + this.f + ", card size: " + this.e.size());
    }

    @Override // o.rh3
    public Card r() {
        String str;
        Card card = (Card) CollectionsKt___CollectionsKt.b0(this.e, this.d);
        String str2 = this.c;
        int i = this.d;
        if (card != null) {
            str = li0.e(card);
        } else {
            str = null;
        }
        ProductionEnv.debugLog(str2, "Next card's index: " + i + ", title: " + str);
        return card;
    }
}
