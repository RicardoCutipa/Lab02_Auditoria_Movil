package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class h27 {

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(SnaptubeAdModel snaptubeAdModel) {
            if (snaptubeAdModel != null) {
                snaptubeAdModel.confirmBeacons(this.a, GlobalConfig.getAppContext(), null, null);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging("ParseJsonException", th);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Callable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public SnaptubeAdModel call() {
            return SnaptubeAdModel.create((SnaptubeAPIV1AdModel) d03.b(this.a, SnaptubeAPIV1AdModel.class));
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SnapDataMap.ElementType.values().length];
            a = iArr;
            try {
                iArr[SnapDataMap.ElementType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SnapDataMap.ElementType.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SnapDataMap.ElementType.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SnapDataMap.ElementType.JSON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        rx.c.K(new c(str2)).x0(pu6.a()).W(yh.c()).s0(new a(str), new b());
    }

    public static void b(String str) {
        a("download_end", str);
    }

    public static void c(String str) {
        a("download_start", str);
    }

    public static void d(String str) {
        a("install_end", str);
    }

    public static String e(Context context, String str) {
        try {
            Map a2 = ((j10) fb1.a(context.getApplicationContext())).z().a(1);
            Uri parse = Uri.parse(str);
            String host = parse.getHost();
            String queryParameter = parse.getQueryParameter("referrer");
            if (a2 != null && !TextUtils.isEmpty(queryParameter)) {
                if (!TextUtils.equals(host, "play.google.com") && !str.startsWith("market://details")) {
                    return str;
                }
                String replace = Uri.decode(queryParameter).replace("{version}", String.valueOf(vv7.P(context)));
                String replace2 = replace.replace("{install_days}", "sp_installed_days_" + ((String) a2.get("installDays")));
                String replace3 = replace2.replace("{random_id}", "st_random_id_" + ((String) a2.get("random_id")));
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                Uri.Builder buildUpon = parse.buildUpon();
                buildUpon.clearQuery();
                if (queryParameterNames != null) {
                    for (String str2 : queryParameterNames) {
                        if (!TextUtils.equals("referrer", str2)) {
                            buildUpon.appendQueryParameter(str2, parse.getQueryParameter(str2));
                        }
                    }
                }
                buildUpon.appendQueryParameter("referrer", replace3);
                return buildUpon.build().toString();
            }
            return str;
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("IllegalCharactersUrlException", th);
            return str;
        }
    }

    public static String f(Context context, Intent intent, Set set) {
        List<ResolveInfo> list;
        try {
            list = context.getPackageManager().queryIntentActivities(intent, 0);
        } catch (Exception e) {
            e.printStackTrace();
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (set != null && !set.isEmpty()) {
            for (ResolveInfo resolveInfo : list) {
                if (set.contains(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo.activityInfo.packageName;
                }
            }
        }
        return list.get(0).activityInfo.packageName;
    }

    public static List g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Patterns.WEB_URL.matcher(str);
            while (matcher.find()) {
                String group = matcher.group(0);
                if (!TextUtils.isEmpty(group) && group.contains("http")) {
                    ProductionEnv.debugLog("SelfAdUtils", "url = " + group);
                    arrayList.add(group.trim());
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static Map h(SnapDataMap snapDataMap) {
        List<SnapDataMap.Element> list;
        HashMap hashMap = new HashMap();
        if (snapDataMap != null && (list = snapDataMap.ad_extra) != null) {
            for (SnapDataMap.Element element : list) {
                try {
                    int i = d.a[element.type.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4 && TextUtils.equals(element.name, SnapDataMap.KEY_PASS_THROUGH)) {
                                    p(element.value, hashMap);
                                }
                            } else {
                                hashMap.put(element.name, element.value);
                            }
                        } else {
                            hashMap.put(element.name, Long.valueOf(element.value));
                        }
                    } else {
                        hashMap.put(element.name, Boolean.valueOf(element.value));
                    }
                } catch (Exception e) {
                    ProductionEnv.throwExceptForDebugging("NumFormatException", e);
                }
            }
        }
        return hashMap;
    }

    public static PackageInfo i(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Intent j(Context context, String str) {
        Intent intent = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            intent = Intent.parseUri(str, 1);
        } catch (Exception unused) {
        }
        if (intent == null) {
            intent = new Intent();
            intent.setData(Uri.parse(str));
        }
        if (TextUtils.isEmpty(intent.getPackage())) {
            intent.setPackage(context.getPackageName());
        }
        intent.putExtra("is_show_browser_ad", false);
        return intent;
    }

    public static boolean k(Context context, String str) {
        if (i(context, str) != null) {
            return true;
        }
        return false;
    }

    public static void l(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            String str4 = Build.MODEL;
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            String str6 = Build.VERSION.SDK;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = Build.BRAND;
            if (str7 != null) {
                str5 = str7;
            }
            Uri.Builder buildUpon = Uri.parse("http://callback.ad.snaptube.app/v1/event").buildUpon();
            buildUpon.appendQueryParameter("action", str);
            buildUpon.appendQueryParameter("packageName", str2);
            buildUpon.appendQueryParameter(AttributeType.PHONE, str4);
            buildUpon.appendQueryParameter(GuardianManager.BRAND, str5);
            buildUpon.appendQueryParameter("sdk", str6);
            buildUpon.appendQueryParameter("referrer", str3);
            new dg7(context).n(context, buildUpon.build().toString(), null);
        }
    }

    public static boolean m(Context context, String str) {
        return n(context, str, true, null);
    }

    public static boolean n(Context context, String str, boolean z, Set set) {
        List g;
        String str2;
        boolean z2 = false;
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        String e = e(context, str);
        Context applicationContext = context.getApplicationContext();
        Uri parse = Uri.parse(e);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        intent.putExtra("click_time", SystemClock.elapsedRealtime());
        if (zy2.a(applicationContext) && zy2.b(applicationContext) && (e.startsWith("market://details") || "play.google.com".equals(parse.getHost()))) {
            intent.setPackage("com.android.vending");
            if (r(applicationContext, intent)) {
                return true;
            }
        }
        if (e.startsWith("market://details")) {
            intent.setData(Uri.parse("https://play.google.com/store/apps/details?" + parse.getEncodedQuery()));
        } else if (e.startsWith("intent:")) {
            try {
                intent = Intent.parseUri(e, 1);
                z2 = true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String str3 = null;
        if (URLUtil.isNetworkUrl(intent.getData().toString())) {
            if (!z) {
                str2 = f(applicationContext, intent, set);
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = applicationContext.getPackageName();
            }
            intent.setPackage(str2);
        }
        boolean r = r(applicationContext, intent);
        if (!r) {
            if (z2) {
                str3 = intent.getStringExtra("browser_fallback_url");
                ProductionEnv.debugLog("SelfAdUtils", "BROWSER_FALLBACK_URL url=" + str3);
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = parse.getQueryParameter("fallbackUrl");
                ProductionEnv.debugLog("SelfAdUtils", "fallBackUrl url=" + str3);
            }
            if (TextUtils.isEmpty(str3) && (g = g(e)) != null) {
                Iterator it2 = g.iterator();
                if (it2.hasNext()) {
                    str3 = (String) it2.next();
                    ProductionEnv.debugLog("SelfAdUtils", "findUrls nextUrl = " + str3);
                }
            }
            if (!TextUtils.isEmpty(str3)) {
                return n(context, str3, z, set);
            }
        }
        return r;
    }

    public static boolean o(Context context, String str) {
        Intent j = j(context, str);
        if (j == null) {
            return false;
        }
        return r(context, j);
    }

    public static void p(String str, Map map) {
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt != null && opt != JSONObject.NULL) {
                map.put(next, opt);
            }
        }
    }

    public static boolean q(Context context, Intent intent) {
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return false;
        }
    }

    public static boolean r(Context context, Intent intent) {
        try {
            intent.putExtra("is_show_browser_ad", false);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean s(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            return q(context, launchIntentForPackage);
        }
        return false;
    }

    public static boolean t(Context context, String str) {
        if (s(context, str)) {
            l(context, "log.apk.startup", str, SnaptubeNativeAdModel.NETWORK_NAME);
            return true;
        }
        return false;
    }
}
