package com.snaptube.premium.webview.tab;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.c.h;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.sites.SpeedDialFragment;
import com.snaptube.premium.webview.tab.TabDelegate;
import com.snaptube.premium.webview.tab.WebTabsActivity;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.ad0;
import o.cr3;
import o.dd8;
import o.ef5;
import o.f25;
import o.hw7;
import o.i70;
import o.id0;
import o.j93;
import o.jd0;
import o.mw7;
import o.nf1;
import o.pw7;
import o.qf5;
import o.vu0;
import o.vu2;
import o.w3;
import o.yh;
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001lB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\bJ-\u0010,\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010!\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u00010(2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u000203H\u0016¢\u0006\u0004\b>\u00105J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\bJ\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\bJ\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\bJ\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010\bJ\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\bJ\u0011\u0010D\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010F\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010\bJ!\u0010H\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u00010(2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bH\u0010<J\u000f\u0010I\u001a\u000203H\u0016¢\u0006\u0004\bI\u00105J\u000f\u0010J\u001a\u00020\tH\u0016¢\u0006\u0004\bJ\u0010\bJ\u000f\u0010K\u001a\u00020\tH\u0016¢\u0006\u0004\bK\u0010\bJ\u000f\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010\bJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010M\u001a\u000203H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u000203H\u0016¢\u0006\u0004\bQ\u0010OR\u001e\u0010V\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010UR\u001e\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010UR\u0018\u0010^\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001e\u0010j\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010U¨\u0006m"}, d2 = {"Lcom/snaptube/premium/webview/tab/TabDelegate;", "Landroidx/fragment/app/Fragment;", "Lo/hw7;", "Lo/ef5;", "Lo/f25;", "Lo/qf5;", "Lo/j93;", "<init>", "()V", "Lo/dd8;", "O2", "(Lcom/snaptube/premium/webview/tab/TabDelegate;)V", "N2", "J2", "", NotificationCompat.CATEGORY_PROGRESS, "V2", "(I)V", "S2", "P2", "Q2", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "tab", "Landroid/content/Intent;", "intent", "F2", "(Lo/hw7;Landroid/content/Intent;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "I2", "", "url", "Lo/mw7;", "bundle", "L2", "(Ljava/lang/String;Lo/mw7;Landroid/os/Bundle;)V", "o2", "(Lo/mw7;)V", "H2", "K2", "(Ljava/lang/String;)V", "", "onBackPressed", "()Z", "Landroid/graphics/Bitmap;", "bitmap", "G", "(Landroid/graphics/Bitmap;)V", "title", "M2", "(Ljava/lang/String;I)V", "W2", "B1", SnapAdConstants.KEY_Y, "h0", "A1", "z0", "y1", "m", "()Ljava/lang/String;", "G2", "t", "f1", "D1", "onDestroy", "s0", "n1", "enable", "R1", "(Z)V", "visible", "R2", "Ljava/lang/ref/WeakReference;", "Lcom/snaptube/premium/fragment/VideoWebViewFragment;", "b", "Ljava/lang/ref/WeakReference;", "weakWebViewFragment", "Lcom/snaptube/premium/sites/SpeedDialFragment;", c.a, "weakSpeedDialFragment", "d", "weakCurrentFragment", "e", "Landroid/view/View;", "contentView", f.c, "Lo/hw7;", "g", "I", "lastProgress", "Lo/id0;", h.a, "Lo/id0;", "menuHelper", "Lcom/snaptube/premium/activity/VideoWebViewActivity;", "i", "mWeakActivity", "j", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTabDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabDelegate.kt\ncom/snaptube/premium/webview/tab/TabDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,442:1\n1#2:443\n*E\n"})
/* loaded from: classes4.dex */
public final class TabDelegate extends Fragment implements hw7, ef5, f25, qf5, j93 {
    public static final a j = new a(null);
    public static final List k = vu0.m(100, 50, 0);
    public WeakReference b;
    public WeakReference c;
    public WeakReference d;
    public View e;
    public hw7 f;
    public int g = -1;
    public id0 h;
    public WeakReference i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void T2(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void U2(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    @Override // o.f25
    public void A1() {
        i70.a.b();
    }

    @Override // o.f25
    public boolean B1() {
        VideoWebViewFragment videoWebViewFragment;
        VideoWebViewFragment videoWebViewFragment2;
        WeakReference weakReference = this.b;
        if (weakReference != null && (videoWebViewFragment2 = (VideoWebViewFragment) weakReference.get()) != null) {
            ad0.g(videoWebViewFragment2.m(), videoWebViewFragment2.J3());
        }
        WeakReference weakReference2 = this.b;
        if (weakReference2 != null) {
            if (weakReference2 != null) {
                videoWebViewFragment = (VideoWebViewFragment) weakReference2.get();
            } else {
                videoWebViewFragment = null;
            }
            if (videoWebViewFragment != null) {
                WeakReference weakReference3 = this.b;
                cr3.c(weakReference3);
                Object obj = weakReference3.get();
                cr3.c(obj);
                return ((VideoWebViewFragment) obj).B1();
            }
        }
        return false;
    }

    @Override // o.hw7
    public boolean D1() {
        hw7 hw7Var = this.f;
        if (hw7Var != null) {
            return hw7Var.D1();
        }
        return false;
    }

    public final void F2(hw7 hw7Var, Intent intent) {
        cr3.f(hw7Var, "tab");
        this.f = hw7Var;
        setArguments(new Bundle());
        if (intent != null) {
            Bundle arguments = getArguments();
            cr3.c(arguments);
            arguments.putAll(intent.getExtras());
        }
        Bundle arguments2 = getArguments();
        cr3.c(arguments2);
        String m = hw7Var.m();
        if (m == null) {
            m = "speeddial://tabs";
        }
        arguments2.putString("url", m);
    }

    @Override // o.hw7
    public void G(Bitmap bitmap) {
        hw7 hw7Var;
        if (bitmap != null && (hw7Var = this.f) != null) {
            hw7Var.G(bitmap);
        }
    }

    public String G2() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            cr3.c(weakReference);
            if (weakReference.get() instanceof VideoWebViewFragment) {
                WeakReference weakReference2 = this.d;
                cr3.c(weakReference2);
                Object obj = weakReference2.get();
                cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.fragment.VideoWebViewFragment");
                return ((VideoWebViewFragment) obj).J3();
            }
        }
        return SpeedDialFragment.y;
    }

    public void H2(mw7 mw7Var) {
        AppCompatActivity activity;
        FragmentManager supportFragmentManager;
        FragmentTransaction beginTransaction;
        FragmentTransaction hide;
        if (!isDetached() && mw7Var != null && (activity = mw7Var.getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (beginTransaction = supportFragmentManager.beginTransaction()) != null && (hide = beginTransaction.hide(this)) != null) {
            hide.commitAllowingStateLoss();
        }
        R1(false);
        n1();
    }

    public final void I2() {
        String str;
        id0 id0Var;
        W2();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            cr3.c(arguments);
            str = arguments.getString("url");
        } else {
            str = "speeddial://tabs";
        }
        id0 id0Var2 = this.h;
        if (id0Var2 != null) {
            id0Var2.o(this);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putBoolean("incognito_mode", D1());
        }
        if (D1() && (id0Var = this.h) != null) {
            id0Var.n();
        }
        i70.a.I(this);
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.getBoolean("arg_show_speeddial")) {
            J2();
        }
        K2(str);
    }

    public final void J2() {
        SpeedDialFragment speedDialFragment;
        SpeedDialFragment speedDialFragment2;
        if (this.c == null) {
            this.c = new WeakReference(new SpeedDialFragment());
            Bundle bundle = new Bundle();
            bundle.putAll(getArguments());
            bundle.putBoolean("incognito_mode", D1());
            bundle.putBoolean("is_from_web", true);
            WeakReference weakReference = this.c;
            if (weakReference != null) {
                speedDialFragment = (SpeedDialFragment) weakReference.get();
            } else {
                speedDialFragment = null;
            }
            if (speedDialFragment != null) {
                speedDialFragment.setArguments(bundle);
            }
            WeakReference weakReference2 = this.c;
            if (weakReference2 != null && (speedDialFragment2 = (SpeedDialFragment) weakReference2.get()) != null) {
                getChildFragmentManager().beginTransaction().replace(R.id.content, speedDialFragment2, SpeedDialFragment.y).commitAllowingStateLoss();
            }
            S2();
        }
    }

    public final void K2(String str) {
        VideoWebViewFragment videoWebViewFragment;
        VideoWebViewFragment videoWebViewFragment2;
        VideoWebViewFragment videoWebViewFragment3;
        VideoWebViewFragment videoWebViewFragment4;
        VideoWebViewFragment videoWebViewFragment5;
        Bundle arguments;
        VideoWebViewFragment videoWebViewFragment6;
        id0 id0Var = this.h;
        if (id0Var != null) {
            id0Var.a(str, D1());
        }
        if (!TextUtils.isEmpty(str) && !cr3.a("speeddial://tabs", str) && !cr3.a("speeddial://tabs/incognito", str)) {
            if (this.b == null) {
                WeakReference weakReference = new WeakReference(new VideoWebViewFragment());
                this.b = weakReference;
                VideoWebViewFragment videoWebViewFragment7 = (VideoWebViewFragment) weakReference.get();
                if (videoWebViewFragment7 != null) {
                    videoWebViewFragment7.G4(this);
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("incognito_mode", D1());
                bundle.putAll(getArguments());
                WeakReference weakReference2 = this.b;
                if (weakReference2 != null) {
                    videoWebViewFragment6 = (VideoWebViewFragment) weakReference2.get();
                } else {
                    videoWebViewFragment6 = null;
                }
                if (videoWebViewFragment6 != null) {
                    videoWebViewFragment6.setArguments(bundle);
                }
            }
            WeakReference weakReference3 = this.b;
            if (weakReference3 != null && (videoWebViewFragment5 = (VideoWebViewFragment) weakReference3.get()) != null && (arguments = videoWebViewFragment5.getArguments()) != null) {
                arguments.putString("url", str);
            }
            WeakReference weakReference4 = this.b;
            if (weakReference4 != null && (videoWebViewFragment3 = (VideoWebViewFragment) weakReference4.get()) != null && videoWebViewFragment3.isAdded()) {
                WeakReference weakReference5 = this.b;
                if (weakReference5 != null && (videoWebViewFragment4 = (VideoWebViewFragment) weakReference5.get()) != null) {
                    videoWebViewFragment4.j4(str);
                }
            } else {
                WeakReference weakReference6 = this.b;
                if (weakReference6 != null && (videoWebViewFragment = (VideoWebViewFragment) weakReference6.get()) != null) {
                    getChildFragmentManager().beginTransaction().replace(R.id.content, videoWebViewFragment).addToBackStack(null).commitAllowingStateLoss();
                }
            }
            WeakReference weakReference7 = this.b;
            if (weakReference7 != null && (videoWebViewFragment2 = (VideoWebViewFragment) weakReference7.get()) != null) {
                videoWebViewFragment2.y3(this.h);
            }
            Q2();
            return;
        }
        P2();
    }

    public void L2(String str, mw7 mw7Var, Bundle bundle) {
        Bundle arguments;
        if (mw7Var == null) {
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putString("url", str);
        }
        if (bundle != null && (arguments = getArguments()) != null) {
            arguments.putAll(bundle);
        }
        o2(mw7Var);
        if (isAdded()) {
            K2(str);
        }
    }

    public void M2(String str, int i) {
        Integer valueOf = Integer.valueOf(i);
        dd8 dd8Var = null;
        if (i < 100) {
            valueOf = null;
        }
        if (valueOf != null) {
            S2();
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            V2(i);
        }
        this.g = i;
    }

    public final void N2() {
        Fragment fragment;
        VideoWebViewFragment videoWebViewFragment;
        WeakReference weakReference = this.d;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
            WeakReference weakReference2 = this.b;
            if (weakReference2 != null) {
                videoWebViewFragment = (VideoWebViewFragment) weakReference2.get();
            } else {
                videoWebViewFragment = null;
            }
            if (cr3.a(fragment, videoWebViewFragment)) {
                Q2();
            } else {
                P2();
            }
        }
        id0 id0Var = this.h;
        if (id0Var != null) {
            id0Var.a(m(), D1());
        }
    }

    public final void O2(TabDelegate tabDelegate) {
        FragmentTransaction beginTransaction;
        FragmentTransaction remove;
        FragmentManager fragmentManager = tabDelegate.getFragmentManager();
        if (fragmentManager != null && (beginTransaction = fragmentManager.beginTransaction()) != null && (remove = beginTransaction.remove(tabDelegate)) != null) {
            remove.commitNowAllowingStateLoss();
        }
    }

    public final void P2() {
        SpeedDialFragment speedDialFragment;
        VideoWebViewActivity videoWebViewActivity;
        String str;
        J2();
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            speedDialFragment = (SpeedDialFragment) weakReference.get();
        } else {
            speedDialFragment = null;
        }
        this.d = new WeakReference(speedDialFragment);
        id0 id0Var = this.h;
        if (id0Var != null) {
            id0Var.b(false);
        }
        id0 id0Var2 = this.h;
        if (id0Var2 != null) {
            id0Var2.c(false);
        }
        id0 id0Var3 = this.h;
        if (id0Var3 != null) {
            id0Var3.x(false);
        }
        id0 id0Var4 = this.h;
        if (id0Var4 != null) {
            id0Var4.y(true);
        }
        WeakReference weakReference2 = this.i;
        if (weakReference2 != null && (videoWebViewActivity = (VideoWebViewActivity) weakReference2.get()) != null) {
            if (D1()) {
                str = "speeddial://tabs/incognito";
            } else {
                str = "speeddial://tabs";
            }
            videoWebViewActivity.a1(str);
        }
    }

    public final void Q2() {
        VideoWebViewFragment videoWebViewFragment;
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            videoWebViewFragment = (VideoWebViewFragment) weakReference.get();
        } else {
            videoWebViewFragment = null;
        }
        this.d = new WeakReference(videoWebViewFragment);
        id0 id0Var = this.h;
        if (id0Var != null) {
            id0Var.x(true);
        }
        id0 id0Var2 = this.h;
        if (id0Var2 != null) {
            id0Var2.y(false);
        }
    }

    @Override // o.j93
    public void R1(boolean z) {
        Fragment fragment;
        Fragment fragment2;
        WeakReference weakReference = this.d;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
            if (fragment instanceof j93) {
                fragment2 = fragment;
            } else {
                fragment2 = null;
            }
            if (fragment2 != null) {
                ((j93) fragment).R1(z);
            }
        }
    }

    public void R2(boolean z) {
    }

    public final void S2() {
        rx.c x0 = rx.c.O(new WeakReference(this)).r(200L, TimeUnit.MILLISECONDS, yh.c()).x0(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.webview.tab.TabDelegate$updateCover$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((WeakReference) obj);
                return dd8.a;
            }

            public final void invoke(WeakReference<TabDelegate> weakReference) {
                hw7 hw7Var;
                WeakReference weakReference2;
                View view;
                hw7 hw7Var2;
                WeakReference weakReference3;
                SpeedDialFragment speedDialFragment;
                View view2;
                TabDelegate tabDelegate = weakReference.get();
                if (tabDelegate == null || !tabDelegate.isAdded() || tabDelegate.isDetached()) {
                    return;
                }
                hw7Var = TabDelegate.this.f;
                if (hw7Var != null) {
                    weakReference2 = TabDelegate.this.c;
                    if ((weakReference2 != null ? (SpeedDialFragment) weakReference2.get() : null) != null) {
                        TabDelegate tabDelegate2 = TabDelegate.this;
                        weakReference3 = tabDelegate2.c;
                        if (weakReference3 != null && (speedDialFragment = (SpeedDialFragment) weakReference3.get()) != null && (view2 = speedDialFragment.getView()) != null) {
                            r0 = pw7.a(view2);
                        }
                        tabDelegate2.G(r0);
                    } else {
                        TabDelegate tabDelegate3 = TabDelegate.this;
                        view = tabDelegate3.e;
                        tabDelegate3.G(view != null ? pw7.a(view) : null);
                    }
                    i70 i70Var = i70.a;
                    hw7Var2 = TabDelegate.this.f;
                    cr3.c(hw7Var2);
                    i70Var.K(hw7Var2);
                }
            }
        };
        x0.s0(new w3() { // from class: o.nw7
            @Override // o.w3
            public final void call(Object obj) {
                TabDelegate.T2(vu2.this, obj);
            }
        }, new w3() { // from class: o.ow7
            @Override // o.w3
            public final void call(Object obj) {
                TabDelegate.U2((Throwable) obj);
            }
        });
    }

    public final void V2(int i) {
        for (Number number : k) {
            int intValue = number.intValue();
            if (this.g + 1 <= intValue && intValue <= i) {
                S2();
                return;
            }
        }
    }

    public void W2() {
        VideoWebViewActivity videoWebViewActivity;
        WeakReference weakReference = this.i;
        VideoWebViewActivity videoWebViewActivity2 = null;
        if (weakReference != null) {
            videoWebViewActivity = (VideoWebViewActivity) weakReference.get();
        } else {
            videoWebViewActivity = null;
        }
        if (videoWebViewActivity instanceof mw7) {
            id0 id0Var = this.h;
            if (id0Var != null) {
                WeakReference weakReference2 = this.i;
                if (weakReference2 != null) {
                    videoWebViewActivity2 = (VideoWebViewActivity) weakReference2.get();
                }
                cr3.d(videoWebViewActivity2, "null cannot be cast to non-null type com.snaptube.premium.web.tab.TabContainer");
                id0Var.C(((mw7) videoWebViewActivity2).y());
            }
            id0 id0Var2 = this.h;
            if (id0Var2 != null) {
                id0Var2.o(this);
            }
        }
    }

    @Override // o.qf5
    public void f1(String str, int i) {
        M2(str, i);
    }

    @Override // o.f25
    public void h0() {
        hw7 hw7Var = this.f;
        if (hw7Var != null) {
            i70.a.D(hw7Var);
        }
        ad0.f();
    }

    @Override // o.hw7
    public String m() {
        WeakReference weakReference = this.d;
        if (weakReference != null) {
            cr3.c(weakReference);
            if (weakReference.get() instanceof VideoWebViewFragment) {
                WeakReference weakReference2 = this.d;
                cr3.c(weakReference2);
                Object obj = weakReference2.get();
                cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.fragment.VideoWebViewFragment");
                return ((VideoWebViewFragment) obj).m();
            }
        }
        return null;
    }

    @Override // o.j93
    public void n1() {
        Fragment fragment;
        Fragment fragment2;
        WeakReference weakReference = this.d;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
            if (fragment instanceof j93) {
                fragment2 = fragment;
            } else {
                fragment2 = null;
            }
            if (fragment2 != null) {
                ((j93) fragment).n1();
            }
        }
    }

    @Override // o.hw7
    public void o2(mw7 mw7Var) {
        if (mw7Var == null) {
            return;
        }
        FragmentTransaction beginTransaction = mw7Var.getActivity().getSupportFragmentManager().beginTransaction();
        cr3.e(beginTransaction, "container.getActivity().…anager.beginTransaction()");
        if (isAdded()) {
            if (cr3.a(getFragmentManager(), mw7Var.getActivity().getSupportFragmentManager())) {
                beginTransaction.show(this);
            } else {
                O2(this);
                beginTransaction.add(mw7Var.G(), this);
            }
        } else {
            beginTransaction.add(mw7Var.G(), this);
        }
        beginTransaction.commitAllowingStateLoss();
        R1(true);
        s0();
        N2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        if (context instanceof jd0) {
            this.h = ((jd0) context).r();
        }
        if (context instanceof VideoWebViewActivity) {
            this.i = new WeakReference(context);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r0.K3() != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
        if (r0.onBackPressed() != false) goto L15;
     */
    @Override // o.ef5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onBackPressed() {
        /*
            r5 = this;
            java.lang.ref.WeakReference r0 = r5.d
            r1 = 0
            if (r0 == 0) goto Lba
            o.cr3.c(r0)
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L10
            goto Lba
        L10:
            java.lang.ref.WeakReference r0 = r5.d
            o.cr3.c(r0)
            java.lang.Object r0 = r0.get()
            java.lang.ref.WeakReference r2 = r5.b
            r3 = 0
            if (r2 == 0) goto L25
            java.lang.Object r2 = r2.get()
            com.snaptube.premium.fragment.VideoWebViewFragment r2 = (com.snaptube.premium.fragment.VideoWebViewFragment) r2
            goto L26
        L25:
            r2 = r3
        L26:
            boolean r0 = o.cr3.a(r0, r2)
            r2 = 1
            if (r0 == 0) goto L45
            java.lang.ref.WeakReference r0 = r5.b
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.get()
            com.snaptube.premium.fragment.VideoWebViewFragment r0 = (com.snaptube.premium.fragment.VideoWebViewFragment) r0
            goto L39
        L38:
            r0 = r3
        L39:
            o.cr3.c(r0)
            boolean r0 = r0.K3()
            if (r0 == 0) goto L45
        L42:
            r1 = 1
            goto Lba
        L45:
            java.lang.ref.WeakReference r0 = r5.d
            o.cr3.c(r0)
            java.lang.Object r0 = r0.get()
            java.lang.ref.WeakReference r4 = r5.c
            if (r4 == 0) goto L59
            java.lang.Object r4 = r4.get()
            com.snaptube.premium.sites.SpeedDialFragment r4 = (com.snaptube.premium.sites.SpeedDialFragment) r4
            goto L5a
        L59:
            r4 = r3
        L5a:
            boolean r0 = o.cr3.a(r0, r4)
            if (r0 == 0) goto L76
            java.lang.ref.WeakReference r0 = r5.c
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r0.get()
            com.snaptube.premium.sites.SpeedDialFragment r0 = (com.snaptube.premium.sites.SpeedDialFragment) r0
            goto L6c
        L6b:
            r0 = r3
        L6c:
            o.cr3.c(r0)
            boolean r0 = r0.onBackPressed()
            if (r0 == 0) goto L76
            goto L42
        L76:
            java.lang.ref.WeakReference r0 = r5.c
            if (r0 == 0) goto Lba
            o.cr3.c(r0)
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lba
            java.lang.ref.WeakReference r0 = r5.d
            o.cr3.c(r0)
            java.lang.Object r0 = r0.get()
            java.lang.ref.WeakReference r4 = r5.b
            if (r4 == 0) goto L96
            java.lang.Object r3 = r4.get()
            com.snaptube.premium.fragment.VideoWebViewFragment r3 = (com.snaptube.premium.fragment.VideoWebViewFragment) r3
        L96:
            boolean r0 = o.cr3.a(r0, r3)
            if (r0 == 0) goto Lba
            boolean r0 = r5.isStateSaved()     // Catch: java.lang.Exception -> La9
            if (r0 == 0) goto Lab
            boolean r0 = r5.isDetached()     // Catch: java.lang.Exception -> La9
            if (r0 != 0) goto Lb6
            goto Lab
        La9:
            r0 = move-exception
            goto Lb7
        Lab:
            androidx.fragment.app.FragmentManager r0 = r5.getChildFragmentManager()     // Catch: java.lang.Exception -> La9
            r0.popBackStack()     // Catch: java.lang.Exception -> La9
            r5.P2()     // Catch: java.lang.Exception -> La9
            r1 = 1
        Lb6:
            return r1
        Lb7:
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r0)
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.webview.tab.TabDelegate.onBackPressed():boolean");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        this.e = layoutInflater.inflate(R.layout.tab_view, viewGroup, false);
        I2();
        return this.e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f = null;
    }

    @Override // o.j93
    public void s0() {
        Fragment fragment;
        Fragment fragment2;
        WeakReference weakReference = this.d;
        if (weakReference != null && (fragment = (Fragment) weakReference.get()) != null) {
            if (fragment instanceof j93) {
                fragment2 = fragment;
            } else {
                fragment2 = null;
            }
            if (fragment2 != null) {
                ((j93) fragment).s0();
            }
        }
    }

    @Override // o.f25
    public void t() {
        VideoWebViewFragment videoWebViewFragment;
        VideoWebViewFragment videoWebViewFragment2;
        WeakReference weakReference = this.b;
        if (weakReference != null && (videoWebViewFragment2 = (VideoWebViewFragment) weakReference.get()) != null) {
            videoWebViewFragment2.t();
        }
        WeakReference weakReference2 = this.b;
        if (weakReference2 != null && (videoWebViewFragment = (VideoWebViewFragment) weakReference2.get()) != null) {
            ad0.m(videoWebViewFragment.m(), videoWebViewFragment.J3());
        }
    }

    @Override // o.f25
    public void y() {
        VideoWebViewActivity videoWebViewActivity;
        WebTabsActivity.a aVar = WebTabsActivity.m;
        WeakReference weakReference = this.i;
        if (weakReference != null) {
            videoWebViewActivity = (VideoWebViewActivity) weakReference.get();
        } else {
            videoWebViewActivity = null;
        }
        aVar.a(videoWebViewActivity);
        S2();
        ad0.j();
    }

    @Override // o.f25
    public void y1() {
        VideoWebViewFragment videoWebViewFragment;
        WeakReference weakReference = this.b;
        if (weakReference != null && (videoWebViewFragment = (VideoWebViewFragment) weakReference.get()) != null) {
            videoWebViewFragment.y1();
        }
    }

    @Override // o.f25
    public void z0() {
        i70.a.c();
    }
}
