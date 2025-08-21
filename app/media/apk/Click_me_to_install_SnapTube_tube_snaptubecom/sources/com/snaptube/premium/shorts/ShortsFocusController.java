package com.snaptube.premium.shorts;

import android.os.Handler;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.i24;
import o.j24;
import o.j58;
import o.nf1;
import o.q18;
import o.ra3;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0005*\u0004!%(+\u0018\u0000 .2\u00020\u0001:\u0001\u0012B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010)R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,¨\u0006/"}, d2 = {"Lcom/snaptube/premium/shorts/ShortsFocusController;", "Lo/i24;", "Lo/j24;", "lifecycleOwner", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/h;", "snapHelper", "<init>", "(Lo/j24;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/h;)V", "Lo/dd8;", "i", "()V", "g", "Landroid/view/View;", "focusView", h.a, "(Landroid/view/View;)V", "a", "Lo/j24;", "b", "Landroidx/recyclerview/widget/RecyclerView;", com.snaptube.player_guide.c.a, "Landroidx/recyclerview/widget/h;", "", "", "d", "Ljava/util/List;", "callbacks", "Lo/ra3;", "e", "Lo/ra3;", "focusedMediaContainer", "com/snaptube/premium/shorts/ShortsFocusController$lifecycleObserver$1", f.c, "Lcom/snaptube/premium/shorts/ShortsFocusController$lifecycleObserver$1;", "lifecycleObserver", "com/snaptube/premium/shorts/ShortsFocusController$b", "Lcom/snaptube/premium/shorts/ShortsFocusController$b;", "pagerSnapCallback", "com/snaptube/premium/shorts/ShortsFocusController$d", "Lcom/snaptube/premium/shorts/ShortsFocusController$d;", "recyclerViewScrollListener", "com/snaptube/premium/shorts/ShortsFocusController$c", "Lcom/snaptube/premium/shorts/ShortsFocusController$c;", "recyclerViewAdapterObserver", "j", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nShortsFocusController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortsFocusController.kt\ncom/snaptube/premium/shorts/ShortsFocusController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,174:1\n1855#2,2:175\n1855#2,2:177\n8#3:179\n*S KotlinDebug\n*F\n+ 1 ShortsFocusController.kt\ncom/snaptube/premium/shorts/ShortsFocusController\n*L\n120#1:175,2\n130#1:177,2\n132#1:179\n*E\n"})
/* loaded from: classes4.dex */
public final class ShortsFocusController implements i24 {
    public static final a j = new a(null);
    public final j24 a;
    public final RecyclerView b;
    public final androidx.recyclerview.widget.h c;
    public final List d;
    public ra3 e;
    public final ShortsFocusController$lifecycleObserver$1 f;
    public final b g;
    public final d h;
    public final c i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final ShortsFocusController a(j24 j24Var, RecyclerView recyclerView, androidx.recyclerview.widget.h hVar) {
            cr3.f(j24Var, "lifecycleOwner");
            cr3.f(recyclerView, "recyclerView");
            cr3.f(hVar, "snapHelper");
            return new ShortsFocusController(j24Var, recyclerView, hVar, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements h.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.h.c
        public void a(int i) {
            if (i == 0 && ShortsFocusController.this.e != null) {
                j58.a(null);
            }
        }

        @Override // androidx.recyclerview.widget.h.c
        public void b(View view) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            ShortsFocusController.this.h(view);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends RecyclerView.i {

        /* loaded from: classes4.dex */
        public static final class a implements Runnable {
            public final /* synthetic */ ShortsFocusController a;

            public a(ShortsFocusController shortsFocusController) {
                this.a = shortsFocusController;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (ViewCompat.isAttachedToWindow(this.a.b)) {
                    this.a.g();
                }
            }
        }

        /* loaded from: classes4.dex */
        public static final class b implements Runnable {
            public final /* synthetic */ ShortsFocusController a;

            public b(ShortsFocusController shortsFocusController) {
                this.a = shortsFocusController;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (ViewCompat.isAttachedToWindow(this.a.b)) {
                    this.a.g();
                }
            }
        }

        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            Handler handler = q18.a;
            cr3.e(handler, "handler");
            handler.postDelayed(new a(ShortsFocusController.this), 20L);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            Handler handler = q18.a;
            cr3.e(handler, "handler");
            handler.postDelayed(new b(ShortsFocusController.this), 20L);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends RecyclerView.q {
        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            cr3.f(recyclerView, "recyclerView");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            cr3.f(recyclerView, "recyclerView");
        }
    }

    public /* synthetic */ ShortsFocusController(j24 j24Var, RecyclerView recyclerView, androidx.recyclerview.widget.h hVar, nf1 nf1Var) {
        this(j24Var, recyclerView, hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        this.b.removeOnScrollListener(this.h);
        RecyclerView.Adapter adapter = this.b.getAdapter();
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.i);
        }
        this.c.C(this.g);
        this.e = null;
    }

    public final void g() {
        RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View g = this.c.g((LinearLayoutManager) layoutManager);
        if (g == null) {
            return;
        }
        h(g);
    }

    public final void h(View view) {
        ShortsPlayViewHolder shortsPlayViewHolder;
        RecyclerView.a0 childViewHolder = this.b.getChildViewHolder(view);
        if (childViewHolder instanceof ShortsPlayViewHolder) {
            shortsPlayViewHolder = (ShortsPlayViewHolder) childViewHolder;
        } else {
            shortsPlayViewHolder = null;
        }
        if (shortsPlayViewHolder == null || shortsPlayViewHolder.getAdapterPosition() == -1 || cr3.a(this.e, shortsPlayViewHolder)) {
            return;
        }
        Iterator it2 = this.d.iterator();
        if (!it2.hasNext()) {
            shortsPlayViewHolder.g2(true);
            shortsPlayViewHolder.Y1(0);
            this.e = shortsPlayViewHolder;
            Iterator it3 = this.d.iterator();
            if (!it3.hasNext()) {
                if (this.c.z() == 0 && this.e != null) {
                    j58.a(null);
                    return;
                }
                return;
            }
            j58.a(it3.next());
            throw null;
        }
        j58.a(it2.next());
        shortsPlayViewHolder.getAdapterPosition();
        throw null;
    }

    public ShortsFocusController(j24 j24Var, RecyclerView recyclerView, androidx.recyclerview.widget.h hVar) {
        this.a = j24Var;
        this.b = recyclerView;
        this.c = hVar;
        this.d = new ArrayList();
        ShortsFocusController$lifecycleObserver$1 shortsFocusController$lifecycleObserver$1 = new ShortsFocusController$lifecycleObserver$1(this);
        this.f = shortsFocusController$lifecycleObserver$1;
        b bVar = new b();
        this.g = bVar;
        d dVar = new d();
        this.h = dVar;
        c cVar = new c();
        this.i = cVar;
        recyclerView.addOnScrollListener(dVar);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(cVar);
        }
        j24Var.getLifecycle().a(shortsFocusController$lifecycleObserver$1);
        hVar.x(bVar);
    }
}
