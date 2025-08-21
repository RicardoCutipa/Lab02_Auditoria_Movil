package com.snaptube.ads.selfbuild;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.ads.selfbuild.AppsName;
import com.snaptube.ads.selfbuild.request.model.AppEvent;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.d03;
import o.di6;
import o.ee5;
import o.fi6;
import o.g17;
import o.gk6;
import o.ig0;
import o.kg0;
import o.ru0;
import o.t73;
import o.wd;
import o.x21;
/* loaded from: classes3.dex */
public class AppsUploadUtils {

    /* loaded from: classes3.dex */
    public static class SecurityUploadData implements Serializable {
        private String data;
        private String key;
        private int length;

        public SecurityUploadData(String str) {
            int length;
            this.data = str;
            if (TextUtils.isEmpty(str)) {
                length = 0;
            } else {
                length = str.length();
            }
            this.length = length;
        }

        public String getEncryptedJsonString() throws Throwable {
            byte[] e = g17.e();
            this.data = g17.a(this.data.getBytes(), e);
            this.key = g17.b(e);
            return "{\"data\":\"" + this.data + "\",\"key\":\"" + this.key + "\",\"length\":\"" + this.length + "\"}";
        }
    }

    /* loaded from: classes3.dex */
    public class a implements kg0 {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ ee5 c;

        public a(Context context, String str, ee5 ee5Var) {
            this.a = context;
            this.b = str;
            this.c = ee5Var;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            ProductionEnv.d("AppsUploadUtils", "report app install failed");
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() == 200) {
                AppsUploadUtils.m(this.a, this.b, this.c);
                ProductionEnv.d("AppsUploadUtils", "report app install success");
                return;
            }
            ProductionEnv.d("AppsUploadUtils", "report app install failed");
        }
    }

    public static void c(Context context) {
        context.getApplicationContext().getSharedPreferences("pref.apps_installed", 0).edit().clear().apply();
    }

    public static Set d(Context context) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        try {
            hashSet2.addAll(Arrays.asList(wd.k().split(RequestTimeModel.DELIMITER)));
        } catch (Exception unused) {
        }
        for (PackageInfo packageInfo : installedPackages) {
            if (hashSet2.contains(packageInfo.packageName) || (packageInfo.applicationInfo.flags & 1) == 0) {
                hashSet.add(new AppsName.AppItem(packageInfo.packageName, packageInfo.firstInstallTime));
            }
        }
        return hashSet;
    }

    public static long e(Context context) {
        return context.getApplicationContext().getSharedPreferences("pref.apps_upload_config", 0).getLong("key.apps_last_upload_time", 0L);
    }

    public static AppsName f(String str, Set set, Set set2, Set set3, Set set4) {
        set3.addAll(set);
        set4.addAll(set2);
        set3.removeAll(set2);
        set4.removeAll(set);
        AppsName appsName = new AppsName();
        appsName.setUdid(str);
        appsName.setAppList(set);
        appsName.setInstalledList(set3);
        appsName.setUninstalledList(set4);
        return appsName;
    }

    public static long g(Context context) {
        return context.getApplicationContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getLong("key.apps_upload_interval", 604800L) * 1000;
    }

    public static Set h(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("pref.apps_installed", 0);
        Set<String> keySet = sharedPreferences.getAll().keySet();
        HashSet hashSet = new HashSet();
        for (String str : keySet) {
            String string = sharedPreferences.getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    hashSet.add((AppsName.AppItem) d03.b(string, AppsName.AppItem.class));
                } catch (Exception unused) {
                }
            }
        }
        return hashSet;
    }

    public static boolean i(Context context, AppsName appsName) {
        if (context == null || appsName == null) {
            return false;
        }
        if (ru0.c(appsName.getInstalledList()) && ru0.c(appsName.getUninstalledList()) && e(context) + g(context) >= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    public static void j(Context context, String str, AppEvent appEvent, ee5 ee5Var) {
        if (appEvent != null && ee5Var != null) {
            try {
                String encryptedJsonString = new SecurityUploadData(appEvent.toJsonString()).getEncryptedJsonString();
                if (encryptedJsonString == null) {
                    return;
                }
                t73.a(ee5Var, "https://api-event.falconnet.app/installapps/realtime", encryptedJsonString, new a(context, str, ee5Var));
            } catch (Throwable unused) {
            }
        }
    }

    public static void k(Context context, Set set, Set set2) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("pref.apps_installed", 0).edit();
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                AppsName.AppItem appItem = (AppsName.AppItem) it2.next();
                if (appItem != null) {
                    edit.remove(appItem.getPackageName());
                }
            }
        }
        if (set != null) {
            Iterator it3 = set.iterator();
            while (it3.hasNext()) {
                AppsName.AppItem appItem2 = (AppsName.AppItem) it3.next();
                if (appItem2 != null) {
                    edit.putString(appItem2.getPackageName(), d03.h(appItem2));
                }
            }
        }
        edit.apply();
    }

    public static void l(Context context) {
        context.getApplicationContext().getSharedPreferences("pref.apps_upload_config", 0).edit().putLong("key.apps_last_upload_time", System.currentTimeMillis()).apply();
    }

    public static void m(Context context, String str, ee5 ee5Var) {
        if (context != null && ee5Var != null) {
            try {
                Set d = d(context.getApplicationContext());
                Set h = h(context.getApplicationContext());
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                try {
                    AppsName f = f(str, d, h, hashSet, hashSet2);
                    if (!i(context, f)) {
                        return;
                    }
                    try {
                        fi6 create = fi6.create(x21.a, new SecurityUploadData(f.toJsonString()).getEncryptedJsonString());
                        di6 b2 = new di6.a().s("https://api-event.falconnet.app/v1/applist").k(create).b();
                        ee5 c = ee5Var.y().k(false).l(false).c();
                        FirebasePerfOkHttpClient.enqueue(c.a(b2), new b(context, hashSet, hashSet2, create, c));
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements kg0 {
        public int a = 0;
        public final /* synthetic */ Context b;
        public final /* synthetic */ Set c;
        public final /* synthetic */ Set d;
        public final /* synthetic */ fi6 e;
        public final /* synthetic */ ee5 f;

        public b(Context context, Set set, Set set2, fi6 fi6Var, ee5 ee5Var) {
            this.b = context;
            this.c = set;
            this.d = set2;
            this.e = fi6Var;
            this.f = ee5Var;
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() == 200) {
                AppsUploadUtils.k(this.b.getApplicationContext(), this.c, this.d);
                AppsUploadUtils.l(this.b.getApplicationContext());
            } else if (gk6Var.u()) {
                int i = this.a + 1;
                this.a = i;
                if (i > 20) {
                    return;
                }
                String l = gk6Var.l("Location");
                if (TextUtils.isEmpty(l)) {
                    return;
                }
                FirebasePerfOkHttpClient.enqueue(this.f.a(new di6.a().s(l).k(this.e).b()), this);
            }
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
        }
    }
}
