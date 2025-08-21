package com.snaptube.premium.app;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.work.a;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.BaseApplication;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.premium.ConfigurationObservable;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.app.task.ErrorHandleTask;
import com.snaptube.premium.app.task.FeedbackFetchTask;
import com.snaptube.premium.app.task.SensorInitTask;
import com.snaptube.premium.home.decoration.HomeDecorationHelper;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.premium.log.network.DnsDetector;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.titan.TitanConsts;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import dagger.Lazy;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import me.weishu.reflection.Reflection;
import o.a04;
import o.a09;
import o.a76;
import o.b09;
import o.bm4;
import o.bo6;
import o.bx8;
import o.ca4;
import o.ci6;
import o.cj0;
import o.co;
import o.cp1;
import o.de8;
import o.di7;
import o.do6;
import o.ds;
import o.du5;
import o.e24;
import o.e59;
import o.ee5;
import o.eh2;
import o.ei7;
import o.eo2;
import o.er8;
import o.eu6;
import o.f53;
import o.fb1;
import o.fb6;
import o.fe9;
import o.g11;
import o.g15;
import o.g6;
import o.gb8;
import o.gd;
import o.gk2;
import o.h03;
import o.he2;
import o.hm;
import o.ih3;
import o.ii4;
import o.iy8;
import o.iz;
import o.jf6;
import o.jp1;
import o.kg8;
import o.ko3;
import o.kz3;
import o.l03;
import o.lc3;
import o.le8;
import o.ly1;
import o.m44;
import o.m83;
import o.n44;
import o.nc;
import o.nn6;
import o.ny7;
import o.o18;
import o.oe;
import o.oh4;
import o.p71;
import o.pa1;
import o.pe3;
import o.ph4;
import o.q18;
import o.q54;
import o.q84;
import o.qa1;
import o.r84;
import o.rh8;
import o.s27;
import o.s84;
import o.sy6;
import o.tc0;
import o.te;
import o.tg7;
import o.uf7;
import o.ug2;
import o.uh5;
import o.uq0;
import o.ux7;
import o.v26;
import o.vg3;
import o.vj5;
import o.vp;
import o.vr;
import o.vv7;
import o.vy1;
import o.w3;
import o.wx5;
import o.x6;
import o.xc6;
import o.xe5;
import o.xi1;
import o.xu;
import o.y26;
import o.ya7;
import o.yf7;
import o.yp0;
import o.zf7;
/* loaded from: classes4.dex */
public class PhoenixApplication extends BaseApplication implements d.b, s84, a.c {
    public static Handler A;
    public static zf7 B;
    public static MediaFileScanner C;
    public static volatile com.snaptube.plugin.a D;
    public static final LaunchLogger E;
    public static final List F;
    public static boolean G;
    public static final String z;
    public uh5 g;
    public kg8 h;
    public com.snaptube.premium.ads.b i;
    public volatile Lazy k;
    public rx.subjects.a l;
    public ny7 m;
    public volatile com.snaptube.premium.app.d s;
    public volatile String t;
    public volatile String u;
    public boolean x;
    public Object j = new Object();
    @Inject
    Lazy<ih3> n = jp1.a(new a());
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)

    /* renamed from: o  reason: collision with root package name */
    Lazy<ee5> f420o = jp1.a(new b());
    @Inject
    Lazy<lc3> p = jp1.a(new c());
    @Inject
    @Named("YouTubePlayer")
    Lazy<pe3> q = jp1.a(new d());
    public Object r = new Object();
    public a04 v = a04.a;
    public xu w = new xu();
    public vg3 y = new ya7(new h(), "initUserComponent");

    /* loaded from: classes4.dex */
    public class a implements a76 {
        public a() {
        }

        @Override // o.a76
        /* renamed from: a */
        public ih3 get() {
            PhoenixApplication.this.n();
            PhoenixApplication.this.k.get();
            return (ih3) PhoenixApplication.this.n.get();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements a76 {
        public b() {
        }

        @Override // o.a76
        /* renamed from: a */
        public ee5 get() {
            PhoenixApplication.this.n();
            PhoenixApplication.this.k.get();
            return (ee5) PhoenixApplication.this.f420o.get();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements a76 {
        public c() {
        }

        @Override // o.a76
        /* renamed from: a */
        public lc3 get() {
            PhoenixApplication.this.n();
            PhoenixApplication.this.k.get();
            return (lc3) PhoenixApplication.this.p.get();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements a76 {
        public d() {
        }

        @Override // o.a76
        /* renamed from: a */
        public pe3 get() {
            PhoenixApplication.this.n();
            PhoenixApplication.this.k.get();
            return (pe3) PhoenixApplication.this.q.get();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhoenixApplication.this.w.f();
        }
    }

    /* loaded from: classes4.dex */
    public class f implements a76 {
        public final /* synthetic */ PhoenixApplication a;

        public f(PhoenixApplication phoenixApplication) {
            this.a = phoenixApplication;
        }

        @Override // o.a76
        /* renamed from: a */
        public com.snaptube.premium.app.a get() {
            long currentTimeMillis = System.currentTimeMillis();
            com.snaptube.premium.app.a e = com.snaptube.premium.app.b.a().d(new yf7(this.a)).b(new hm(this.a)).c(new vp(this.a)).a(new te(this.a)).f(new sy6(this.a)).e();
            e.E0(this.a);
            if (ProductionEnv.isLoggable()) {
                long currentTimeMillis2 = System.currentTimeMillis();
                String str = PhoenixApplication.z;
                ProductionEnv.d(str, "get AppComponent: " + (currentTimeMillis2 - currentTimeMillis) + ", is UI thread:" + q18.b());
            }
            return e;
        }
    }

    /* loaded from: classes4.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RxBus.d().f(1075);
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhoenixApplication.this.R();
            Context y = PhoenixApplication.y();
            new fb6();
            RxBus.d();
            try {
                com.bumptech.glide.a.c(y);
            } catch (Exception unused) {
            }
        }
    }

    static {
        AppCompatDelegate.J(true);
        z = PhoenixApplication.class.getSimpleName();
        A = new Handler(Looper.getMainLooper());
        E = new LaunchLogger();
        F = new ArrayList<String>() { // from class: com.snaptube.premium.app.PhoenixApplication.1
            {
                add("com.mbridge.msdk.reward.player.MBRewardVideoActivity");
                add("com.mbridge.msdk.activity.MBCommonActivity");
                add("com.mbridge.msdk.out.LoadingActivity");
            }
        };
        G = false;
    }

    public static synchronized zf7 A() {
        zf7 zf7Var;
        String str;
        File x;
        synchronized (PhoenixApplication.class) {
            try {
                if (B == null) {
                    if (eh2.a().a()) {
                        if (vv7.x() != null) {
                            str = x.getAbsolutePath() + "/DataCache";
                        } else {
                            str = BaseApplication.f.getCacheDir() + "/DataCache";
                        }
                    } else {
                        str = BaseApplication.f.getCacheDir() + "/DataCache";
                    }
                    B = new zf7(str);
                }
                zf7Var = B;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zf7Var;
    }

    public static PhoenixApplication B() {
        return (PhoenixApplication) BaseApplication.f;
    }

    public static MediaFileScanner D() {
        if (C == null) {
            C = new MediaFileScanner(BaseApplication.f, B().C());
        }
        return C;
    }

    public static com.snaptube.plugin.a H() {
        com.snaptube.plugin.a aVar = D;
        if (aVar == null) {
            synchronized (PhoenixApplication.class) {
                aVar = new com.snaptube.plugin.a();
                D = aVar;
            }
        }
        return aVar;
    }

    public static TaskMessageCenter J() {
        return ((com.snaptube.premium.app.a) fb1.a(y())).W();
    }

    public static Handler L() {
        return A;
    }

    public static er8 N() {
        return ((com.snaptube.premium.app.a) fb1.a(y())).D();
    }

    public static List O() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(((d.b) y()).b().g());
        arrayList.add(((d.b) y()).b().k());
        return arrayList;
    }

    public static boolean S(Context context) {
        if (PhoenixApplication.class == context.getApplicationContext().getClass()) {
            return true;
        }
        return false;
    }

    public static boolean T() {
        return G;
    }

    public static /* synthetic */ void V() {
        DnsDetector.j(ci6.e(1)).l();
    }

    public static /* synthetic */ void X(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    public static void c0(boolean z2) {
        G = z2;
    }

    public static Context y() {
        return BaseApplication.f;
    }

    public lc3 C() {
        Lazy<lc3> lazy = this.p;
        if (lazy != null) {
            return (lc3) lazy.get();
        }
        return null;
    }

    public ee5 E() {
        return (ee5) this.f420o.get();
    }

    public uh5 F() {
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null) {
                        uh5 uh5Var = new uh5(this);
                        uh5Var.m();
                        this.g = uh5Var;
                    }
                } finally {
                }
            }
        }
        return this.g;
    }

    public synchronized rx.subjects.a G() {
        try {
            if (this.l == null) {
                this.l = rx.subjects.a.W0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.l;
    }

    public xu I() {
        return this.w;
    }

    public ny7 K() {
        if (this.m == null) {
            this.m = new ny7(BaseApplication.f);
        }
        return this.m;
    }

    public synchronized kg8 M() {
        try {
            if (this.h == null) {
                this.h = new kg8();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.h;
    }

    public boolean P() {
        return cj0.k(BaseApplication.f).h(TitanConsts.Component.PAID_LICENSE);
    }

    public final void Q() {
        this.k = jp1.a(new f(this));
    }

    public final void R() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.s == null) {
            synchronized (this.r) {
                try {
                    if (this.s == null) {
                        d0();
                        Z();
                    }
                } finally {
                }
            }
        }
        if (ProductionEnv.isLoggable()) {
            long currentTimeMillis2 = System.currentTimeMillis();
            String str = z;
            StringBuilder sb = new StringBuilder();
            sb.append("initUserComponent: ");
            long j = currentTimeMillis2 - currentTimeMillis;
            sb.append(j);
            sb.append(", is UI thread:");
            sb.append(q18.b());
            ProductionEnv.d(str, sb.toString());
            if (j > 2 && q18.b()) {
                ProductionEnv.errorLog(str, "initUserComponent in ui thread", new RuntimeException());
            }
        }
    }

    public final boolean U(Intent intent) {
        if (intent != null && intent.getComponent() != null) {
            return F.contains(intent.getComponent().getClassName());
        }
        return false;
    }

    public final /* synthetic */ void W(RxBus.d dVar) {
        Intent intent;
        int i = dVar.a;
        Intent intent2 = null;
        if (i != 6 && i != 7) {
            if (i != 1050) {
                if (i == 1183) {
                    r();
                    HomeDecorationHelper.a.o();
                    return;
                }
                return;
            }
        } else {
            d0();
            Object obj = dVar.d;
            if (obj instanceof Intent) {
                intent = (Intent) obj;
            } else {
                intent = null;
            }
            Y(intent);
        }
        p(this.s, ((ih3) this.n.get()).c());
        Object obj2 = dVar.d;
        if (obj2 instanceof Intent) {
            intent2 = (Intent) obj2;
        }
        Y(intent2);
    }

    public final void Y(Intent intent) {
        ArrayList arrayList = new ArrayList(g6.b());
        for (int i = 0; i < arrayList.size(); i++) {
            Activity activity = (Activity) arrayList.get(i);
            if (!activity.isFinishing() && (activity instanceof xe5)) {
                ((xe5) activity).M(((ih3) this.n.get()).b(), intent);
            }
        }
    }

    public final void Z() {
        RxBus.d().c(6, 7, 1050, 1161, 1183).g(RxBus.f).s0(new w3() { // from class: o.xo5
            @Override // o.w3
            public final void call(Object obj) {
                PhoenixApplication.this.W((RxBus.d) obj);
            }
        }, new w3() { // from class: o.yo5
            @Override // o.w3
            public final void call(Object obj) {
                PhoenixApplication.X((Throwable) obj);
            }
        });
    }

    @Override // androidx.work.a.c
    public androidx.work.a a() {
        a.b b2 = new a.b().b(4);
        b2.c(e59.a());
        return b2.a();
    }

    public void a0() {
        LaunchLogger launchLogger = E;
        launchLogger.s(this);
        nc.a.f(launchLogger);
        u();
        t();
        f53.a();
    }

    @Override // com.snaptube.base.BaseApplication, com.dywx.dyframework.base.DyApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        LaunchLogger launchLogger = E;
        launchLogger.K("app_attach_base_context");
        super.attachBaseContext(context);
        BaseApplication.f = this;
        w();
        bo6.z(BaseApplication.f);
        Reflection.c(context);
        di7.a().f(this);
        vy1.h().m(BaseApplication.f);
        launchLogger.j("app_attach_base_context");
    }

    @Override // com.snaptube.premium.app.d.b
    public com.snaptube.premium.app.d b() {
        R();
        return this.s;
    }

    public final void b0(boolean z2) {
        if (z2) {
            n();
        }
        this.v.a(new ei7()).a(new g11(z2)).a(new gk2()).a(new do6(this, z2)).a(new b09(z2)).a(new a09(z2)).a(new ph4()).a(new qa1()).a(new ErrorHandleTask()).a(new he2(z2));
    }

    public final void d0() {
        ih3.b c2 = ((ih3) this.n.get()).c();
        com.snaptube.premium.app.d dVar = this.s;
        if (dVar != null) {
            if (c2 == null && TextUtils.isEmpty(this.t) && TextUtils.isEmpty(this.u)) {
                return;
            }
            if (c2 != null && TextUtils.equals(this.t, c2.getUserId()) && TextUtils.equals(this.u, c2.a().a())) {
                return;
            }
        }
        p(dVar, c2);
    }

    @Override // o.s84
    public q84 get() {
        return new r84();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (fb1.a.equals(str)) {
            n();
            return this.k.get();
        } else if ("user_scope_injector_service".equals(str)) {
            return b();
        } else {
            try {
                return super.getSystemService(str);
            } catch (NullPointerException unused) {
                ProductionEnv.throwExceptForDebugging(new NullPointerException("Missing service: " + str));
                return null;
            }
        }
    }

    public boolean m() {
        return ((m83) oh4.b("IAdsManager")).g();
    }

    public final void n() {
        if (this.k == null) {
            synchronized (this.j) {
                try {
                    if (this.k == null) {
                        Q();
                    }
                } finally {
                }
            }
        }
    }

    public final void o(com.snaptube.premium.app.d dVar) {
        if (dVar == null) {
            return;
        }
        if (dVar.g() != null) {
            dVar.g().d();
        }
        if (dVar.k() != null) {
            dVar.k().d();
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ConfigurationObservable.c(configuration);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (v()) {
            return;
        }
        E.j("app_onCreateMainProcess");
    }

    public void p(com.snaptube.premium.app.d dVar, ih3.b bVar) {
        o(dVar);
        if (bVar == null) {
            q("", "");
        } else {
            q(bVar.getUserId(), bVar.a().a());
        }
    }

    public void q(String str, String str2) {
        this.t = str;
        this.u = str2;
        this.s = ((com.snaptube.premium.app.a) this.k.get()).c0().b(new tg7(this, str)).a(new rh8(this)).build();
        o18.k(new g());
    }

    public final void r() {
        ThreadPool.a(new Runnable() { // from class: o.zo5
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixApplication.V();
            }
        });
    }

    @Keep
    public void registerLocalReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        q54.b(this).c(broadcastReceiver, intentFilter);
    }

    public void s() {
        if (!this.x) {
            this.v.a(new g15()).a(new ca4()).a(new m44(this)).a(new n44()).a(new le8()).a(new v26()).a(new ko3()).a(new s27()).a(new bx8());
            this.x = true;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    public final void t() {
        xi1.a.c(new kz3()).c(new vj5()).c(new eo2()).c(new uq0()).c(new bm4()).c(new iz()).c(new du5()).c(new SensorInitTask()).c(new yp0()).c(new pa1()).c(new y26()).c(new gb8()).c(new jf6()).c(new iy8()).c(new ii4()).c(new l03()).c(new co()).c(new FeedbackFetchTask()).d();
    }

    public final void u() {
        this.v.a(new cp1()).a(new oe()).a(new e24()).a(new nn6()).a(new eu6()).a(new xc6()).a(new ux7()).a(new gd()).a(new wx5()).a(new tc0()).a(new vr()).a(new ds()).a(new ug2()).a(new de8()).a(new h03()).a(new ly1()).a(new fe9());
        A.postDelayed(new e(), TimeUnit.SECONDS.toMillis(15L));
    }

    @Keep
    public void unregisterLocalReceiver(BroadcastReceiver broadcastReceiver) {
        q54.b(this).e(broadcastReceiver);
    }

    public final boolean v() {
        boolean z2;
        String a2 = uf7.a(BaseApplication.f);
        if (a2.contains(":loader")) {
            return true;
        }
        E.K("app_onCreateMainProcess");
        if (a2.equals(getPackageName()) && !a2.contains(":")) {
            z2 = true;
        } else {
            z2 = false;
        }
        b0(z2);
        if (!z2) {
            p71.e("processName", a2);
            return true;
        }
        try {
            a0();
        } catch (Throwable th) {
            p71.b("init_main_process_crash", th);
        }
        return false;
    }

    public final void w() {
        if (Build.BRAND.equalsIgnoreCase("motorola") && Build.VERSION.SDK_INT == 28) {
            try {
                Class<?> cls = Class.forName("java.lang.Daemons$FinalizerWatchdogDaemon");
                Method declaredMethod = cls.getSuperclass().getDeclaredMethod("stop", null);
                declaredMethod.setAccessible(true);
                Field declaredField = cls.getDeclaredField("INSTANCE");
                declaredField.setAccessible(true);
                declaredMethod.invoke(declaredField.get(null), null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public com.snaptube.premium.ads.b x() {
        if (this.i == null) {
            synchronized (PhoenixApplication.class) {
                try {
                    if (this.i == null) {
                        com.snaptube.premium.ads.b bVar = new com.snaptube.premium.ads.b(this);
                        this.i = bVar;
                        bVar.q0();
                    }
                } finally {
                }
            }
        }
        return this.i;
    }

    public String z() {
        return this.t;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        Activity c2;
        if (U(intent) && (c2 = x6.c()) != null) {
            intent.setFlags(intent.getFlags() ^ 268435456);
            c2.startActivity(intent, bundle);
            return;
        }
        super.startActivity(intent, bundle);
    }
}
