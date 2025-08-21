package com.snaptube.ad.guardian;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ad.guardian.entity.InstallingConfig;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.av3;
import o.b03;
import o.bu0;
import o.cr3;
import o.di6;
import o.ee5;
import o.fb1;
import o.gk6;
import o.hk6;
import o.i14;
import o.j10;
import o.m73;
import o.nf3;
import o.qa;
import o.qv3;
import o.tb6;
import o.tu2;
import o.vv7;
import o.wq7;
import o.z35;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001PB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001bJ5\u0010'\u001a\u00020&2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J-\u0010/\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100J+\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u00100J#\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\u0019J\u001b\u00107\u001a\u0004\u0018\u00010\u00042\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010!R\u0014\u0010<\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010;R\u001b\u0010?\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010=\u001a\u0004\b>\u0010\u001bR\u001b\u0010A\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b@\u0010\u001bR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010;R\u001b\u0010O\u001a\u00020L8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/snaptube/ad/guardian/GuardianUtils;", "", "<init>", "()V", "", "pkgName", "", "getPkgDirLastModifiedTime", "(Ljava/lang/String;)J", "Landroid/content/Context;", "context", "packageName", "Landroid/content/pm/PackageInfo;", "getPackageInfo", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/PackageInfo;", "", "isPackageInstalled", "(Landroid/content/Context;Ljava/lang/String;)Z", "urlString", "", "redirectCount", "Lcom/snaptube/ad/guardian/entity/InstallingConfig;", "doRequestPackageNameConfig", "(Landroid/content/Context;Ljava/lang/String;I)Lcom/snaptube/ad/guardian/entity/InstallingConfig;", "getContentRegion", "(Landroid/content/Context;)Ljava/lang/String;", "getLocale", "()Ljava/lang/String;", "getNetworkCountryIso", "getInstallStartPackageNameList", "()Lcom/snaptube/ad/guardian/entity/InstallingConfig;", CampaignEx.JSON_KEY_TIMESTAMP, "getPrefix", "(J)Ljava/lang/String;", "getSuffix", "isFront", "installTime", "pkgInfoInstallTime", "Lo/dd8;", "logInstallStart", "(Landroid/content/Context;Ljava/lang/String;ZJJ)V", "d", "(Landroid/content/Context;)V", SiteExtractLog.INFO_TIME, "tmpTime", "g", "(JJ)J", "a", "(Landroid/content/Context;Ljava/lang/String;I)Ljava/lang/String;", c.a, "b", "(Ljava/lang/String;I)Ljava/lang/String;", h.a, "Ljava/io/InputStream;", "inputStream", "i", "(Ljava/io/InputStream;)Ljava/lang/String;", "num", "j", "Ljava/lang/String;", Format.Fields.TAG, "Lo/i14;", f.c, "appSdcardCacheDir", "e", "appCacheDir", "Lo/qa;", "networkProvider", "Lo/qa;", "getNetworkProvider", "()Lo/qa;", "setNetworkProvider", "(Lo/qa;)V", "Z", "isInjected", "sNetworkCountryIso", "Ljava/util/Random;", "getRandom", "()Ljava/util/Random;", "random", "Injector", "ad_guardian_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nGuardianUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuardianUtils.kt\ncom/snaptube/ad/guardian/GuardianUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
/* loaded from: classes3.dex */
public final class GuardianUtils {
    public static boolean d;
    public static String e;
    @Inject
    public static qa networkProvider;
    @NotNull
    public static final GuardianUtils INSTANCE = new GuardianUtils();
    public static final String a = "GuardianUtils";
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.ad.guardian.GuardianUtils$appSdcardCacheDir$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            return absolutePath + "/android/data/";
        }
    });
    public static final i14 c = b.b(new tu2() { // from class: com.snaptube.ad.guardian.GuardianUtils$appCacheDir$2
        @Override // o.tu2
        @NotNull
        public final String invoke() {
            return "/data/data/";
        }
    });
    public static final i14 f = b.b(new tu2() { // from class: com.snaptube.ad.guardian.GuardianUtils$random$2
        @Override // o.tu2
        public final Random invoke() {
            if (Build.VERSION.SDK_INT > 21) {
                return ThreadLocalRandom.current();
            }
            return new Random();
        }
    });

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/snaptube/ad/guardian/GuardianUtils$Injector;", "", "Lcom/snaptube/ad/guardian/GuardianUtils;", "guardianUtils", "Lo/dd8;", "inject", "(Lcom/snaptube/ad/guardian/GuardianUtils;)V", "ad_guardian_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public interface Injector {
        void inject(@NotNull GuardianUtils guardianUtils);
    }

    public static /* synthetic */ InstallingConfig doRequestPackageNameConfig$default(GuardianUtils guardianUtils, Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return guardianUtils.doRequestPackageNameConfig(context, str, i);
    }

    public final String a(Context context, String str, int i) {
        ProductionEnv.debugLog(a, "doRequest: " + str);
        if (!z35.B(context)) {
            return null;
        }
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        GuardianUtils guardianUtils = INSTANCE;
        guardianUtils.d(context);
        if (networkProvider != null && guardianUtils.getNetworkProvider().b()) {
            try {
                return guardianUtils.c(context, str, i);
            } catch (Exception e2) {
                ProductionEnv.errorLog(a, "Failed to use AdNetworkProvider, falling back to HttpURLConnection: " + e2);
            }
        }
        return INSTANCE.b(str, i);
    }

    public final String b(String str, int i) {
        String i2;
        String str2 = a;
        ProductionEnv.debugLog(str2, "doNetworkRequestWithHttpURLConnection: " + str);
        try {
            URL url = new URL(str);
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
            cr3.d(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setRequestProperty("x-requested-with-version", vv7.y());
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
            int responseCode = httpURLConnection.getResponseCode();
            ProductionEnv.debugLog(str2, " - Status: " + responseCode);
            if (responseCode != 200) {
                switch (responseCode) {
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                        String headerField = httpURLConnection.getHeaderField("Location");
                        if (headerField == null) {
                            headerField = httpURLConnection.getHeaderField(SnapAdConstants.VALUE_FEATURE_LOCATION);
                        }
                        ProductionEnv.debugLog(str2, " - Redirecting: " + headerField);
                        if (headerField != null && wq7.M(headerField, "/", false, 2, null)) {
                            headerField = url.getProtocol() + "://" + url.getHost() + headerField;
                        }
                        if (i < 5 && headerField != null && headerField.length() != 0) {
                            cr3.e(headerField, "newUrl");
                            i2 = b(headerField, i + 1);
                            break;
                        }
                        i2 = null;
                        break;
                    default:
                        ProductionEnv.debugLog(str2, new Exception("Drilling error: Invalid URL, Status: " + responseCode).toString());
                        i2 = null;
                }
            } else {
                i2 = i(httpURLConnection.getInputStream());
                ProductionEnv.debugLog(str2, "result = " + i2);
            }
            httpURLConnection.disconnect();
            return i2;
        } catch (Exception e2) {
            ProductionEnv.errorLog(a + ":doNetworkRequestWithHttpURLConnection", e2);
            return null;
        }
    }

    public final String c(Context context, String str, int i) {
        String str2;
        String str3 = a;
        ProductionEnv.debugLog(str3, "doNetworkRequestWithOkHttp: " + str);
        ee5 a2 = getNetworkProvider().a();
        di6.a s = new di6.a().s(str);
        String y = vv7.y();
        cr3.e(y, "getFullVersion()");
        di6 b2 = s.a("x-requested-with-version", y).d().b();
        gk6 execute = FirebasePerfOkHttpClient.execute(a2.a(b2));
        try {
            int f2 = execute.f();
            ProductionEnv.debugLog(str3, " - Status: " + f2);
            if (f2 != 200) {
                switch (f2) {
                    case MRAID_ERROR_VALUE:
                    case INVALID_IFA_STATUS_VALUE:
                    case 303:
                        String o2 = gk6.o(execute, "Location", null, 2, null);
                        if (o2 == null) {
                            o2 = gk6.o(execute, SnapAdConstants.VALUE_FEATURE_LOCATION, null, 2, null);
                        }
                        ProductionEnv.debugLog(str3, " - Redirecting: " + o2);
                        if (o2 != null && wq7.M(o2, "/", false, 2, null)) {
                            m73 k = b2.k();
                            o2 = k.w() + "://" + k.i() + o2;
                        }
                        if (i < 5 && o2 != null && o2.length() != 0) {
                            str2 = INSTANCE.c(context, o2, i + 1);
                            break;
                        }
                        str2 = null;
                        break;
                    default:
                        throw new Exception("Drilling error: Invalid URL, Status: " + f2);
                }
            } else {
                hk6 a3 = execute.a();
                if (a3 != null) {
                    str2 = a3.string();
                } else {
                    str2 = null;
                }
                ProductionEnv.debugLog(str3, "result = " + str2);
            }
            bu0.a(execute, null);
            return str2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bu0.a(execute, th);
                throw th2;
            }
        }
    }

    public final void d(Context context) {
        if (!d) {
            try {
                ((Injector) fb1.a(context.getApplicationContext())).inject(this);
                d = true;
            } catch (Exception e2) {
                String str = a;
                ProductionEnv.errorLog(str, "Failed to inject AdNetworkProvider: " + e2);
            }
        }
    }

    @Nullable
    public final InstallingConfig doRequestPackageNameConfig(@NotNull Context context, @Nullable String str, int i) {
        String a2;
        cr3.f(context, "context");
        String str2 = a;
        ProductionEnv.debugLog(str2, "doRequest: " + str);
        if (str != null && str.length() != 0 && z35.B(context) && (a2 = a(context, str, i)) != null) {
            try {
                if (a2.length() != 0) {
                    GlobalConfig.setTrackingPackNameListResponse(a2);
                    return (InstallingConfig) new b03().k(a2, InstallingConfig.class);
                }
            } catch (Exception e2) {
                String str3 = a;
                ProductionEnv.logException(str3 + ":doRequestPackageNameConfig", e2);
            }
        }
        return null;
    }

    public final String e() {
        return (String) c.getValue();
    }

    public final String f() {
        return (String) b.getValue();
    }

    public final long g(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        if (j2 != 0) {
            return tb6.d(j, j2);
        }
        return j;
    }

    @Nullable
    public final String getContentRegion(@NotNull Context context) {
        cr3.f(context, "context");
        String networkCountryIso = getNetworkCountryIso(context);
        if (TextUtils.isEmpty(networkCountryIso)) {
            return h(context);
        }
        return networkCountryIso;
    }

    @Nullable
    public final InstallingConfig getInstallStartPackageNameList() {
        try {
            String trackingPackNameListResponse = GlobalConfig.getTrackingPackNameListResponse();
            String str = a;
            ProductionEnv.debugLog(str, "getInstallStartPackageNameList..." + trackingPackNameListResponse);
            if (trackingPackNameListResponse != null && trackingPackNameListResponse.length() != 0) {
                return (InstallingConfig) new b03().k(trackingPackNameListResponse, InstallingConfig.class);
            }
            return null;
        } catch (Throwable th) {
            String str2 = a;
            ProductionEnv.debugLog(str2, "getInstallStartPackageNameList..." + th);
            return null;
        }
    }

    @NotNull
    public final String getLocale() {
        String language = Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        return language + "_" + country;
    }

    @Nullable
    public final String getNetworkCountryIso(@NotNull Context context) {
        String str;
        cr3.f(context, "context");
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        try {
            Object systemService = context.getSystemService(AttributeType.PHONE);
            cr3.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkCountryIso = ((TelephonyManager) systemService).getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale locale = Locale.getDefault();
                cr3.e(locale, "getDefault()");
                str = networkCountryIso.toUpperCase(locale);
                cr3.e(str, "this as java.lang.String).toUpperCase(locale)");
            } else {
                str = null;
            }
        } catch (Exception unused) {
            str = "";
        }
        e = str;
        return str;
    }

    @NotNull
    public final qa getNetworkProvider() {
        qa qaVar = networkProvider;
        if (qaVar != null) {
            return qaVar;
        }
        cr3.w("networkProvider");
        return null;
    }

    @Nullable
    public final PackageInfo getPackageInfo(@NotNull Context context, @NotNull String str) {
        PackageInfo packageInfo;
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        PackageManager packageManager = context.getPackageManager();
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                packageInfo = packageManager.getPackageInfo(str, FragmentTransaction.TRANSIT_EXIT_MASK);
            } else {
                packageInfo = packageManager.getPackageInfo(str, 0);
            }
            return packageInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    public final long getPkgDirLastModifiedTime(@Nullable String str) {
        long j;
        String f2 = f();
        File file = new File(f2 + str + "/cache");
        if (file.exists()) {
            String str2 = a;
            long lastModified = file.lastModified();
            ProductionEnv.debugLog(str2, "lastModified1 = " + lastModified);
            j = file.lastModified();
        } else {
            j = 0;
        }
        String f3 = f();
        File file2 = new File(f3 + str);
        if (file2.exists()) {
            long lastModified2 = file2.lastModified();
            String str3 = a;
            ProductionEnv.debugLog(str3, "lastModified2 = " + lastModified2);
            j = g(j, lastModified2);
        }
        String e2 = e();
        File file3 = new File(e2 + str);
        if (file3.exists()) {
            long lastModified3 = file3.lastModified();
            String str4 = a;
            ProductionEnv.debugLog(str4, "lastModified3 = " + lastModified3);
            return g(j, lastModified3);
        }
        return j;
    }

    @NotNull
    public final String getPrefix(long j) {
        long j2 = j - 1420041600000L;
        String str = "";
        for (int i = 0; i < 7; i++) {
            str = str + j(63 & j2);
            j2 >>= 6;
        }
        return str;
    }

    @NotNull
    public final Random getRandom() {
        Object value = f.getValue();
        cr3.e(value, "<get-random>(...)");
        return (Random) value;
    }

    @NotNull
    public final String getSuffix() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append(j(getRandom().nextInt(64)));
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "result.toString()");
        return sb2;
    }

    public final String h(Context context) {
        String str = null;
        try {
            Object systemService = context.getSystemService(AttributeType.PHONE);
            cr3.d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            str = ((TelephonyManager) systemService).getSimCountryIso();
            if (!TextUtils.isEmpty(str)) {
                Locale locale = Locale.getDefault();
                cr3.e(locale, "getDefault()");
                String upperCase = str.toUpperCase(locale);
                cr3.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
                return upperCase;
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public final String i(InputStream inputStream) {
        if (inputStream != null) {
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
                try {
                    av3 a2 = new qv3().a(inputStreamReader);
                    cr3.e(a2, "JsonParser().parse(reader)");
                    String av3Var = a2.g().toString();
                    bu0.a(inputStreamReader, null);
                    bu0.a(inputStream, null);
                    return av3Var;
                } finally {
                }
            } catch (IOException e2) {
                String str = a;
                ProductionEnv.logException(str + ":stringFromInputString", e2);
            }
        }
        return null;
    }

    public final boolean isPackageInstalled(@NotNull Context context, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        if (getPackageInfo(context, str) != null) {
            return true;
        }
        return false;
    }

    public final String j(long j) {
        char[] charArray = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".toCharArray();
        cr3.e(charArray, "this as java.lang.String).toCharArray()");
        if (0 <= j && j < 64) {
            char c2 = charArray[(int) j];
            StringBuilder sb = new StringBuilder();
            sb.append(c2);
            return sb.toString();
        }
        return "_";
    }

    public final void logInstallStart(@NotNull Context context, @NotNull String str, boolean z, long j, long j2) {
        cr3.f(context, "context");
        cr3.f(str, "packageName");
        nf3 property = new ReportPropertyBuilder().setEventName("Ad").setAction(AdLogV2Action.AD_INSTALL_START.name).setProperty("arg3", str).setProperty("arg_bool", Boolean.valueOf(z)).setProperty("install_start_time", Long.valueOf(j)).setProperty("package_info_install_time", Long.valueOf(j2));
        String str2 = a;
        ProductionEnv.debugLog(str2, "logInstallStart..." + property);
        ((j10) fb1.a(context)).K0().g(property);
    }

    public final void setNetworkProvider(@NotNull qa qaVar) {
        cr3.f(qaVar, "<set-?>");
        networkProvider = qaVar;
    }
}
