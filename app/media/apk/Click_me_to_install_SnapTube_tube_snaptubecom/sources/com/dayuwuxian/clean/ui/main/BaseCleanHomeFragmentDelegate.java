package com.dayuwuxian.clean.ui.main;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.clean.R$menu;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate;
import com.dayuwuxian.clean.ui.media.DeleteFileFragment;
import com.dayuwuxian.clean.ui.menu.CleanMenuActionProvider;
import com.dayuwuxian.clean.ui.widget.MultiplePermissionDialog;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.Pair;
import o.af7;
import o.as7;
import o.co1;
import o.cr3;
import o.cz4;
import o.dd8;
import o.f46;
import o.ho5;
import o.i58;
import o.ir0;
import o.jb1;
import o.l31;
import o.lq4;
import o.n4;
import o.nf1;
import o.ou6;
import o.pu6;
import o.q93;
import o.qq4;
import o.qr7;
import o.r92;
import o.vc5;
import o.vu2;
import o.vv7;
import o.w3;
import o.wp0;
import o.xh;
import o.xp0;
import o.yh;
import o.zr7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes2.dex */
public abstract class BaseCleanHomeFragmentDelegate implements q93 {
    public static final a s = new a(null);
    public BaseCleanFragment a;
    public Timer b;
    public MultiplePermissionDialog c;
    public final cz4 d;
    public final cz4 e;
    public final cz4 f;
    public final cz4 g;
    public final cz4 h;
    public final cz4 i;
    public final cz4 j;
    public long k;
    public qr7 l;
    public qr7 m;
    public qr7 n;

    /* renamed from: o  reason: collision with root package name */
    public co1 f100o;
    public final String p;
    public String q;
    public String r;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements lq4.a {
        public b() {
        }

        @Override // o.lq4.a
        public void a(View view, lq4 lq4Var) {
            Context context;
            BaseCleanFragment A = BaseCleanHomeFragmentDelegate.this.A();
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            A.E1(context);
            ir0.c("click_clean_home_page_upper_right_menu_toolsbar");
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements lq4.a {
        public c() {
        }

        @Override // o.lq4.a
        public void a(View view, lq4 lq4Var) {
            ir0.c("clean_home_feedback_click");
            wp0 wp0Var = (wp0) BaseCleanHomeFragmentDelegate.this.A().getActivity();
            cr3.c(wp0Var);
            wp0Var.y2(BaseCleanHomeFragmentDelegate.this.A().getContext());
        }
    }

    public BaseCleanHomeFragmentDelegate(BaseCleanFragment baseCleanFragment) {
        cr3.f(baseCleanFragment, "fragment");
        this.a = baseCleanFragment;
        this.d = new cz4();
        this.e = new cz4();
        this.f = new cz4();
        this.g = new cz4();
        this.h = new cz4();
        this.i = new cz4();
        this.j = new cz4();
        String canonicalName = CleanHomeFragment.class.getCanonicalName();
        cr3.c(canonicalName);
        String str = canonicalName.toString();
        this.p = str;
        this.q = "clean_from_unknow";
        this.r = str;
    }

    public static final void J(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void K(Throwable th) {
        ProductionEnv.logException("RxjavaExecuteException", th);
    }

    public static final void Y(BaseCleanHomeFragmentDelegate baseCleanHomeFragmentDelegate) {
        String str;
        cr3.f(baseCleanHomeFragmentDelegate, "this$0");
        MultiplePermissionDialog multiplePermissionDialog = baseCleanHomeFragmentDelegate.c;
        if (multiplePermissionDialog != null) {
            str = multiplePermissionDialog.V();
        } else {
            str = null;
        }
        if (cr3.a(str, AppUtil.L(R$string.access_pupup_files))) {
            baseCleanHomeFragmentDelegate.b = ho5.d(baseCleanHomeFragmentDelegate.a);
        } else {
            r92.g(baseCleanHomeFragmentDelegate.a);
        }
    }

    public static final void Z(vu2 vu2Var, Context context) {
        cr3.f(vu2Var, "$realJump");
        cr3.f(context, "$context");
        vu2Var.invoke(context);
    }

    public static final void d0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void e0(BaseCleanHomeFragmentDelegate baseCleanHomeFragmentDelegate, Throwable th) {
        cr3.f(baseCleanHomeFragmentDelegate, "this$0");
        baseCleanHomeFragmentDelegate.h.m(-1);
    }

    public static final void h0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void i0(BaseCleanHomeFragmentDelegate baseCleanHomeFragmentDelegate, Throwable th) {
        cr3.f(baseCleanHomeFragmentDelegate, "this$0");
        baseCleanHomeFragmentDelegate.i.m(-1L);
    }

    public static final void k0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void l0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final BaseCleanFragment A() {
        return this.a;
    }

    public final String B() {
        return this.q;
    }

    public final cz4 C() {
        return this.j;
    }

    public final cz4 D() {
        return this.e;
    }

    public final cz4 E() {
        return this.d;
    }

    public final List F(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (i58.i()) {
            arrayList.add(new lq4().i(AppUtil.L(R$string.tools_bar_tittle)).g(z).h(R$drawable.ic_toolbar).f(new b()));
        }
        if (GlobalConfig.isFeedbackEnabledInClean()) {
            arrayList.add(new lq4().i(AppUtil.L(R$string.feedback)).h(R$drawable.ic_feedback).f(new c()));
        }
        return arrayList;
    }

    public final Timer G() {
        return this.b;
    }

    public final void H() {
        if (this.a.K(CleanBaseActivity.f)) {
            af7.a aVar = af7.a;
            Context requireContext = this.a.requireContext();
            cr3.e(requireContext, "fragment.requireContext()");
            aVar.c(requireContext, this.q, CleanBaseActivity.f);
        } else if (System.currentTimeMillis() - this.k > 1000) {
            this.k = System.currentTimeMillis();
            BaseCleanFragment baseCleanFragment = this.a;
            baseCleanFragment.r1(baseCleanFragment.getContext(), "clean_home_page");
        }
    }

    public final void I(MenuItem menuItem) {
        n4 a2 = qq4.a(menuItem);
        cr3.d(a2, "null cannot be cast to non-null type com.dayuwuxian.clean.ui.menu.CleanMenuActionProvider");
        CleanMenuActionProvider cleanMenuActionProvider = (CleanMenuActionProvider) a2;
        cleanMenuActionProvider.e(new BaseCleanHomeFragmentDelegate$handleToolbarMenu$1(this, cleanMenuActionProvider));
    }

    public abstract void L();

    public abstract void M(View view);

    public final void N(Context context) {
        cr3.f(context, "context");
        X(context, new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$jumpToScanDetailPage$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Context) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull Context context2) {
                cr3.f(context2, "it");
                BaseCleanHomeFragmentDelegate.this.e(context2);
            }
        });
    }

