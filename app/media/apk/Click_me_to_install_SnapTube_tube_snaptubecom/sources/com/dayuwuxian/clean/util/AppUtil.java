package com.dayuwuxian.clean.util;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.storage.StorageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.bean.SeldomNotifyConfig;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.EventListPopupWindow;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Timer;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import o.co1;
import o.d03;
import o.e08;
import o.fr0;
import o.h27;
import o.i24;
import o.ib8;
import o.jk1;
import o.l31;
import o.lq4;
import o.nr7;
import o.oo;
import o.pu2;
import o.pu6;
import o.r17;
import o.tq0;
import o.vc0;
import o.vc5;
import o.vv7;
import o.w3;
import o.xh;
import o.xp0;
import o.yh;
import rx.c;
/* loaded from: classes2.dex */
public class AppUtil {
    public static final List a = new CopyOnWriteArrayList();
    public static final BigDecimal b;
    public static final BigDecimal c;
    public static final BigDecimal d;
    public static final BigDecimal e;
    public static final BigDecimal f;
    public static final BigDecimal g;
    public static final DecimalFormat h;
    public static final DecimalFormat i;
    public static final DecimalFormat j;
    public static boolean k;

    /* renamed from: com.dayuwuxian.clean.util.AppUtil$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass2 implements i24 {
        public final /* synthetic */ Timer a;

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestory() {
            Timer timer = this.a;
            if (timer != null) {
                timer.cancel();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class PackageStatsObserver extends IPackageStatsObserver.Stub {
        private a appSizeCallback;
        private Map<String, AppInfo> beanMap = new HashMap();
        private int count;

        public PackageStatsObserver(List<AppInfo> list, a aVar) {
            this.appSizeCallback = aVar;
            for (AppInfo appInfo : list) {
                this.beanMap.put(appInfo.getPackageName(), appInfo);
            }
        }

        @Override // android.content.pm.IPackageStatsObserver.Stub
        public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
            AppInfo appInfo;
            this.count++;
            if (packageStats != null && (appInfo = this.beanMap.get(packageStats.packageName)) != null) {
                appInfo.setAppSize(new AppInfo.AppSize(packageStats.codeSize, packageStats.dataSize));
            }
            if (this.count == this.beanMap.size() && this.appSizeCallback != null) {
                ArrayList arrayList = new ArrayList(this.beanMap.values());
                this.appSizeCallback.a(arrayList);
                AppUtil.O(arrayList);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        void a(List list);
    }

    static {
        BigDecimal bigDecimal = new BigDecimal("1024");
        b = bigDecimal;
        BigDecimal multiply = bigDecimal.multiply(new BigDecimal("1024"));
        c = multiply;
        d = multiply.multiply(new BigDecimal("1024"));
        e = new BigDecimal("1000");
        f = bigDecimal.multiply(new BigDecimal("1000"));
        g = multiply.multiply(new BigDecimal("1000"));
        h = new DecimalFormat("0.00#");
        i = new DecimalFormat("0.0#");
        j = new DecimalFormat(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        k = false;
    }

    public static c A(final Context context) {
        return c.m(new c.a() { // from class: o.js
            @Override // o.w3
            public final void call(Object obj) {
                AppUtil.Z(context, (nr7) obj);
            }
        }).x0(pu6.d()).W(yh.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List B(android.content.Context r14, boolean r15) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r3 = 22
            if (r1 < r3) goto L3d
            java.lang.String r1 = "usagestats"
            java.lang.Object r1 = r14.getSystemService(r1)
            r4 = r1
            android.app.usage.UsageStatsManager r4 = (android.app.usage.UsageStatsManager) r4
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r6 = 0
            long r8 = java.lang.System.currentTimeMillis()
            r5 = 3
            java.util.List r4 = r4.queryUsageStats(r5, r6, r8)
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L3e
            java.lang.Object r5 = r4.next()
            android.app.usage.UsageStats r5 = (android.app.usage.UsageStats) r5
            java.lang.String r6 = r5.getPackageName()
            r1.put(r6, r5)
            goto L29
        L3d:
            r1 = r2
        L3e:
            android.content.Context r4 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            java.util.List r5 = y()
            java.util.Iterator r5 = r5.iterator()
        L4e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lee
            java.lang.Object r6 = r5.next()
            android.content.pm.ResolveInfo r6 = (android.content.pm.ResolveInfo) r6
            if (r6 != 0) goto L5d
            goto L4e
        L5d:
            android.content.pm.ActivityInfo r6 = r6.activityInfo
            java.lang.String r6 = r6.packageName
            r7 = 0
            android.content.pm.ApplicationInfo r8 = r4.getApplicationInfo(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L75
            boolean r9 = X(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L73
            if (r9 != 0) goto L4e
            boolean r9 = T(r14, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L73
            if (r9 == 0) goto L7a
            goto L4e
        L73:
            r9 = move-exception
            goto L77
        L75:
            r9 = move-exception
            r8 = r2
        L77:
            r9.printStackTrace()
        L7a:
            java.util.List r9 = o.xp0.i()
            java.util.Iterator r9 = r9.iterator()
        L82:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L9d
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.String r10 = r10.trim()
            java.lang.String r11 = r6.trim()
            boolean r10 = android.text.TextUtils.equals(r10, r11)
            if (r10 == 0) goto L82
            goto L4e
        L9d:
            com.dayuwuxian.clean.bean.AppInfo r9 = new com.dayuwuxian.clean.bean.AppInfo
            r9.<init>()
            if (r8 == 0) goto Lb4
            com.dayuwuxian.clean.bean.AppInfo r10 = r9.setPackageName(r6)
            r10.setApplicationInfo(r8)
            if (r15 == 0) goto Lb4
            java.lang.String r8 = u(r4, r8)
            r9.setName(r8)
        Lb4:
            int r8 = android.os.Build.VERSION.SDK_INT
            if (r8 < r3) goto Le9
            java.lang.Object r8 = r1.get(r6)
            if (r8 == 0) goto Le6
            java.lang.Object r6 = r1.get(r6)
            android.app.usage.UsageStats r6 = (android.app.usage.UsageStats) r6
            long r10 = r6.getLastTimeUsed()
            r9.setLastUsedTime(r10)
            long r10 = java.lang.System.currentTimeMillis()
            long r12 = r9.getLastUsedTime()
            long r10 = r10 - r12
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.DAYS
            r12 = 1
            long r12 = r6.toMillis(r12)
            long r10 = r10 / r12
            int r6 = (int) r10
            r8 = 365(0x16d, float:5.11E-43)
            if (r6 < r8) goto Le9
            r9.setLaunchCount(r7)
            goto Le9
        Le6:
            r9.setLaunchCount(r7)
        Le9:
            r0.add(r9)
            goto L4e
        Lee:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.util.AppUtil.B(android.content.Context, boolean):java.util.List");
    }

    public static int C(Context context) {
        return B(GlobalConfig.getAppContext(), false).size();
    }

    public static co1 D(long j2, long j3, TimeUnit timeUnit, l31 l31Var) {
        return vc5.o(j2, j3, timeUnit).s(xh.c()).x(l31Var, new l31() { // from class: o.is
            @Override // o.l31
            public final void accept(Object obj) {
                ProductionEnv.throwExceptForDebugging((Throwable) obj);
            }
        });
    }

    public static String E(String str) {
        HashMap hashMap = new HashMap(4);
        hashMap.put("GB", GlobalConfig.getAppContext().getString(R$string.GB));
        hashMap.put("MB", GlobalConfig.getAppContext().getString(R$string.MB));
        hashMap.put("KB", GlobalConfig.getAppContext().getString(R$string.KB));
        hashMap.put("B", GlobalConfig.getAppContext().getString(R$string.B));
        String str2 = (String) hashMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }

    public static String F(int i2, int i3, Object... objArr) {
        return GlobalConfig.getAppContext().getResources().getQuantityString(i2, i3, objArr);
    }

    public static c G() {
        return c.m(new c.a() { // from class: o.ks
            @Override // o.w3
            public final void call(Object obj) {
                AppUtil.a0((nr7) obj);
            }
        }).x0(pu6.d()).W(yh.c());
    }

    public static DecimalFormat H(int i2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (e08.b.get() == null) {
                    return h;
                }
                return (DecimalFormat) e08.b.get();
            } else if (e08.a.get() == null) {
                return i;
            } else {
                return (DecimalFormat) e08.a.get();
            }
        } else if (e08.c.get() == null) {
            return j;
        } else {
            return (DecimalFormat) e08.c.get();
        }
    }

    public static List I(List list, int i2) {
        ArrayList arrayList = new ArrayList();
        Set j2 = xp0.j();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AppInfo appInfo = (AppInfo) it2.next();
            if (W(i2, appInfo) && !j2.contains(appInfo.getPackageName())) {
                arrayList.add(appInfo);
            }
        }
        return arrayList;
    }

    public static SeldomNotifyConfig J() {
        SeldomNotifyConfig seldomNotifyConfig;
        try {
            seldomNotifyConfig = (SeldomNotifyConfig) d03.b(GlobalConfig.getSeldomAppNotifyConfig(), SeldomNotifyConfig.class);
        } catch (Exception e2) {
            e2.printStackTrace();
            seldomNotifyConfig = null;
        }
        if (seldomNotifyConfig == null) {
            return SeldomNotifyConfig.getDefault();
        }
        return seldomNotifyConfig;
    }

    public static String K(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static String L(int i2) {
        return GlobalConfig.getAppContext().getString(i2);
    }

    public static String M(int i2, Object... objArr) {
        return GlobalConfig.getAppContext().getString(i2, objArr);
    }

    public static int N(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public static void O(List list) {
        r17.a.a();
        List<AppInfo> I = I(list, GlobalConfig.getDayForAppSortList());
        if (I.isEmpty()) {
            return;
        }
        SeldomNotifyConfig J = J();
        long j2 = 0;
        for (AppInfo appInfo : I) {
            j2 += appInfo.getSize();
        }
        if (xp0.G()) {
            if (J.getFirstShowLimit() * c.longValue() < j2) {
                p0(I);
            }
        } else if (J.getOtherShowLimit() * c.longValue() < j2) {
            p0(I);
        }
    }

    public static boolean P() {
        if (Environment.getExternalStorageState().equals("mounted") && vv7.G().size() > 1) {
            return true;
        }
        return false;
    }

    public static boolean Q(Context context, Intent intent) {
        if (context == null || intent == null || context.getPackageManager().queryIntentActivities(intent, 65536).size() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean R() {
        if (Build.VERSION.SDK_INT < 22) {
            return true;
        }
        return S();
    }

    public static boolean S() {
        int checkOpNoThrow = ((AppOpsManager) GlobalConfig.getAppContext().getSystemService("appops")).checkOpNoThrow("android:get_usage_stats", Process.myUid(), GlobalConfig.getAppContext().getPackageName());
        if (checkOpNoThrow == 3) {
            if (GlobalConfig.getAppContext().checkCallingOrSelfPermission("android.permission.PACKAGE_USAGE_STATS") != 0) {
                return false;
            }
        } else if (checkOpNoThrow != 0) {
            return false;
        }
        return true;
    }

    public static boolean T(Context context, String str) {
        try {
            return true ^ context.getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public static boolean U(Context context) {
        Intent a2;
        if (context == null || (a2 = vc0.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 2)) == null || a2.getIntExtra("plugged", -1) == 0) {
            return false;
        }
        return true;
    }

    public static boolean V(Context context) {
        List<UsageStats> queryUsageStats = ((UsageStatsManager) context.getApplicationContext().getSystemService("usagestats")).queryUsageStats(4, 0L, System.currentTimeMillis());
        if (queryUsageStats != null && !queryUsageStats.isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean W(int i2, AppInfo appInfo) {
        if (appInfo.getLaunchCount() != 0 && (appInfo.getLastUsedTime() == 0 || System.currentTimeMillis() - appInfo.getLastUsedTime() <= TimeUnit.DAYS.toMillis(i2))) {
            return false;
        }
        return true;
    }

    public static boolean X(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            return false;
        }
        int i2 = applicationInfo.flags;
        if ((i2 & 1) == 0 && (i2 & 128) == 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void Y(Context context, nr7 nr7Var) {
        nr7Var.onNext(B(context, true));
        nr7Var.onCompleted();
    }

    public static /* synthetic */ void Z(Context context, nr7 nr7Var) {
        nr7Var.onNext(Integer.valueOf(C(context)));
        nr7Var.onCompleted();
    }

    public static /* synthetic */ void a0(nr7 nr7Var) {
        List<AppInfo> B = B(GlobalConfig.getAppContext(), true);
        for (AppInfo appInfo : B) {
            if (h27.k(GlobalConfig.getAppContext(), appInfo.getPackageName())) {
                appInfo.setLaunchCount(-2);
            }
        }
        nr7Var.onNext(B);
        nr7Var.onCompleted();
    }

    public static /* synthetic */ void b0(EventListPopupWindow eventListPopupWindow, tq0 tq0Var, AdapterView.OnItemClickListener onItemClickListener, AdapterView adapterView, View view, int i2, long j2) {
        eventListPopupWindow.dismiss();
        lq4 lq4Var = (lq4) tq0Var.getItem(i2);
        if (lq4Var != null) {
            if (lq4Var.a() != null) {
                lq4Var.a().a(view, lq4Var);
            }
            if (lq4Var.c() != null) {
                lq4Var.c().a(view, lq4Var);
            }
        }
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i2, j2);
        }
    }

    public static /* synthetic */ void c0(List list) {
        if (list != null && !list.isEmpty()) {
            O(list);
            int unUsedAppSizeLimited = GlobalConfig.getUnUsedAppSizeLimited();
            int unUsedTotalAppSizeLimited = GlobalConfig.getUnUsedTotalAppSizeLimited();
            int dayForAppSortList = GlobalConfig.getDayForAppSortList();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            long j2 = 0;
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                if (W(dayForAppSortList, appInfo) && appInfo.getSize() / c.longValue() > unUsedAppSizeLimited) {
                    j2 += appInfo.getSize();
                    arrayList.add(appInfo);
                }
            }
            if (j2 / c.longValue() > unUsedTotalAppSizeLimited) {
                xp0.b().clear();
                xp0.b().addAll(arrayList);
            }
        }
    }

    public static /* synthetic */ Boolean d0(List list) {
        if (list != null && list.size() > 0) {
            r(list, new a() { // from class: o.ps
                @Override // com.dayuwuxian.clean.util.AppUtil.a
                public final void a(List list2) {
                    AppUtil.c0(list2);
                }
            });
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static /* synthetic */ void e0(Boolean bool) {
    }

    public static boolean g0() {
        boolean isExternalStorageManager;
        if (Build.VERSION.SDK_INT >= 30) {
            isExternalStorageManager = Environment.isExternalStorageManager();
            if (!isExternalStorageManager) {
                return true;
            }
        }
        return false;
    }

    public static boolean h0() {
        if (Build.VERSION.SDK_INT >= 30 && !fr0.a.k(GlobalConfig.getAppContext())) {
            return true;
        }
        return false;
    }

    public static boolean i0() {
        if (Build.VERSION.SDK_INT < 33 && h0()) {
            return true;
        }
        return false;
    }

    public static boolean j() {
        if (GlobalConfig.getCleanAppCacheEnable() && (g0() || i0())) {
            return true;
        }
        return false;
    }

    public static void j0() {
        a.clear();
    }

    public static boolean k() {
        boolean canDrawOverlays;
        boolean canDrawOverlays2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 23) {
            return true;
        }
        Context appContext = GlobalConfig.getAppContext();
        if (i2 < 26) {
            try {
                canDrawOverlays = Settings.canDrawOverlays(appContext);
                return canDrawOverlays;
            } catch (NoSuchElementException e2) {
                e2.printStackTrace();
                return false;
            }
        }
        canDrawOverlays2 = Settings.canDrawOverlays(appContext);
        if (canDrawOverlays2) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) appContext.getSystemService("appops");
        if (appOpsManager != null && appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), appContext.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    public static void k0(View view, List list, final AdapterView.OnItemClickListener onItemClickListener) {
        final EventListPopupWindow eventListPopupWindow = new EventListPopupWindow(view.getContext());
        final tq0 tq0Var = new tq0(list);
        eventListPopupWindow.k0(view);
        eventListPopupWindow.n0(8388613);
        int b2 = jk1.b(view.getContext(), 8);
        if (!ib8.h(view)) {
            b2 = -b2;
        }
        eventListPopupWindow.g(b2);
        eventListPopupWindow.r0(true);
        eventListPopupWindow.C0(true);
        eventListPopupWindow.m0(jk1.b(view.getContext(), 224));
        eventListPopupWindow.y(tq0Var);
        eventListPopupWindow.c(ContextCompat.getDrawable(view.getContext(), R$drawable.shape_corner_8dp_bg));
        eventListPopupWindow.t0(new AdapterView.OnItemClickListener() { // from class: o.ls
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view2, int i2, long j2) {
                AppUtil.b0(EventListPopupWindow.this, tq0Var, onItemClickListener, adapterView, view2, i2, j2);
            }
        });
        eventListPopupWindow.a();
    }

    public static int l(long j2, long j3, int i2) {
        long currentTimeMillis = System.currentTimeMillis() - j2;
        long currentTimeMillis2 = System.currentTimeMillis() - j3;
        TimeUnit timeUnit = TimeUnit.DAYS;
        long j4 = i2;
        if (currentTimeMillis > timeUnit.toMillis(j4) && currentTimeMillis2 > timeUnit.toMillis(j4)) {
            return Long.compare(Math.max(currentTimeMillis2 / timeUnit.toMillis(1L), 0L), Math.max(currentTimeMillis / timeUnit.toMillis(1L), 0L));
        }
        if (currentTimeMillis > timeUnit.toMillis(j4)) {
            return -1;
        }
        if (currentTimeMillis2 > timeUnit.toMillis(j4)) {
            return 1;
        }
        return e08.h(j2).compareTo(e08.h(j3));
    }

    public static List l0(String str) {
        String str2;
        String str3;
        if (str.contains(E("GB"))) {
            str2 = E("GB");
            str3 = str.substring(0, str.indexOf(E("GB")));
        } else if (str.contains(E("KB"))) {
            str2 = E("KB");
            str3 = str.substring(0, str.indexOf(E("KB")));
        } else if (str.contains(E("MB"))) {
            str2 = E("MB");
            str3 = str.substring(0, str.indexOf(E("MB")));
        } else if (str.contains(E("B"))) {
            str2 = E("B");
            str3 = str.substring(0, str.indexOf(E("B")));
        } else {
            str2 = null;
            str3 = null;
        }
        return Arrays.asList(str2, str3);
    }

    public static String m(BigDecimal bigDecimal) {
        if (bigDecimal != null && bigDecimal.floatValue() > 0.0f) {
            if (bigDecimal.compareTo(g) > -1) {
                float floatValue = bigDecimal.divide(d, 2, RoundingMode.HALF_UP).floatValue();
                return H(2).format(floatValue) + GlobalConfig.getAppContext().getString(R$string.GB);
            } else if (bigDecimal.compareTo(f) > -1) {
                BigDecimal bigDecimal2 = c;
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal divide = bigDecimal.divide(bigDecimal2, 1, roundingMode);
                if (divide.longValue() > 100) {
                    return H(0).format(divide.setScale(0, roundingMode).longValue()) + GlobalConfig.getAppContext().getString(R$string.MB);
                }
                return H(1).format(divide.setScale(1, roundingMode).floatValue()) + GlobalConfig.getAppContext().getString(R$string.MB);
            } else if (bigDecimal.compareTo(e) > -1) {
                BigDecimal bigDecimal3 = b;
                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                BigDecimal divide2 = bigDecimal.divide(bigDecimal3, 1, roundingMode2);
                if (divide2.longValue() > 100) {
                    return H(0).format(divide2.setScale(0, roundingMode2).longValue()) + GlobalConfig.getAppContext().getString(R$string.KB);
                }
                return H(1).format(divide2.setScale(1, roundingMode2).floatValue()) + GlobalConfig.getAppContext().getString(R$string.KB);
            } else if (bigDecimal.longValue() > 100) {
                return H(0).format(bigDecimal.setScale(0, RoundingMode.HALF_UP).longValue()) + GlobalConfig.getAppContext().getString(R$string.B);
            } else if (bigDecimal.longValue() > 10) {
                return H(1).format(bigDecimal.setScale(1, RoundingMode.HALF_UP).floatValue()) + GlobalConfig.getAppContext().getString(R$string.B);
            } else {
                float floatValue2 = bigDecimal.setScale(2, RoundingMode.HALF_UP).floatValue();
                return H(2).format(floatValue2) + GlobalConfig.getAppContext().getString(R$string.B);
            }
        }
        return H(2).format(0.0d) + GlobalConfig.getAppContext().getString(R$string.B);
    }

    public static void m0(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.isAdded() && fragment.getContext() != null) {
            try {
                Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
                intent.setData(Uri.parse("package:" + fragment.getContext().getPackageName()));
                if (!Q(fragment.getContext(), intent)) {
                    fragment.startActivityForResult(new Intent("android.settings.USAGE_ACCESS_SETTINGS"), 11);
                } else {
                    fragment.startActivityForResult(intent, 11);
                }
            } catch (Exception e2) {
                ProductionEnv.logException("startUseStatsSetting", e2);
            }
        }
    }

    public static String n(BigDecimal bigDecimal) {
        return H(1).format(bigDecimal.divide(d, 1, RoundingMode.HALF_UP).floatValue()) + "GB";
    }

    public static void n0() {
        o0(false);
    }

    public static int o(float f2, int i2, int i3) {
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float pow = (float) Math.pow(((i2 >> 16) & 255) / 255.0f, 2.2d);
        float pow2 = (float) Math.pow(((i2 >> 8) & 255) / 255.0f, 2.2d);
        float pow3 = (float) Math.pow((i2 & 255) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(((i3 >> 16) & 255) / 255.0f, 2.2d);
        float pow5 = pow3 + (f2 * (((float) Math.pow((i3 & 255) / 255.0f, 2.2d)) - pow3));
        return (Math.round(((float) Math.pow(pow + ((pow4 - pow) * f2), 0.45454545454545453d)) * 255.0f) << 16) | (Math.round((f3 + (((((i3 >> 24) & 255) / 255.0f) - f3) * f2)) * 255.0f) << 24) | (Math.round(((float) Math.pow(pow2 + ((((float) Math.pow(((i3 >> 8) & 255) / 255.0f, 2.2d)) - pow2) * f2), 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(pow5, 0.45454545454545453d)) * 255.0f);
    }

    public static void o0(boolean z) {
        if (Build.VERSION.SDK_INT >= 22 && !R()) {
            return;
        }
        if (k && !z) {
            return;
        }
        k = true;
        z(GlobalConfig.getAppContext()).S(new pu2() { // from class: o.ms
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean d0;
                d0 = AppUtil.d0((List) obj);
                return d0;
            }
        }).s0(new w3() { // from class: o.ns
            @Override // o.w3
            public final void call(Object obj) {
                AppUtil.e0((Boolean) obj);
            }
        }, new w3() { // from class: o.os
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging("AppInfoException", (Throwable) obj);
            }
        });
    }

    public static void p(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, activity.getClass());
        intent.setAction(str);
        intent.setFlags(603979776);
        activity.startActivity(intent);
    }

    public static void p0(List list) {
        r17.a.c(list);
        CleanModule.SELDOM_APP.saveLastBackgroundScanTime();
    }

    public static float q(long j2) {
        return (((float) j2) * 1.0f) / 1048576.0f;
    }

    public static void r(List list, a aVar) {
        try {
            if (list.size() == 0) {
                aVar.a(Collections.emptyList());
                return;
            }
            HashMap hashMap = new HashMap();
            boolean R = R();
            if (Build.VERSION.SDK_INT >= 22 && R) {
                for (UsageStats usageStats : ((UsageStatsManager) GlobalConfig.getAppContext().getSystemService("usagestats")).queryUsageStats(3, 0L, System.currentTimeMillis())) {
                    hashMap.put(usageStats.getPackageName(), usageStats);
                }
            }
            PackageStatsObserver packageStatsObserver = new PackageStatsObserver(list, aVar);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                if (h27.k(GlobalConfig.getAppContext(), appInfo.getPackageName())) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (hashMap.get(appInfo.getPackageName()) != null) {
                        appInfo.setLastUsedTime(((UsageStats) hashMap.get(appInfo.getPackageName())).getLastTimeUsed());
                        if (((int) ((System.currentTimeMillis() - appInfo.getLastUsedTime()) / TimeUnit.DAYS.toMillis(1L))) >= 365) {
                            appInfo.setLaunchCount(0);
                        } else {
                            appInfo.setLaunchCount(-1);
                        }
                    } else if (!R) {
                        appInfo.setLastUsedTime(GlobalConfig.getAppContext().getPackageManager().getPackageInfo(appInfo.getPackageName(), 0).lastUpdateTime);
                        appInfo.setLaunchCount(-1);
                    } else {
                        appInfo.setLaunchCount(0);
                    }
                    if (i2 < 26) {
                        s(appInfo.getPackageName(), packageStatsObserver);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 26 && R) {
                t(list, aVar);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            aVar.a(Collections.emptyList());
        }
    }

    public static void s(String str, IPackageStatsObserver.Stub stub) {
        PackageManager packageManager = GlobalConfig.getAppContext().getPackageManager();
        packageManager.getClass().getMethod("getPackageSizeInfo", String.class, IPackageStatsObserver.class).invoke(packageManager, str, stub);
    }

    public static void t(List list, a aVar) {
        UUID uuid;
        StorageStats queryStatsForUid;
        long appBytes;
        long dataBytes;
        StorageStatsManager a2 = oo.a(GlobalConfig.getAppContext().getSystemService("storagestats"));
        if (((StorageManager) GlobalConfig.getAppContext().getSystemService("storage")) != null && a2 != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                uuid = StorageManager.UUID_DEFAULT;
                queryStatsForUid = a2.queryStatsForUid(uuid, N(GlobalConfig.getAppContext(), appInfo.getPackageName()));
                appBytes = queryStatsForUid.getAppBytes();
                dataBytes = queryStatsForUid.getDataBytes();
                appInfo.setAppSize(new AppInfo.AppSize(appBytes, dataBytes));
            }
            if (aVar != null) {
                aVar.a(list);
                O(list);
            }
        }
    }

    public static String u(PackageManager packageManager, ApplicationInfo applicationInfo) {
        try {
            return applicationInfo.loadLabel(packageManager).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String v(double d2) {
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return "0KB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d3));
            return bigDecimal.setScale(2, 4).toPlainString() + "KB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d4));
            return bigDecimal2.setScale(2, 4).toPlainString() + "MB";
        }
        double d6 = d5 / 1024.0d;
        if (d6 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d5));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d6);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }

    public static Drawable w() {
        return ContextCompat.getDrawable(GlobalConfig.getAppContext(), 17629184);
    }

    public static Drawable x(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return GlobalConfig.getAppContext().getPackageManager().getApplicationInfo(str, 0).loadIcon(GlobalConfig.getAppContext().getPackageManager());
            } catch (Throwable unused) {
            }
        }
        return w();
    }

    public static List y() {
        List list = a;
        if (!list.isEmpty()) {
            return list;
        }
        PackageManager packageManager = GlobalConfig.getAppContext().getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        try {
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            list.clear();
            list.addAll(queryIntentActivities);
            return queryIntentActivities;
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public static c z(final Context context) {
        return c.m(new c.a() { // from class: o.qs
            @Override // o.w3
            public final void call(Object obj) {
                AppUtil.Y(context, (nr7) obj);
            }
        }).x0(pu6.d());
    }
}
