package o;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.util.ProductionEnv;
import o.mk3;
/* loaded from: classes3.dex */
public final class mk3 {
    public static final a j = new a(null);
    public final RecyclerView a;
    public final AppBarLayout b;
    public final c c;
    public final int d;
    public final int e;
    public int f;
    public final e g;
    public final AppBarLayout.d h;
    public final d i;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(RecyclerView recyclerView) {
            lb3 lb3Var;
            if (recyclerView == null) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
                return;
            }
            while (true) {
                RecyclerView.a0 findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                if (findViewHolderForAdapterPosition instanceof lb3) {
                    lb3Var = (lb3) findViewHolderForAdapterPosition;
                } else {
                    lb3Var = null;
                }
                if (lb3Var != null) {
                    lb3Var.l();
                    ProductionEnv.debugLog("ImmerseController", "recyclerView clearStickyFocus position = " + findFirstVisibleItemPosition);
                }
                if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                    findFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }

        public final void b(RecyclerView recyclerView, int i) {
            RecyclerView.LayoutManager layoutManager;
            LinearLayoutManager linearLayoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            }
            if (linearLayoutManager == null) {
                return;
            }
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
                return;
            }
            while (true) {
                RecyclerView.a0 findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                if (findFirstVisibleItemPosition == i && (findViewHolderForAdapterPosition instanceof lb3)) {
                    ((lb3) findViewHolderForAdapterPosition).E();
                    ProductionEnv.debugLog("ImmerseController", "makePositionHasStickyFocus, setStickyFocus position = " + findFirstVisibleItemPosition);
                    if (findViewHolderForAdapterPosition instanceof jb3) {
                        ((jb3) findViewHolderForAdapterPosition).u();
                    }
                }
                if (findFirstVisibleItemPosition != i && (findViewHolderForAdapterPosition instanceof lb3)) {
                    ((lb3) findViewHolderForAdapterPosition).l();
                    ProductionEnv.debugLog("ImmerseController", "makePositionHasStickyFocus, clearStickyFocus position = " + findFirstVisibleItemPosition);
                    if (findViewHolderForAdapterPosition instanceof jb3) {
                        ((jb3) findViewHolderForAdapterPosition).g();
                    }
                }
                if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                    findFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends androidx.recyclerview.widget.m {
        public final RecyclerView q;
        public final int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RecyclerView recyclerView, int i) {
            super(recyclerView.getContext());
            cr3.f(recyclerView, "recyclerView");
            this.q = recyclerView;
            this.r = i;
        }

        @Override // androidx.recyclerview.widget.m, androidx.recyclerview.widget.RecyclerView.w
        public void n() {
            super.n();
            mk3.j.a(this.q);
        }

        @Override // androidx.recyclerview.widget.m
        public int s(int i, int i2, int i3, int i4, int i5) {
            return (i3 - i) + this.r;
        }

        @Override // androidx.recyclerview.widget.m
        public int w(int i) {
            return 300;
        }

        @Override // androidx.recyclerview.widget.m
        public int x(int i) {
            return (int) (super.x(i) * 2.5d);
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        boolean a(int i);
    }

    /* loaded from: classes3.dex */
    public static final class d extends RecyclerView.i {
        public d() {
            mk3.this = r1;
        }

        public static final void j(mk3 mk3Var) {
            cr3.f(mk3Var, "this$0");
            mk3.f(mk3Var, 0, 0, 1, null);
        }

        public static final void k(mk3 mk3Var) {
            cr3.f(mk3Var, "this$0");
            mk3Var.j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView g = mk3.this.g();
            final mk3 mk3Var = mk3.this;
            g.postDelayed(new Runnable() { // from class: o.ok3
                @Override // java.lang.Runnable
                public final void run() {
                    mk3.d.j(mk3.this);
                }
            }, 20L);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            super.d(i, i2);
            RecyclerView g = mk3.this.g();
            final mk3 mk3Var = mk3.this;
            g.post(new Runnable() { // from class: o.nk3
                @Override // java.lang.Runnable
                public final void run() {
                    mk3.d.k(mk3.this);
                }
            });
        }
    }

    /* loaded from: classes3.dex */
    public static final class e extends RecyclerView.q {
        public e() {
            mk3.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            cr3.f(recyclerView, "recyclerView");
            ProductionEnv.debugLog("ImmerseController", "onScrollStatedChanged, newState = " + i);
            mk3.f(mk3.this, 0, 0, 3, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            cr3.f(recyclerView, "recyclerView");
            mk3.this.h();
        }
    }

    public mk3(RecyclerView recyclerView, AppBarLayout appBarLayout, c cVar) {
        cr3.f(recyclerView, "recyclerView");
        cr3.f(cVar, "immerseListCallback");
        this.a = recyclerView;
        this.b = appBarLayout;
        this.c = cVar;
        this.d = ib8.d(recyclerView.getContext());
        this.e = ib8.c(recyclerView.getContext());
        e eVar = new e();
        this.g = eVar;
        AppBarLayout.d dVar = new AppBarLayout.d() { // from class: o.lk3
            @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
            public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                mk3.i(mk3.this, appBarLayout2, i);
            }
        };
        this.h = dVar;
        d dVar2 = new d();
        this.i = dVar2;
        recyclerView.setItemAnimator(new mj(false, false, false, 6, null));
        recyclerView.addOnScrollListener(eVar);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(dVar2);
        }
        if (appBarLayout != null) {
            appBarLayout.b(dVar);
        }
    }

    public static /* synthetic */ void f(mk3 mk3Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 2;
        }
        mk3Var.e(i, i2);
    }

    public static final void i(mk3 mk3Var, AppBarLayout appBarLayout, int i) {
        cr3.f(mk3Var, "this$0");
        mk3Var.h();
        if (i == 0 && mk3Var.f < 0 && mk3Var.a.getScrollState() == 2) {
            f(mk3Var, 2, 0, 2, null);
        }
        mk3Var.f = i;
    }

    public final int d() {
        lb3 lb3Var;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition == findLastVisibleItemPosition) {
            return findFirstVisibleItemPosition;
        }
        if (findFirstVisibleItemPosition > findLastVisibleItemPosition) {
            return -1;
        }
        int i = -1;
        while (true) {
            RecyclerView.a0 findViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
            if (findViewHolderForAdapterPosition instanceof lb3) {
                lb3Var = (lb3) findViewHolderForAdapterPosition;
            } else {
                lb3Var = null;
            }
            if (lb3Var != null) {
                if (!lb3Var.r(this.d, this.e)) {
                    lb3Var.l();
                    ProductionEnv.debugLog("ImmerseController", "findFocusPosition, clearStickyFocus position = " + findFirstVisibleItemPosition);
                } else {
                    if (i == -1) {
                        ProductionEnv.debugLog("ImmerseController", "findFocusPosition, randomly pick one position = " + findFirstVisibleItemPosition);
                    } else if (lb3Var.G()) {
                        ProductionEnv.debugLog("ImmerseController", "findFocusPosition, found StickyFocus position = " + findFirstVisibleItemPosition);
                    }
                    i = findFirstVisibleItemPosition;
                }
            }
            if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                findFirstVisibleItemPosition++;
            } else {
                return i;
            }
        }
    }

    public final void e(int i, int i2) {
        int d2;
        ic3 ic3Var;
        if (this.a.getScrollState() != i) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || (d2 = d()) == -1 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.a0 findViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
            if (findViewHolderForAdapterPosition instanceof ic3) {
                ic3Var = (ic3) findViewHolderForAdapterPosition;
            } else {
                ic3Var = null;
            }
            if (ic3Var != null) {
                if (findFirstVisibleItemPosition != d2 && ic3Var.V0()) {
                    ic3Var.e0();
                }
                if (findFirstVisibleItemPosition == d2) {
                    if (this.c.a(d2)) {
                        ic3Var.Y1(i2);
                    }
                    int scrollState = this.a.getScrollState();
                    boolean a2 = this.c.a(d2);
                    ProductionEnv.debugLog("ImmerseController", "findFocusPositionAndPlay, i = " + findFirstVisibleItemPosition + "  recyclerView.scrollState = " + scrollState + "  canPlay = " + a2);
                }
            }
            if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                findFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public final RecyclerView g() {
        return this.a;
    }

    public final void h() {
        int d2;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || (d2 = d()) == -1 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.a0 findViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
            if (findFirstVisibleItemPosition != d2 && (findViewHolderForAdapterPosition instanceof jb3)) {
                ((jb3) findViewHolderForAdapterPosition).g();
            }
            if (findFirstVisibleItemPosition == d2 && (findViewHolderForAdapterPosition instanceof jb3)) {
                ((jb3) findViewHolderForAdapterPosition).u();
            }
            if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                findFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public final void j() {
        lb3 lb3Var;
        RecyclerView.LayoutManager layoutManager = this.a.getLayoutManager();
        cr3.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (findFirstVisibleItemPosition < 0 || findLastVisibleItemPosition < 0 || findFirstVisibleItemPosition > findLastVisibleItemPosition) {
            return;
        }
        while (true) {
            RecyclerView.a0 findViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
            if (findViewHolderForAdapterPosition instanceof lb3) {
                lb3Var = (lb3) findViewHolderForAdapterPosition;
            } else {
                lb3Var = null;
            }
            if (lb3Var != null && lb3Var.G()) {
                b bVar = new b(this.a, (int) (this.e * 0.33f * 0.75f));
                bVar.p(findFirstVisibleItemPosition);
                linearLayoutManager.startSmoothScroll(bVar);
                return;
            } else if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                findFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public final void k() {
        RecyclerView.Adapter adapter = this.a.getAdapter();
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.i);
        }
        this.a.removeOnScrollListener(this.g);
        AppBarLayout appBarLayout = this.b;
        if (appBarLayout != null) {
            appBarLayout.p(this.h);
        }
    }
}
