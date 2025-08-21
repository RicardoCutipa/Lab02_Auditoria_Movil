package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.utils.ThreadPool;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.activity.BaseDragonActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.livechat.LiveChatManager;
import com.wandoujia.zendesk.FeedbackUnReadHelper;
import dagger.Lazy;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import net.pubnative.mediation.config.model.RequestTimeModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.di6;
import o.m73;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.HttpStatusException;
/* loaded from: classes4.dex */
public class uh5 {
    public static final String k = "uh5";
    public final Context a;
    public String[][] e;
    public String[][] f;
    public String g;
    public String h;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    Lazy<ee5> j;
    public String b = "unknown";
    public int c = 0;
    public String d = "unknown";
    public boolean i = false;

    /* loaded from: classes4.dex */
    public class a implements kg0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ c b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ m73 d;
        public final /* synthetic */ boolean e;

        public a(String str, c cVar, boolean z, m73 m73Var, boolean z2) {
            this.a = str;
            this.b = cVar;
            this.c = z;
            this.d = m73Var;
            this.e = z2;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            String str = uh5.k;
            ProductionEnv.debugLog(str, "updatePreferencesV2 failed, host:" + this.a + ", error:" + iOException.getClass().getSimpleName() + ", error-message:" + iOException.getMessage());
            c cVar = this.b;
            if (cVar != null) {
                cVar.a(iOException);
            }
            uh5.this.p(ig0Var, iOException, this.c, this.d);
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            bp1.h(this.a);
            c cVar = this.b;
            if (cVar != null && cVar.isCancelled()) {
                return;
            }
            if (gk6Var.f() == 200) {
                Map o2 = uh5.this.o(gk6Var.a().string());
                zf6.c("", 100, "");
                for (Map.Entry entry : o2.entrySet()) {
                    uh5.this.l(this.e, (String) entry.getKey(), (String) entry.getValue());
                }
                uh5.this.i = false;
                c cVar2 = this.b;
                if (cVar2 != null) {
                    cVar2.onSuccess();
                }
                bp1.e();
                RxBus.d().f(1183);
                return;
            }
            zf6.c("", 101, "http code not ok");
            c cVar3 = this.b;
            if (cVar3 != null) {
                cVar3.a(new HttpStatusException(gk6Var.v(), gk6Var.f(), ig0Var.request().k().toString()));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements kg0 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;

        public b(boolean z, String str) {
            this.a = z;
            this.b = str;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            String str = uh5.k;
            ProductionEnv.debugLog(str, "updatePreferencesV1 failed, error = " + iOException.getMessage());
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() != 200) {
                return;
            }
            uh5.this.l(this.a, this.b, gk6Var.a().string());
            uh5.this.i = false;
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(Throwable th);

        boolean isCancelled();

        void onSuccess();
    }

    public uh5(Context context) {
        String str;
        String str2;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        ((com.snaptube.premium.app.a) fb1.a(applicationContext)).m0(this);
        if (BaseDragonActivity.F1()) {
            str = "https://api.thejeu.com/onlineConfig/";
        } else {
            str = "http://staging.api.snaptube.app/onlineConfig/";
        }
        this.g = str;
        if (BaseDragonActivity.F1()) {
            str2 = "https://online-config.thejeu.com/v2/onlineConfig";
        } else {
            str2 = "http://staging.api.snaptube.app/v2/onlineConfig";
        }
        this.h = str2;
        String[] strArr = {GlobalConfig.PREF_CONTENT_CONFIG, this.g + "android-client.json"};
        this.e = new String[][]{new String[]{"pref.switches", this.g + "android-switches.json"}, strArr, new String[]{PubnativeAdModel.PREF_NAME, "https://config.ad.falconnet.app/v2/config?configName=android_ads_for_mediation_merge.json"}, new String[]{"pref.player_guide", j() + "android-player_guide.json"}};
        this.f = new String[][]{new String[]{"pref.switches", "android-switches.json"}, new String[]{GlobalConfig.PREF_CONTENT_CONFIG, "android-client.json"}, new String[]{"pref.player_guide", "android-player_guide.json"}};
    }

    public static void i() {
        String feedbackUrl = GlobalConfig.getFeedbackUrl();
        String str = k;
        ProductionEnv.d(str, "current feedback is" + feedbackUrl + ",clear other notification");
        if (!GlobalConfig.INTERCOM.equalsIgnoreCase(feedbackUrl)) {
            LiveChatManager.n();
        }
        if (!GlobalConfig.ZENDESK.equalsIgnoreCase(feedbackUrl)) {
            FeedbackUnReadHelper.a.f().m(0);
            NotificationManagerCompat.from(GlobalConfig.getAppContext()).cancel(1222);
        }
    }

    public String f(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("v", this.b).appendQueryParameter("vc", String.valueOf(this.c)).appendQueryParameter("u", eb8.g(this.a)).appendQueryParameter("ch", Config.T()).appendQueryParameter("pn", this.d).appendQueryParameter(GuardianManager.LANG, rz3.a()).appendQueryParameter("region", i56.c(this.a)).appendQueryParameter("networkCountryIso", vv7.C(this.a)).appendQueryParameter("random_id", String.valueOf(Config.x1())).appendQueryParameter("bucket", String.valueOf(Config.s())).appendQueryParameter("night", String.valueOf(v45.b(PhoenixApplication.y()))).toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public final String g(String[][] strArr) {
        String str;
        StringBuilder sb = new StringBuilder();
        for (String[] strArr2 : strArr) {
            String str2 = strArr2[0];
            String str3 = strArr2[1];
            String string = this.a.getSharedPreferences(str2, 0).getString("_version", "");
            sb.append(str3);
            sb.append(":");
            sb.append(string);
            sb.append(RequestTimeModel.DELIMITER);
        }
        sb.deleteCharAt(sb.length() - 1);
        try {
            str = URLEncoder.encode(sb.toString(), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            ProductionEnv.throwExceptForDebugging(e);
            str = null;
        }
        return this.h + "?configs[]=" + str;
    }

    public final di6 h(di6 di6Var) {
        return dp1.a(di6Var, bp1.b());
    }

    public final String j() {
        String str;
        if (BaseDragonActivity.F1()) {
            str = "https://api.thejeu.com/onlineConfig/";
        } else {
            str = "http://staging.api.snaptube.app/onlineConfig/";
        }
        this.g = str;
        return str;
    }

    public final void k(SharedPreferences sharedPreferences, JSONObject jSONObject) {
        try {
            SharedPreferences.Editor clear = sharedPreferences.edit().clear();
            JSONArray jSONArray = jSONObject.getJSONArray("config");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                clear.putString(jSONObject2.getString("name"), jSONObject2.getJSONObject("value").toString());
            }
            clear.putString("_version", jSONObject.getString("_version"));
            clear.apply();
            clear.putLong("content_update_time", System.currentTimeMillis());
            clear.apply();
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public final void l(boolean z, String str, String str2) {
        if (!z && q(str, str2)) {
            String str3 = k;
            ProductionEnv.debugLog(str3, "handleResponse online config unchanged : " + str);
            zf6.c(str, Sdk.SDKError.Reason.AD_CONSUMED_VALUE, "sameVersionData");
            return;
        }
        try {
            w(str, new JSONObject(str2), false);
            if ("pref.switches".equals(str) && oa1.a()) {
                ThreadPool.a(new Runnable() { // from class: o.th5
                    @Override // java.lang.Runnable
                    public final void run() {
                        uh5.this.n();
                    }
                });
            }
            if ("pref.switches".equals(str)) {
                RxBus.d().i(new RxBus.d(1161));
            }
            if (GlobalConfig.PREF_CONTENT_CONFIG.equals(str)) {
                i();
            }
            zf6.c(str, 200, "");
            zf6.e();
            this.i = false;
            String str4 = k;
            ProductionEnv.debugLog(str4, "handleResponse online config update success!!! : " + str);
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
            zf6.c(str, 201, e.getMessage());
            String str5 = k;
            ProductionEnv.debugLog(str5, "handleResponse online config update error : " + e.getMessage());
        }
    }

    public void m() {
        try {
            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
            this.b = packageInfo.versionName;
            this.c = packageInfo.versionCode;
            this.d = this.a.getPackageName();
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ void n() {
        fh2.f(this.a, "key.mars_daemon_enable", Config.S3());
    }

    public final Map o(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("configs");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("key");
                String[][] strArr = this.f;
                int length = strArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        String[] strArr2 = strArr[i2];
                        if (strArr2[1].equals(string)) {
                            hashMap.put(strArr2[0], jSONObject.getString("data"));
                            break;
                        }
                        i2++;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return hashMap;
    }

    public final void p(ig0 ig0Var, IOException iOException, boolean z, m73 m73Var) {
        String b2 = dp1.b(ig0Var);
        boolean h = dp1.h(b2, iOException);
        String str = k;
        ProductionEnv.debugLog(str, "domain--hostAddress:" + b2 + ", domainPollution=" + h);
        if (!h) {
            return;
        }
        String c2 = dp1.c(m73Var.i());
        ProductionEnv.debugLog(str, "domain--next nextOnlineBackupDomain=" + c2 + ", isRetry=" + z);
        if (TextUtils.isEmpty(c2)) {
            return;
        }
        bp1.h(c2);
        if (!z) {
            x(null, true);
        }
        fp1.b(c2, b2, m73Var, iOException, dp1.e(), z);
    }

    public final boolean q(String str, String str2) {
        String string = this.a.getSharedPreferences(str, 0).getString("_version", "_old_version");
        return str2.contains("\"_version\":\"" + string + "\"");
    }

    public void r(boolean z) {
        this.i = z;
    }

    public void s(String str) {
        t(str, null);
    }

    public void t(String str, c cVar) {
        x(cVar, false);
        v(PubnativeAdModel.PREF_NAME, "https://config.ad.falconnet.app/v2/config?configName=android_ads_for_mediation_merge.json");
        zf6.d(str);
    }

    public final void u(SharedPreferences.Editor editor, int i, String str, Object obj) {
        String str2;
        if (i < 10) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String replace = next.replace('/', '_');
                    if (!TextUtils.isEmpty(str)) {
                        str2 = str + "/" + replace;
                    } else {
                        str2 = "/" + replace;
                    }
                    u(editor, i + 1, str2, jSONObject.get(next));
                }
                return;
            } else if (!TextUtils.isEmpty(str)) {
                if (obj instanceof Boolean) {
                    editor.putBoolean(str, ((Boolean) obj).booleanValue());
                    return;
                } else if (obj instanceof String) {
                    editor.putString(str, (String) obj);
                    return;
                } else if (obj instanceof Integer) {
                    editor.putInt(str, ((Integer) obj).intValue());
                    return;
                } else if (obj instanceof JSONArray) {
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArray = (JSONArray) obj;
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        hashSet.add(jSONArray.getString(i2));
                    }
                    editor.putStringSet(str, hashSet);
                    return;
                } else {
                    editor.putString(str, obj.toString());
                    return;
                }
            } else {
                throw new IllegalArgumentException("invalid key");
            }
        }
        throw new IllegalArgumentException("max depth reached");
    }

    public final void v(String str, String str2) {
        String string = this.a.getSharedPreferences(str, 0).getString("_version", null);
        m73.a k2 = m73.m(str2).k();
        if (!TextUtils.isEmpty(string)) {
            k2.N("cfgVersion", string);
        }
        di6 b2 = new di6.a().t(k2.N("manufacturer", Build.MANUFACTURER).f()).b();
        String str3 = k;
        ProductionEnv.debugLog(str3, "updatePreference configVersion = " + string);
        FirebasePerfOkHttpClient.enqueue(((ee5) this.j.get()).a(b2), new b(this.i, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:11:0x003d, B:14:0x0047, B:16:0x005f, B:19:0x0067, B:20:0x006c, B:35:0x00ae, B:37:0x00b8, B:40:0x00c2, B:42:0x00c8, B:44:0x00dc, B:70:0x0143, B:46:0x00e7, B:48:0x00eb, B:49:0x00f1, B:51:0x00f5, B:52:0x00ff, B:54:0x0103, B:55:0x010b, B:57:0x0111, B:58:0x011b, B:59:0x011f, B:61:0x0123, B:68:0x0137, B:65:0x012e, B:69:0x013b, B:71:0x0147, B:38:0x00bd, B:26:0x007e, B:28:0x0084, B:30:0x008e, B:33:0x0096, B:31:0x0092), top: B:75:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:11:0x003d, B:14:0x0047, B:16:0x005f, B:19:0x0067, B:20:0x006c, B:35:0x00ae, B:37:0x00b8, B:40:0x00c2, B:42:0x00c8, B:44:0x00dc, B:70:0x0143, B:46:0x00e7, B:48:0x00eb, B:49:0x00f1, B:51:0x00f5, B:52:0x00ff, B:54:0x0103, B:55:0x010b, B:57:0x0111, B:58:0x011b, B:59:0x011f, B:61:0x0123, B:68:0x0137, B:65:0x012e, B:69:0x013b, B:71:0x0147, B:38:0x00bd, B:26:0x007e, B:28:0x0084, B:30:0x008e, B:33:0x0096, B:31:0x0092), top: B:75:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:3:0x000a, B:5:0x0017, B:7:0x0023, B:11:0x003d, B:14:0x0047, B:16:0x005f, B:19:0x0067, B:20:0x006c, B:35:0x00ae, B:37:0x00b8, B:40:0x00c2, B:42:0x00c8, B:44:0x00dc, B:70:0x0143, B:46:0x00e7, B:48:0x00eb, B:49:0x00f1, B:51:0x00f5, B:52:0x00ff, B:54:0x0103, B:55:0x010b, B:57:0x0111, B:58:0x011b, B:59:0x011f, B:61:0x0123, B:68:0x0137, B:65:0x012e, B:69:0x013b, B:71:0x0147, B:38:0x00bd, B:26:0x007e, B:28:0x0084, B:30:0x008e, B:33:0x0096, B:31:0x0092), top: B:75:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(java.lang.String r18, org.json.JSONObject r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.uh5.w(java.lang.String, org.json.JSONObject, boolean):void");
    }

    public final void x(c cVar, boolean z) {
        di6 h = h(new di6.a().s(g(this.f)).b());
        m73 k2 = h.k();
        FirebasePerfOkHttpClient.enqueue(((ee5) this.j.get()).a(h), new a(k2.i(), cVar, z, k2, this.i));
    }
}
