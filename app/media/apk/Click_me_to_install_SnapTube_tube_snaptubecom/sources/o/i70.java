package o;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public final class i70 {
    public static mw7 b;
    public static tw7 e;
    public static sw7 f;
    public static sw7 g;
    public static boolean h;
    public static final i70 a = new i70();
    public static final List c = new ArrayList();
    public static final List d = new ArrayList();

    public static final void o() {
        AppCompatActivity activity;
        mw7 mw7Var = b;
        if (mw7Var != null && (activity = mw7Var.getActivity()) != null) {
            activity.finish();
        }
    }

    public int A() {
        return c.size();
    }

    public final void B() {
        RecyclerView.Adapter b2;
        RecyclerView.Adapter b3;
        sw7 sw7Var = f;
        if (sw7Var != null && (b3 = sw7Var.b()) != null) {
            b3.notifyDataSetChanged();
        }
        sw7 sw7Var2 = g;
        if (sw7Var2 != null && (b2 = sw7Var2.b()) != null) {
            b2.notifyDataSetChanged();
        }
    }

    public final void C(tw7 tw7Var) {
        AppCompatActivity appCompatActivity;
        AppCompatActivity appCompatActivity2;
        RecyclerView a2;
        e = tw7Var;
        tw7Var.n();
        List t = t(tw7Var.D1());
        B();
        sw7 u = u(tw7Var.D1());
        if (u != null && (a2 = u.a()) != null) {
            a2.scrollToPosition(t.indexOf(tw7Var));
        }
        mw7 mw7Var = b;
        String str = null;
        if (mw7Var != null) {
            appCompatActivity = mw7Var.getActivity();
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity instanceof VideoWebViewFragment.z) {
            mw7 mw7Var2 = b;
            if (mw7Var2 != null) {
                appCompatActivity2 = mw7Var2.getActivity();
            } else {
                appCompatActivity2 = null;
            }
            cr3.d(appCompatActivity2, "null cannot be cast to non-null type com.snaptube.premium.fragment.VideoWebViewFragment.OnUrlChangedListener");
            VideoWebViewFragment.z zVar = (VideoWebViewFragment.z) appCompatActivity2;
            tw7 tw7Var2 = e;
            if (tw7Var2 != null) {
                str = tw7Var2.m();
            }
            zVar.a(str);
        }
        I(tw7Var);
    }

    public hw7 D(hw7 hw7Var) {
        tw7 tw7Var;
        RecyclerView.Adapter b2;
        mw7 mw7Var;
        AppCompatActivity activity;
        FragmentManager supportFragmentManager;
        FragmentTransaction beginTransaction;
        cr3.f(hw7Var, "tab");
        int E = E(hw7Var);
        if (!cr3.a(hw7Var, e)) {
            if (hw7Var instanceof tw7) {
                tw7 tw7Var2 = (tw7) hw7Var;
                if (z(tw7Var2.c()) && (mw7Var = b) != null && (activity = mw7Var.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (beginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    Fragment c2 = tw7Var2.c();
                    cr3.c(c2);
                    FragmentTransaction remove = beginTransaction.remove(c2);
                    if (remove != null) {
                        remove.commitAllowingStateLoss();
                    }
                }
            }
            tw7 tw7Var3 = e;
            if (tw7Var3 != null) {
                cr3.c(tw7Var3);
                J(tw7Var3);
            }
            return e;
        }
        List t = t(hw7Var.D1());
        dd8 dd8Var = null;
        if (t.size() <= 0) {
            tw7Var = null;
        } else if (E <= 0) {
            tw7Var = (tw7) t.get(0);
        } else {
            tw7Var = (tw7) t.get(E - 1);
        }
        if (tw7Var != null) {
            tw7 tw7Var4 = e;
            if (tw7Var4 != null && b != null) {
                i70 i70Var = a;
                cr3.c(tw7Var4);
                if (i70Var.z(tw7Var4.c())) {
                    mw7 mw7Var2 = b;
                    cr3.c(mw7Var2);
                    FragmentTransaction beginTransaction2 = mw7Var2.getActivity().getSupportFragmentManager().beginTransaction();
                    tw7 tw7Var5 = e;
                    cr3.c(tw7Var5);
                    Fragment c3 = tw7Var5.c();
                    cr3.c(c3);
                    beginTransaction2.remove(c3).commitAllowingStateLoss();
                }
            }
            if (b != null) {
                tw7Var.l(true);
                mw7 mw7Var3 = b;
                cr3.c(mw7Var3);
                tw7Var.o2(mw7Var3);
                a.C(tw7Var);
            }
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            n(hw7Var.D1());
        }
        sw7 u = u(hw7Var.D1());
        if (u != null && (b2 = u.b()) != null) {
            b2.notifyDataSetChanged();
        }
        return e;
    }

    public final synchronized int E(hw7 hw7Var) {
        int d0;
        try {
            List t = t(hw7Var.D1());
            d0 = CollectionsKt___CollectionsKt.d0(t, hw7Var);
            if (d0 >= 0 && d0 < t.size()) {
                t.remove(d0);
            } else {
                boolean a2 = cr3.a(Looper.myLooper(), Looper.getMainLooper());
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("tab not in tabs, current thread is mainLooper = " + a2));
            }
        } catch (Throwable th) {
            throw th;
        }
        return d0;
    }

    public final void F(sw7 sw7Var) {
        g = sw7Var;
    }

    public void G(boolean z) {
        tw7 tw7Var = e;
        if (tw7Var != null) {
            tw7Var.k(z);
        }
    }

    public final void H(sw7 sw7Var) {
        f = sw7Var;
    }

    public final void I(hw7 hw7Var) {
        cr3.f(hw7Var, "tab");
        mw7 mw7Var = b;
        if (mw7Var != null) {
            mw7Var.c(hw7Var.D1());
        }
    }

    public hw7 J(hw7 hw7Var) {
        cr3.f(hw7Var, "tab");
        if (!(hw7Var instanceof tw7)) {
            return hw7Var;
        }
        if (!cr3.a(hw7Var, e) && b != null) {
            v();
            mw7 mw7Var = b;
            cr3.c(mw7Var);
            hw7Var.o2(mw7Var);
        }
        C((tw7) hw7Var);
        return hw7Var;
    }

    public void K(hw7 hw7Var) {
        sw7 u;
        RecyclerView.Adapter b2;
        cr3.f(hw7Var, "tab");
        int d0 = CollectionsKt___CollectionsKt.d0(t(hw7Var.D1()), hw7Var);
        if (d0 >= 0 && d0 < c.size() && (u = u(hw7Var.D1())) != null && (b2 = u.b()) != null) {
            b2.notifyItemChanged(d0);
        }
    }

    public final void b() {
        e("speeddial://tabs", new Intent("snaptube.intent.action.NEW_WEB_TAB"));
    }

    public final void c() {
        e("speeddial://tabs/incognito", new Intent("snaptube.intent.action.NEW_WEB_TAB"));
    }

    public final void d(String str, Intent intent) {
        Bundle bundle;
        tw7 tw7Var = e;
        if (tw7Var == null) {
            e(str, intent);
            return;
        }
        cr3.c(tw7Var);
        if (y(tw7Var.m())) {
            if (intent != null) {
                bundle = intent.getExtras();
            } else {
                bundle = null;
            }
            g(str, bundle);
            return;
        }
        e(str, intent);
    }

    public tw7 e(String str, Intent intent) {
        tw7 f2 = f(str, intent);
        Bundle bundle = null;
        if (f2 == null) {
            return null;
        }
        v();
        mw7 mw7Var = b;
        if (intent != null) {
            bundle = intent.getExtras();
        }
        f2.j(str, mw7Var, bundle);
        C(f2);
        return f2;
    }

    public final synchronized tw7 f(String str, Intent intent) {
        AppCompatActivity appCompatActivity;
        try {
            if (!p(cr3.a("speeddial://tabs/incognito", str))) {
                mw7 mw7Var = b;
                if (mw7Var != null) {
                    appCompatActivity = mw7Var.getActivity();
                } else {
                    appCompatActivity = null;
                }
                if (vv7.U(appCompatActivity)) {
                    mw7 mw7Var2 = b;
                    cr3.c(mw7Var2);
                    q48.m(mw7Var2.getActivity(), PhoenixApplication.B().getString(R.string.tip_create_more_tabs, 10));
                }
                return null;
            }
            if (intent == null) {
                intent = new Intent(intent);
            }
            intent.putExtra("url", str);
            tw7 tw7Var = new tw7(intent);
            if (tw7Var.D1()) {
                d.add(tw7Var);
            } else {
                c.add(tw7Var);
            }
            return tw7Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(String str, Bundle bundle) {
        tw7 tw7Var = e;
        if (tw7Var != null) {
            tw7Var.j(str, b, bundle);
        }
    }

    public final void h(mw7 mw7Var) {
        cr3.f(mw7Var, "tabContainer");
        b = mw7Var;
    }

    public final void i() {
        b = null;
        f = null;
        g = null;
        for (tw7 tw7Var : c) {
            tw7Var.a();
        }
        for (tw7 tw7Var2 : d) {
            tw7Var2.a();
        }
        h = false;
    }

    public void j() {
        l(d);
    }

    public void k() {
        l(c);
    }

    public final synchronized void l(List list) {
        try {
            if (CollectionsKt___CollectionsKt.P(list, e)) {
                e = null;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((tw7) it2.next()).a();
            }
            list.clear();
            B();
        } catch (Throwable th) {
            throw th;
        }
    }

    public tw7 m() {
        return e;
    }

    public final void n(boolean z) {
        e = null;
        sw7 u = u(z);
        if (u != null) {
            u.c();
        }
        new Handler().post(new Runnable() { // from class: o.h70
            @Override // java.lang.Runnable
            public final void run() {
                i70.o();
            }
        });
    }

    public final synchronized boolean p(boolean z) {
        boolean z2;
        z2 = false;
        try {
            if (!z ? c.size() < 10 : d.size() < 10) {
                z2 = true;
            }
        } finally {
        }
        return z2;
    }

    public final int q() {
        tw7 tw7Var = e;
        if (tw7Var == null) {
            return -1;
        }
        cr3.c(tw7Var);
        List t = t(tw7Var.D1());
        tw7 tw7Var2 = e;
        cr3.c(tw7Var2);
        return t.indexOf(tw7Var2);
    }

    public hw7 r(int i) {
        if (i >= 0) {
            List list = d;
            if (i < list.size()) {
                return (hw7) list.get(i);
            }
        }
        return null;
    }

    public hw7 s(int i) {
        if (i >= 0) {
            List list = c;
            if (i < list.size()) {
                return (hw7) list.get(i);
            }
        }
        return null;
    }

    public final List t(boolean z) {
        if (z) {
            return d;
        }
        return c;
    }

    public final sw7 u(boolean z) {
        if (z) {
            return g;
        }
        return f;
    }

    public final void v() {
        tw7 tw7Var = e;
        if (tw7Var != null && b != null) {
            cr3.c(tw7Var);
            tw7Var.f(b);
        }
    }

    public int w() {
        return d.size();
    }

    public void x(String str, Intent intent) {
        mw7 mw7Var;
        List list;
        boolean a2 = cr3.a("speeddial://tabs/incognito", str);
        Bundle bundle = null;
        if (!p(a2)) {
            tw7 tw7Var = e;
            if (tw7Var != null && (tw7Var == null || tw7Var.D1() != a2)) {
                e = null;
            }
            if (e == null) {
                if (a2) {
                    list = d;
                } else {
                    list = c;
                }
                e = (tw7) CollectionsKt___CollectionsKt.k0(list);
            }
            if (intent != null) {
                bundle = intent.getExtras();
            }
            g(str, bundle);
        } else if (!h) {
            d(str, intent);
        } else if (e == null) {
            e(str, intent);
        } else if (intent == null && TextUtils.isEmpty(str)) {
            b();
        } else if (intent == null) {
            g(str, null);
        } else if (!cr3.a("android.intent.action.VIEW", intent.getAction()) && !cr3.a("snaptube.intent.action.OPEN_WEBVIEW", intent.getAction())) {
            if (cr3.a("snaptube.intent.action.NEW_WEB_TAB", intent.getAction())) {
                e(str, intent);
            }
        } else {
            g(str, intent.getExtras());
        }
        h = true;
        tw7 tw7Var2 = e;
        if (tw7Var2 != null && (mw7Var = b) != null) {
            cr3.c(tw7Var2);
            mw7Var.c(tw7Var2.D1());
        }
    }

    public final boolean y(String str) {
        if (!cr3.a(str, "speeddial://tabs") && !cr3.a(str, "speeddial://tabs/incognito")) {
            return false;
        }
        return true;
    }

    public final boolean z(Fragment fragment) {
        if (fragment != null && !fragment.isDetached()) {
            return true;
        }
        return false;
    }
}