    public final boolean O() {
        return xp0.I(this.a.t0());
    }

    public final void P() {
        ir0.c("click_clean_home_manager");
        BaseCleanFragment baseCleanFragment = this.a;
        baseCleanFragment.I0(baseCleanFragment.getContext(), "clean_home_page");
        xp0.y0(true);
    }

    public final void Q() {
        ir0.f("click_clean_home_battery_saver", "clean_home_page", BatteryUtil.a.l(), 0);
        BaseCleanFragment baseCleanFragment = this.a;
        baseCleanFragment.c0(baseCleanFragment.getContext(), "clean_home_page");
        xp0.y0(true);
    }

    public final void R() {
        ir0.j();
        H();
        xp0.y0(true);
    }

    public final void S() {
        Context context = this.a.getContext();
        if (context != null) {
            X(context, new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$onClickClean$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Context) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Context context2) {
                    cr3.f(context2, "context");
                    BaseCleanHomeFragmentDelegate.this.e(context2);
                }
            });
        }
        xp0.y0(true);
    }

    public final void T() {
        ir0.c("clean_home_files_click");
        Bundle bundle = new Bundle();
        bundle.putInt("type", 3);
        try {
            int i = CleanActivity.u;
            CleanBaseActivity.E0(DeleteFileFragment.class.getName(), this.a.getActivity(), CleanActivity.class, bundle, false);
            xp0.y0(true);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public final void U() {
        Context context = this.a.getContext();
        if (context != null) {
            X(context, new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$onClickLargeFile$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Context) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull Context context2) {
                    cr3.f(context2, "context");
                    BaseCleanHomeFragmentDelegate.this.W(context2);
                }
            });
        }
        xp0.y0(true);
    }

    public final void V() {
        ir0.c("click_clean_home_whatsapp_cleaner");
        BaseCleanFragment baseCleanFragment = this.a;
        baseCleanFragment.l2(baseCleanFragment.getContext(), "clean_home_page");
        xp0.y0(true);
    }

    public void W(Context context) {
        cr3.f(context, "context");
        MultiplePermissionDialog multiplePermissionDialog = this.c;
        if (multiplePermissionDialog != null) {
            multiplePermissionDialog.k0(false);
        }
        MultiplePermissionDialog multiplePermissionDialog2 = this.c;
        if (multiplePermissionDialog2 != null) {
            multiplePermissionDialog2.dismiss();
        }
        this.a.m0(context, "clean_home_page");
        ir0.F("clean_home_page");
    }

    public final void X(final Context context, final vu2 vu2Var) {
        if (AppUtil.j() && xp0.U()) {
            this.c = ho5.e(this.q, this.a.getContext(), new Runnable() { // from class: o.k20
                @Override // java.lang.Runnable
                public final void run() {
                    BaseCleanHomeFragmentDelegate.Y(BaseCleanHomeFragmentDelegate.this);
                }
            }, new Runnable() { // from class: o.l20
                @Override // java.lang.Runnable
                public final void run() {
                    BaseCleanHomeFragmentDelegate.Z(vu2.this, context);
                }
            });
        } else {
            vu2Var.invoke(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // o.q93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.Menu r3) {
        /*
            r2 = this;
            java.lang.String r0 = "menu"
            o.cr3.f(r3, r0)
            com.dayuwuxian.clean.ui.base.BaseCleanFragment r0 = r2.a
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L35
            com.dayuwuxian.clean.ui.base.BaseCleanFragment r0 = r2.a
            androidx.fragment.app.FragmentActivity r0 = r0.requireActivity()
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            androidx.fragment.app.Fragment r0 = r0.findFragmentById(r1)
            java.lang.Class<com.dayuwuxian.clean.ui.main.CleanHomeFragment> r1 = com.dayuwuxian.clean.ui.main.CleanHomeFragment.class
            java.lang.String r1 = r1.getCanonicalName()
            if (r1 == 0) goto L35
            if (r0 == 0) goto L35
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            boolean r0 = o.cr3.a(r1, r0)
            goto L36
        L35:
            r0 = 1
        L36:
            int r1 = com.dayuwuxian.clean.R$id.menu_clean_home_more
            android.view.MenuItem r1 = r3.findItem(r1)
            if (r1 == 0) goto L44
            r1.setVisible(r0)
            r2.I(r1)
        L44:
            int r0 = com.dayuwuxian.clean.R$id.menu_cleaner_upgrade
            android.view.MenuItem r3 = r3.findItem(r0)
            if (r3 == 0) goto L50
            r0 = 0
            r3.setVisible(r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate.a(android.view.Menu):void");
    }

    public final void a0(Timer timer) {
        this.b = timer;
    }

    public final void b0() {
        o0();
        m0();
        f0();
        c0();
        j0();
        g0();
    }

    @Override // o.q93
    public void c(String str, String str2, int i) {
        cr3.f(str, "title");
        cr3.f(str2, "subTitle");
        MultiplePermissionDialog multiplePermissionDialog = this.c;
        if (multiplePermissionDialog != null) {
            MultiplePermissionDialog.n0(multiplePermissionDialog, str, str2, i, null, 8, null);
        }
    }

    public final void c0() {
        t();
        rx.c A = AppUtil.A(this.a.getContext());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$updateAppInfo$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Integer num) {
                BaseCleanHomeFragmentDelegate.this.w().m(num);
            }
        };
        this.m = A.s0(new w3() { // from class: o.o20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.d0(vu2.this, obj);
            }
        }, new w3() { // from class: o.p20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.e0(BaseCleanHomeFragmentDelegate.this, (Throwable) obj);
            }
        });
    }

    @Override // o.q93
    public boolean d(MenuItem menuItem) {
        return false;
    }

    @Override // o.q93
    public void e(Context context) {
        float f;
        cr3.f(context, "context");
        MultiplePermissionDialog multiplePermissionDialog = this.c;
        if (multiplePermissionDialog != null) {
            multiplePermissionDialog.k0(false);
        }
        MultiplePermissionDialog multiplePermissionDialog2 = this.c;
        if (multiplePermissionDialog2 != null) {
            multiplePermissionDialog2.dismiss();
        }
        ir0.u("clean_home_page");
        this.a.b0(context, "clean_home_page");
        Pair pair = (Pair) this.d.f();
        if (pair != null) {
            f = ((Number) pair.getFirst()).floatValue() / ((float) ((Number) pair.getSecond()).longValue());
        } else {
            f = 0.0f;
        }
        Boolean bool = (Boolean) this.g.f();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        ir0.t(f, !bool.booleanValue());
    }

    @Override // o.q93
    public void f(Menu menu, MenuInflater menuInflater) {
        cr3.f(menu, "menu");
        cr3.c(menuInflater);
        menuInflater.inflate(R$menu.menu_clean_home, menu);
    }

    public final void f0() {
        this.f.m(Integer.valueOf(BatteryUtil.a.l()));
    }

    @Override // o.q93
    public void g() {
    }

    public final void g0() {
        u();
        rx.c W = this.a.l(3, 1).x0(pu6.d()).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$updateFileSize$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                BaseCleanHomeFragmentDelegate.this.z().m(Long.valueOf(j));
            }
        };
        this.n = W.s0(new w3() { // from class: o.i20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.h0(vu2.this, obj);
            }
        }, new w3() { // from class: o.j20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.i0(BaseCleanHomeFragmentDelegate.this, (Throwable) obj);
            }
        });
    }

    @Override // o.q93
    public void h(View view) {
        String str;
        Bundle arguments;
        Context context;
        Intent intent;
        Intent intent2;
        cr3.f(view, "root");
        M(view);
        L();
        xp0.t0(xp0.g() + 1);
        m0();
        n0();
        rx.c W = RxBus.d().c(1118).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$init$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable RxBus.d dVar) {
                BaseCleanHomeFragmentDelegate.this.n0();
            }
        };
        this.l = W.s0(new w3() { // from class: o.q20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.J(vu2.this, obj);
            }
        }, new w3() { // from class: o.r20
            @Override // o.w3
            public final void call(Object obj) {
                BaseCleanHomeFragmentDelegate.K((Throwable) obj);
            }
        });
        FragmentActivity activity = this.a.getActivity();
        String str2 = null;
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            str = intent2.getStringExtra("clean_from");
        } else {
            str = null;
        }
        if (str == null) {
            str = "clean_from_unknow";
        }
        this.q = str;
        FragmentActivity activity2 = this.a.getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            str2 = intent.getStringExtra("fragment_name");
        }
        if (str2 == null) {
            str2 = this.p;
        }
        this.r = str2;
        if (this.a.getArguments() != null && (arguments = this.a.getArguments()) != null && arguments.getBoolean("need_jump_to_scan") && (context = this.a.getContext()) != null) {
            N(context);
        }
    }

    public final void j0() {
        v();
        vc5 s2 = jb1.s(GlobalConfig.getAppContext()).n().B(ou6.c()).s(xh.c());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$updateLargeFileSize$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                BaseCleanHomeFragmentDelegate.this.C().m(Long.valueOf(j));
            }
        };
        l31 l31Var = new l31() { // from class: o.m20
            @Override // o.l31
            public final void accept(Object obj) {
                BaseCleanHomeFragmentDelegate.k0(vu2.this, obj);
            }
        };
        final vu2 vu2Var2 = new vu2() { // from class: com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate$updateLargeFileSize$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                BaseCleanHomeFragmentDelegate.this.C().m(0L);
                ProductionEnv.throwExceptForDebugging(th);
            }
        };
        this.f100o = s2.x(l31Var, new l31() { // from class: o.n20
            @Override // o.l31
            public final void accept(Object obj) {
                BaseCleanHomeFragmentDelegate.l0(vu2.this, obj);
            }
        });
    }

    public final void m0() {
        long a2 = f46.b().a();
        long e = f46.b().e();
        this.e.m(new Pair(Long.valueOf(e - a2), Long.valueOf(e)));
    }

    public final void n0() {
        this.g.m(Boolean.valueOf(O()));
    }

    public final void o0() {
        this.d.m(new Pair(Long.valueOf(vv7.p()), Long.valueOf(vv7.J())));
    }

    @Override // o.q93
    public void onBackStackChanged() {
        if (this.a.getActivity() == null) {
            return;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.a.getActivity();
        cr3.c(appCompatActivity);
        if (appCompatActivity.getSupportFragmentManager().getBackStackEntryCount() == 0) {
            appCompatActivity.setSupportActionBar(this.a.d);
            b0();
        }
    }

    @Override // o.q93
    public void onDestroy() {
        t();
        u();
        v();
        zr7.a(this.l);
        this.l = null;
    }

    @Override // o.q93
    public void onResume() {
        b0();
    }

    public final void t() {
        zr7.a(this.m);
    }

    public final void u() {
        zr7.a(this.n);
        this.n = null;
    }

    public final void v() {
        as7.a(this.f100o);
        this.f100o = null;
    }

    public final cz4 w() {
        return this.h;
    }

    public final cz4 x() {
        return this.f;
    }

    public final cz4 y() {
        return this.g;
    }

    public final cz4 z() {
        return this.i;
    }
}
