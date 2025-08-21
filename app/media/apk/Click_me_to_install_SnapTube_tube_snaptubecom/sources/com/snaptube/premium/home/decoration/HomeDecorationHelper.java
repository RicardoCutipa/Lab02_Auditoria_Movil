package com.snaptube.premium.home.decoration;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.snaptube.premium.home.decoration.HomeDecorationHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.b;
import o.ax7;
import o.cr3;
import o.d03;
import o.dq3;
import o.hi6;
import o.i14;
import o.pc4;
import o.sd4;
import o.si6;
import o.tu2;
import o.v45;
import o.vu0;
import o.xm1;
import o.yc4;
/* loaded from: classes4.dex */
public final class HomeDecorationHelper {
    public static final HomeDecorationHelper a = new HomeDecorationHelper();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.home.decoration.HomeDecorationHelper$onlineConfig$2
        @Override // o.tu2
        public final SharedPreferences invoke() {
            return GlobalConfig.getPrefContent();
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.snaptube.premium.home.decoration.HomeDecorationHelper$localConfig$2
        @Override // o.tu2
        public final SharedPreferences invoke() {
            return GlobalConfig.getGenericSharedPrefs();
        }
    });
    public static volatile HomeDecorationConfig d;

    /* loaded from: classes4.dex */
    public static final class a implements si6 {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ AtomicInteger b;
        public final /* synthetic */ ArrayList c;
        public final /* synthetic */ ArrayList d;

        public a(AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ArrayList arrayList, ArrayList arrayList2) {
            this.a = atomicBoolean;
            this.b = atomicInteger;
            this.c = arrayList;
            this.d = arrayList2;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            HomeDecorationHelper.s(this.a, this.b, this.c, this.d);
            return true;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            HomeDecorationHelper.r(this.a);
            return true;
        }
    }

    public static final void p(AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ArrayList arrayList, ArrayList arrayList2, pc4 pc4Var) {
        cr3.f(atomicBoolean, "$preloadError");
        cr3.f(atomicInteger, "$resourceCnt");
        cr3.f(arrayList, "$lottieRes");
        cr3.f(arrayList2, "$imageRes");
        s(atomicBoolean, atomicInteger, arrayList, arrayList2);
    }

    public static final void q(AtomicBoolean atomicBoolean, Throwable th) {
        cr3.f(atomicBoolean, "$preloadError");
        r(atomicBoolean);
    }

    public static final void r(AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        a.v(false);
    }

    public static final void s(AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ArrayList arrayList, ArrayList arrayList2) {
        if (atomicBoolean.get()) {
            return;
        }
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() == arrayList.size() + arrayList2.size()) {
            a.v(true);
        }
    }

    public final HomeDecorationConfig e() {
        HomeDecorationConfig homeDecorationConfig = d;
        if (homeDecorationConfig == null) {
            return f();
        }
        return homeDecorationConfig;
    }

    public final HomeDecorationConfig f() {
        String string = j().getString("key.home_decoration_config", null);
        if (string == null) {
            return null;
        }
        try {
            return (HomeDecorationConfig) d03.g().k(string, HomeDecorationConfig.class);
        } catch (Exception e) {
            ProductionEnv.printStacktrace(e);
            return null;
        }
    }

    public final String g() {
        return i().getString("home_decoration_id", "");
    }

    public final Intent h() {
        String str;
        HomeDecorationConfig e = e();
        if (e != null) {
            str = e.getIntent();
        } else {
            str = null;
        }
        return dq3.b(str);
    }

    public final SharedPreferences i() {
        Object value = c.getValue();
        cr3.e(value, "<get-localConfig>(...)");
        return (SharedPreferences) value;
    }

    public final SharedPreferences j() {
        Object value = b.getValue();
        cr3.e(value, "<get-onlineConfig>(...)");
        return (SharedPreferences) value;
    }

    public final ResourceUrl k() {
        HomeDecorationConfig e = e();
        if (e == null) {
            return ResourceUrl.Companion.a();
        }
        if (e.isValid() && n()) {
            return l(e);
        }
        return ResourceUrl.Companion.a();
    }

    public final ResourceUrl l(HomeDecorationConfig homeDecorationConfig) {
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        if (v45.b(appContext)) {
            ResourceUrl night = homeDecorationConfig.getNight();
            if (night == null) {
                return homeDecorationConfig.getDay();
            }
            return night;
        }
        return homeDecorationConfig.getDay();
    }

    public final boolean m() {
        HomeDecorationConfig e = e();
        if (e != null && e.isValid() && n()) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        return i().getBoolean("home_decoration_resource_ready", false);
    }

    public final void o() {
        final ArrayList<String> f;
        final ArrayList<String> f2;
        t();
        HomeDecorationConfig e = e();
        if (e != null && e.isValid() && !n()) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            ResourceUrl day = e.getDay();
            ResourceUrl night = e.getNight();
            if (night == null) {
                f = vu0.f(day.getBgHome(), day.getLabel());
            } else {
                f = vu0.f(day.getBgHome(), day.getLabel(), night.getBgHome(), night.getLabel());
            }
            if (night == null) {
                f2 = vu0.f(day.getBgSearch(), day.getIcSearch());
            } else {
                f2 = vu0.f(day.getBgSearch(), day.getIcSearch(), night.getBgSearch(), night.getIcSearch());
            }
            for (String str : f) {
                yc4.w(GlobalConfig.getAppContext(), str).d(new sd4() { // from class: o.r43
                    @Override // o.sd4
                    public final void a(Object obj) {
                        HomeDecorationHelper.p(atomicBoolean, atomicInteger, f, f2, (pc4) obj);
                    }
                }).c(new sd4() { // from class: o.s43
                    @Override // o.sd4
                    public final void a(Object obj) {
                        HomeDecorationHelper.q(atomicBoolean, (Throwable) obj);
                    }
                });
            }
            for (String str2 : f2) {
                ((hi6) com.bumptech.glide.a.v(GlobalConfig.getAppContext()).y(str2).i(xm1.c)).J0(new a(atomicBoolean, atomicInteger, f, f2)).T0();
            }
        }
    }

    public final void t() {
        HomeDecorationConfig f = f();
        d = f;
        if (f == null || !cr3.a(g(), f.getId())) {
            u((f == null || (r0 = f.getId()) == null) ? "" : "");
            v(false);
        }
    }

    public final void u(String str) {
        i().edit().putString("home_decoration_id", str).apply();
    }

    public final void v(boolean z) {
        i().edit().putBoolean("home_decoration_resource_ready", z).apply();
    }
}
