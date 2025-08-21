package com.snaptube.premium.activate;

import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import com.google.gson.reflect.TypeToken;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.mixed_list.util.FilterAppNameUtils;
import com.snaptube.premium.activate.ActivateAppManager;
import com.snaptube.premium.activate.model.ActivateApp;
import com.snaptube.premium.activate.model.ActivateAppList;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import o.d03;
import o.fb1;
import o.ho3;
import o.pd1;
import o.pu6;
import o.t77;
import o.v3;
import o.w3;
import o.yh;
/* loaded from: classes3.dex */
public class ActivateAppManager {
    public volatile boolean a;
    public volatile ActivateAppList b;
    public volatile RequestConfig c;
    public final Map d;
    public final Map e;
    public ActivatePos f;
    public volatile long g;
    public final Handler h;
    public final Runnable i;

    @Keep
    /* loaded from: classes3.dex */
    public static class RequestConfig {
        List<App> apps;
        String daysAfterInstall;
        String daysShouldRetry;
        int retryIntervalSeconds;

        @Keep
        /* loaded from: classes3.dex */
        public static class App {
            String appName;
            String intent;
            String packageName;

            private App() {
            }
        }

        private RequestConfig() {
        }
    }

    /* loaded from: classes3.dex */
    public class a implements Callable {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            long h;
            if (ActivateAppManager.this.c != null && ActivateAppManager.this.c.apps != null && System.currentTimeMillis() - ActivateAppManager.this.g >= ActivateAppManager.this.c.retryIntervalSeconds * 1000) {
                Pattern compile = Pattern.compile(ActivateAppManager.this.c.daysAfterInstall);
                Pattern compile2 = Pattern.compile(ActivateAppManager.this.c.daysShouldRetry);
                for (RequestConfig.App app : ActivateAppManager.this.c.apps) {
                    PackageInfo f = ho3.f(GlobalConfig.getAppContext(), app.packageName);
                    if (f != null) {
                        h = f.firstInstallTime;
                    } else {
                        h = FilterAppNameUtils.h(app.appName);
                    }
                    int e = pd1.e(h);
                    if (compile.matcher(String.valueOf(e)).matches() && (ActivateAppManager.this.g <= 0 || compile2.matcher(String.valueOf(e)).matches())) {
                        return FilterAppNameUtils.a.d();
                    }
                }
            }
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivateAppManager.this.o();
        }
    }

    /* loaded from: classes3.dex */
    public static class c {
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;

        public c() {
        }
    }

    /* loaded from: classes3.dex */
    public static class d implements Comparator {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            return cVar2.e - cVar.e;
        }
    }

    /* loaded from: classes3.dex */
    public static class e {
        public static final ActivateAppManager a = new ActivateAppManager();
    }

    public static /* synthetic */ void G(Throwable th) {
    }

    public static /* synthetic */ void H(Throwable th) {
    }

    public static /* synthetic */ void J(Void r0) {
    }

    public static void O(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        t77.g(v(str));
    }

    public static void P(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            t77.g(s(str, str2));
        }
    }

    public static String s(String str, String str2) {
        return "pref.activate_appapp_pos_" + str + "_" + str2;
    }

    public static int t(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        return t77.b(v(str), i);
    }

    public static int u(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return t77.b(s(str, str2), i);
        }
        return i;
    }

    public static String v(String str) {
        return "pref.activate_appapp_total_" + str;
    }

    public static ActivateAppManager w() {
        return e.a;
    }

    public static SharedPreferences x() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.activate_app", 0);
    }

    public final /* synthetic */ void B() {
        this.h.removeCallbacks(this.i);
        if (this.c != null) {
            this.h.postDelayed(this.i, this.c.retryIntervalSeconds * 1000);
        }
    }

    public final /* synthetic */ Void C() {
        List<RequestConfig.App> list;
        this.c = y();
        this.b = (ActivateAppList) d03.c(x().getString("key.activate_app_data", null), new TypeToken<ActivateAppList>() { // from class: com.snaptube.premium.activate.ActivateAppManager.3
        }.getType());
        if (this.c == null) {
            list = null;
        } else {
            list = this.c.apps;
        }
        if (list != null && !list.isEmpty()) {
            for (RequestConfig.App app : list) {
                if (app != null && !TextUtils.isEmpty(app.packageName) && !TextUtils.isEmpty(app.intent)) {
                    this.d.put(app.packageName, app.intent);
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void D(Void r1) {
        K();
    }

    public final /* synthetic */ void E(Throwable th) {
        K();
    }

    public final /* synthetic */ void F(ActivateAppList activateAppList) {
        this.b = activateAppList;
        Q();
        N();
    }

    public final /* synthetic */ Void I() {
        x().edit().putString("key.activate_app_data", d03.h(this.b)).commit();
        return null;
    }

    public final void K() {
        Q();
        this.a = true;
        ActivatePos activatePos = this.f;
        if (activatePos != null) {
            p(activatePos);
        }
        this.h.post(this.i);
    }

    public final void L() {
        rx.c.K(new Callable() { // from class: o.w4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void C;
                C = ActivateAppManager.this.C();
                return C;
            }
        }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.y4
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.this.D((Void) obj);
            }
        }, new w3() { // from class: o.z4
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.this.E((Throwable) obj);
            }
        });
    }

    public final void M(String str) {
        this.g = System.currentTimeMillis();
        ((com.snaptube.premium.app.a) fb1.a(GlobalConfig.getAppContext())).Q0().a(str).x0(pu6.d()).s0(new w3() { // from class: o.d5
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.this.F((ActivateAppList) obj);
            }
        }, new w3() { // from class: o.e5
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.G((Throwable) obj);
            }
        });
    }

    public final void N() {
        rx.c.K(new Callable() { // from class: o.f5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void I;
                I = ActivateAppManager.this.I();
                return I;
            }
        }).x0(pu6.d()).s0(new w3() { // from class: o.g5
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.J((Void) obj);
            }
        }, new w3() { // from class: o.x4
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.H((Throwable) obj);
            }
        });
    }

    public final void Q() {
        List<ActivateApp.Task> list;
        ActivateApp.DayInfo q;
        ActivatePos findPos;
        this.e.clear();
        if (this.b != null && this.b.activeTasks != null) {
            for (ActivateApp activateApp : this.b.activeTasks) {
                int f = pd1.f(activateApp.activeDate, TimeUtils.YYYY_MM_DD);
                ActivateApp.DayInfo r = r(activateApp.launchMax, f);
                if (!TextUtils.isEmpty(activateApp.appName) && !TextUtils.isEmpty(activateApp.packageName) && (list = activateApp.tasks) != null && r != null) {
                    for (ActivateApp.Task task : list) {
                        if (task != null && task.days != null && (q = q(task, f)) != null && (findPos = ActivatePos.findPos(task.pos)) != null) {
                            List list2 = (List) this.e.get(findPos);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                this.e.put(findPos, list2);
                            }
                            c cVar = new c();
                            cVar.a = activateApp.appName;
                            cVar.b = activateApp.packageName;
                            int i = r.times;
                            cVar.c = i;
                            int i2 = q.times;
                            cVar.d = i2;
                            cVar.e = q.priority;
                            if (i > 0 && i2 > 0) {
                                list2.add(cVar);
                            }
                        }
                    }
                }
            }
            d dVar = new d();
            for (Map.Entry entry : this.e.entrySet()) {
                List list3 = (List) entry.getValue();
                if (list3 != null) {
                    Collections.sort(list3, dVar);
                }
            }
        }
    }

    public final void o() {
        rx.c.K(new a()).x0(pu6.d()).W(yh.c()).t0(new w3() { // from class: o.a5
            @Override // o.w3
            public final void call(Object obj) {
                ActivateAppManager.this.z((String) obj);
            }
        }, new w3() { // from class: o.b5
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging("PatternSyntaxException", (Throwable) obj);
            }
        }, new v3() { // from class: o.c5
            @Override // o.v3
            public final void call() {
                ActivateAppManager.this.B();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p(com.snaptube.premium.activate.ActivatePos r8) {
        /*
            r7 = this;
            boolean r0 = r7.a
            if (r0 != 0) goto L7
            r7.f = r8
            return
        L7:
            r0 = 0
            r7.f = r0
            java.util.Map r1 = r7.e
            java.lang.Object r1 = r1.get(r8)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto La4
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L1c
            goto La4
        L1c:
            java.util.Iterator r1 = r1.iterator()
        L20:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La4
            java.lang.Object r2 = r1.next()
            com.snaptube.premium.activate.ActivateAppManager$c r2 = (com.snaptube.premium.activate.ActivateAppManager.c) r2
            android.content.Context r3 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r4 = r2.b
            boolean r3 = o.ho3.k(r3, r4)
            if (r3 != 0) goto L39
            goto L20
        L39:
            java.lang.String r3 = r2.a
            r4 = 0
            int r3 = t(r3, r4)
            com.snaptube.mixed_list.util.FilterAppNameUtils r5 = com.snaptube.mixed_list.util.FilterAppNameUtils.a
            java.lang.String r6 = r2.a
            int r5 = r5.c(r6)
            int r3 = r3 + r5
            java.lang.String r5 = r2.a
            java.lang.String r6 = r8.name
            int r5 = u(r5, r6, r4)
            int r6 = r2.c
            if (r3 >= r6) goto L20
            int r3 = r2.d
            if (r5 >= r3) goto L20
            java.util.Map r1 = r7.d
            java.lang.String r3 = r2.b
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = com.snaptube.dataadapter.utils.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L75
            r3 = 1
            android.content.Intent r1 = android.content.Intent.parseUri(r1, r3)     // Catch: java.net.URISyntaxException -> L6f
            goto L76
        L6f:
            r1 = move-exception
            java.lang.String r3 = "ParseUriException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r3, r1)
        L75:
            r1 = r0
        L76:
            if (r1 == 0) goto L80
            android.content.Context r3 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            boolean r4 = com.snaptube.premium.NavigationManager.q1(r3, r1)
        L80:
            if (r4 != 0) goto L8b
            android.content.Context r1 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r3 = r2.b
            com.snaptube.premium.NavigationManager.v1(r1, r3)
        L8b:
            java.lang.String r1 = r2.a
            O(r1)
            java.lang.String r1 = r2.a
            java.lang.String r3 = r8.name
            P(r1, r3)
            android.content.Context r1 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r2 = r2.b
            java.lang.String r8 = r8.name
            java.lang.String r3 = "internal_deep_link_start"
            o.l04.c(r1, r3, r2, r8, r0)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.activate.ActivateAppManager.p(com.snaptube.premium.activate.ActivatePos):void");
    }

    public final ActivateApp.DayInfo q(ActivateApp.Task task, int i) {
        if (task == null) {
            return null;
        }
        return r(task.days, i);
    }

    public final ActivateApp.DayInfo r(List list, int i) {
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ActivateApp.DayInfo dayInfo = (ActivateApp.DayInfo) it2.next();
            if (dayInfo != null && dayInfo.day == i) {
                return dayInfo;
            }
        }
        return null;
    }

    public final RequestConfig y() {
        try {
            return (RequestConfig) d03.c(Config.l1("key.activate_app_request_config", null), new TypeToken<RequestConfig>() { // from class: com.snaptube.premium.activate.ActivateAppManager.4
            }.getType());
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("ParseJsonException", e2);
            return null;
        }
    }

    public final /* synthetic */ void z(String str) {
        if (!TextUtils.isEmpty(str)) {
            M(str);
        }
    }

    public ActivateAppManager() {
        this.a = false;
        this.i = new b();
        this.e = new HashMap();
        this.d = new ConcurrentHashMap();
        this.h = new Handler(Looper.getMainLooper());
        L();
    }
}
