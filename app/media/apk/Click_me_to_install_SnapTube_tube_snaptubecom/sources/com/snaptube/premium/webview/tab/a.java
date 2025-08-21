package com.snaptube.premium.webview.tab;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import com.snaptube.premium.R;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.ad0;
import o.cr3;
import o.gi7;
import o.i70;
import o.jk1;
import o.kw7;
import o.nf1;
import o.sw7;
import o.tw7;
import o.vv7;
/* loaded from: classes4.dex */
public final class a implements sw7 {
    public static final C0447a g = new C0447a(null);
    public Context a;
    public int b;
    public View c;
    public RecyclerView d;
    public View e;
    public kw7 f;

    /* renamed from: com.snaptube.premium.webview.tab.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0447a {
        public C0447a() {
        }

        public final a a(Context context, int i) {
            cr3.f(context, "context");
            return new a(context, i);
        }

        public /* synthetic */ C0447a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
            a.this.m(null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends RecyclerView.i {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            a.this.n();
        }
    }

    public a(Context context, int i) {
        cr3.f(context, "context");
        this.a = context;
        this.b = i;
    }

    @Override // o.sw7
    public RecyclerView a() {
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            cr3.w("recyclerView");
            return null;
        }
        return recyclerView;
    }

    @Override // o.sw7
    public RecyclerView.Adapter b() {
        kw7 kw7Var = this.f;
        if (kw7Var == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            return null;
        }
        return kw7Var;
    }

    @Override // o.sw7
    public void c() {
        View view = this.c;
        if (view == null) {
            cr3.w("rootView");
            view = null;
        }
        Activity j = vv7.j(view);
        if (j != null) {
            j.finish();
        }
    }

    public final void f() {
        if (l()) {
            i70.a.c();
            ad0.k("from_tabs_manage");
            return;
        }
        i70.a.b();
        ad0.l("from_tabs_manage");
    }

    public final void g() {
        if (l()) {
            i70.a.j();
        } else {
            i70.a.k();
        }
        ad0.e();
    }

    public final View h() {
        View findViewByPosition;
        if (this.d == null) {
            return null;
        }
        i70 i70Var = i70.a;
        if (i70Var.m() == null) {
            return null;
        }
        tw7 m = i70Var.m();
        cr3.c(m);
        if (m.D1() != l()) {
            return null;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            cr3.w("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (findViewByPosition = layoutManager.findViewByPosition(i70Var.q())) == null) {
            return null;
        }
        return findViewByPosition.findViewById(R.id.thumbnail);
    }

    public final int i() {
        return this.b;
    }

    public final View j() {
        View view = this.c;
        if (view == null) {
            cr3.w("rootView");
            return null;
        }
        return view;
    }

    public final void k() {
        RecyclerView recyclerView = null;
        View inflate = LayoutInflater.from(this.a).inflate(R.layout.layout_web_tabs_content, (ViewGroup) null);
        cr3.e(inflate, "from(context).inflate(R.…t_web_tabs_content, null)");
        this.c = inflate;
        if (inflate == null) {
            cr3.w("rootView");
            inflate = null;
        }
        inflate.addOnAttachStateChangeListener(new b());
        View view = this.c;
        if (view == null) {
            cr3.w("rootView");
            view = null;
        }
        View findViewById = view.findViewById(R.id.recycler);
        cr3.e(findViewById, "rootView.findViewById(R.id.recycler)");
        RecyclerView recyclerView2 = (RecyclerView) findViewById;
        this.d = recyclerView2;
        if (recyclerView2 == null) {
            cr3.w("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new GridLayoutManager(this.a, 2));
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 == null) {
            cr3.w("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.addItemDecoration(new gi7(2, jk1.a(this.a, 12.0f), true, true, false));
        RecyclerView recyclerView4 = this.d;
        if (recyclerView4 == null) {
            cr3.w("recyclerView");
            recyclerView4 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView4.getItemAnimator();
        cr3.d(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.DefaultItemAnimator");
        ((f) itemAnimator).W(false);
        Activity i = vv7.i(this.a);
        cr3.e(i, "getActivityFromContext(context)");
        kw7 kw7Var = new kw7(i, l());
        this.f = kw7Var;
        kw7Var.registerAdapterDataObserver(new c());
        RecyclerView recyclerView5 = this.d;
        if (recyclerView5 == null) {
            cr3.w("recyclerView");
            recyclerView5 = null;
        }
        kw7 kw7Var2 = this.f;
        if (kw7Var2 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
            kw7Var2 = null;
        }
        recyclerView5.setAdapter(kw7Var2);
        m(this);
        RecyclerView recyclerView6 = this.d;
        if (recyclerView6 == null) {
            cr3.w("recyclerView");
        } else {
            recyclerView = recyclerView6;
        }
        recyclerView.scrollToPosition(i70.a.q());
        n();
    }

    public final boolean l() {
        if (i() == 2) {
            return true;
        }
        return false;
    }

    public final void m(sw7 sw7Var) {
        if (l()) {
            i70.a.F(sw7Var);
        } else {
            i70.a.H(sw7Var);
        }
    }

    public final void n() {
        View view;
        if (!vv7.U(vv7.i(this.a))) {
            return;
        }
        kw7 kw7Var = null;
        if (this.e == null) {
            View view2 = this.c;
            if (view2 == null) {
                cr3.w("rootView");
                view2 = null;
            }
            ViewStub viewStub = (ViewStub) view2.findViewById(R.id.empty_stubview);
            if (viewStub != null) {
                view = viewStub.inflate();
            } else {
                view = null;
            }
            this.e = view;
        }
        kw7 kw7Var2 = this.f;
        if (kw7Var2 == null) {
            cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
        } else {
            kw7Var = kw7Var2;
        }
        if (kw7Var.getItemCount() > 0) {
            View view3 = this.e;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        View view4 = this.e;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }
}
