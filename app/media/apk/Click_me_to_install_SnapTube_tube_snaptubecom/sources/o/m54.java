package o;

import android.view.View;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import androidx.fragment.app.Fragment;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class m54 {
    public static final a k = new a(null);
    public final cz4 a;
    public final tu2 b;
    public final tu2 c;
    public final int d;
    public View e;
    public View f;
    public View g;
    public j24 h;
    public boolean i;
    public tu2 j;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public m54(cz4 cz4Var, tu2 tu2Var, tu2 tu2Var2, int i) {
        cr3.f(cz4Var, "loadState");
        cr3.f(tu2Var, "retryCallback");
        this.a = cz4Var;
        this.b = tu2Var;
        this.c = tu2Var2;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o.m54 r6, o.s35 r7) {
        /*
            java.lang.String r0 = "this$0"
            o.cr3.f(r6, r0)
            r0 = 0
            if (r7 == 0) goto Ld
            com.snaptube.premium.movie.datasource.Status r1 = r7.c()
            goto Le
        Ld:
            r1 = r0
        Le:
            com.snaptube.premium.movie.datasource.Status r2 = com.snaptube.premium.movie.datasource.Status.END
            r3 = 0
            if (r1 == r2) goto L22
            if (r7 == 0) goto L1a
            com.snaptube.premium.movie.datasource.Status r1 = r7.c()
            goto L1b
        L1a:
            r1 = r0
        L1b:
            com.snaptube.premium.movie.datasource.Status r4 = com.snaptube.premium.movie.datasource.Status.SUCCESS
            if (r1 != r4) goto L20
            goto L22
        L20:
            r1 = 0
            goto L23
        L22:
            r1 = 1
        L23:
            r6.i = r1
            android.view.View r1 = r6.g
            r4 = 8
            if (r1 != 0) goto L2c
            goto L50
        L2c:
            boolean r5 = r6.j()
            if (r5 == 0) goto L4c
            o.s35$a r5 = o.s35.c
            o.s35 r5 = r5.a()
            boolean r5 = o.cr3.a(r7, r5)
            if (r5 != 0) goto L4c
            if (r7 == 0) goto L45
            com.snaptube.premium.movie.datasource.Status r5 = r7.c()
            goto L46
        L45:
            r5 = r0
        L46:
            if (r5 != r2) goto L49
            goto L4c
        L49:
            r2 = 8
            goto L4d
        L4c:
            r2 = 0
        L4d:
            r1.setVisibility(r2)
        L50:
            android.view.View r1 = r6.e
            if (r1 != 0) goto L5a
            java.lang.String r1 = "firstLoadingView"
            o.cr3.w(r1)
            r1 = r0
        L5a:
            o.s35$a r2 = o.s35.c
            o.s35 r2 = r2.b()
            boolean r2 = o.cr3.a(r7, r2)
            if (r2 == 0) goto L6d
            boolean r2 = r6.j()
            if (r2 == 0) goto L6d
            goto L6f
        L6d:
            r3 = 8
        L6f:
            r1.setVisibility(r3)
            if (r7 == 0) goto L78
            com.snaptube.premium.movie.datasource.Status r0 = r7.c()
        L78:
            com.snaptube.premium.movie.datasource.Status r7 = com.snaptube.premium.movie.datasource.Status.FAILED
            if (r0 != r7) goto L86
            boolean r7 = r6.j()
            if (r7 == 0) goto L86
            r6.l()
            goto L89
        L86:
            r6.d()
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.m54.f(o.m54, o.s35):void");
    }

    public static final void h(m54 m54Var, View view) {
        cr3.f(m54Var, "this$0");
        m54Var.i();
        m54Var.b.invoke();
    }

    public final boolean c() {
        return this.i;
    }

    public final void d() {
        g();
        View view = this.f;
        if (view == null) {
            cr3.w("noNetworkView");
            view = null;
        }
        view.setVisibility(8);
    }

    public final void e() {
        cz4 cz4Var = this.a;
        j24 j24Var = this.h;
        if (j24Var == null) {
            cr3.w("owner");
            j24Var = null;
        }
        cz4Var.i(j24Var, new rd5() { // from class: o.k54
            @Override // o.rd5
            public final void onChanged(Object obj) {
                m54.f(m54.this, (s35) obj);
            }
        });
    }

    public final void g() {
        View view = this.f;
        View view2 = null;
        if (view == null) {
            cr3.w("noNetworkView");
            view = null;
        }
        if (view instanceof ViewStub) {
            View view3 = this.f;
            if (view3 == null) {
                cr3.w("noNetworkView");
                view3 = null;
            }
            ((ViewStub) view3).setLayoutResource(this.d);
            View view4 = this.f;
            if (view4 == null) {
                cr3.w("noNetworkView");
                view4 = null;
            }
            View inflate = ((ViewStub) view4).inflate();
            cr3.e(inflate, "noNetworkView as ViewStub).inflate()");
            this.f = inflate;
            if (inflate == null) {
                cr3.w("noNetworkView");
            } else {
                view2 = inflate;
            }
            view2.setOnClickListener(new View.OnClickListener() { // from class: o.l54
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    m54.h(m54.this, view5);
                }
            });
        }
    }

    public final void i() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
        alphaAnimation.setDuration(160L);
        alphaAnimation.setFillAfter(false);
        View view = this.f;
        View view2 = null;
        if (view == null) {
            cr3.w("noNetworkView");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.f;
        if (view3 == null) {
            cr3.w("noNetworkView");
        } else {
            view2 = view3;
        }
        view2.startAnimation(alphaAnimation);
        tu2 tu2Var = this.j;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    public final boolean j() {
        tu2 tu2Var = this.c;
        if (tu2Var == null) {
            return !this.i;
        }
        return ((Boolean) tu2Var.invoke()).booleanValue();
    }

    public final void k(tu2 tu2Var) {
        cr3.f(tu2Var, "callback");
        this.j = tu2Var;
    }

    public final void l() {
        g();
        i();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m54(cz4 cz4Var, Fragment fragment, View view, tu2 tu2Var, tu2 tu2Var2, int i) {
        this(cz4Var, tu2Var, tu2Var2, i);
        cr3.f(cz4Var, "refreshState");
        cr3.f(fragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(tu2Var, "retryCallback");
        View findViewById = view.findViewById(R.id.first_loading);
        cr3.e(findViewById, "view.findViewById(R.id.first_loading)");
        this.e = findViewById;
        View findViewById2 = view.findViewById(R.id.list_no_network_tips_view);
        cr3.e(findViewById2, "view.findViewById(R.id.list_no_network_tips_view)");
        this.f = findViewById2;
        this.g = view.findViewById(R.id.content);
        this.h = fragment;
        e();
    }
}
