package com.phoenix.slog;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.phoenix.slog.SnapTubeLogger;
import com.phoenix.slog.record.log.ILog;
import com.snaptube.dataadapter.exceptions.YouTubeDataAdapterException;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.ExtractorException;
import com.snaptube.premium.log.NonfatalSampleConfig;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.premium.search.plugin.log.TraceContext;
import com.snaptube.premium.search.plugin.log.TraceSearchException;
import com.snaptube.util.ProductionEnv;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.c91;
import o.cj0;
import o.d03;
import o.e08;
import o.ed3;
import o.fb1;
import o.fk2;
import o.gg3;
import o.jo6;
import o.l55;
import o.lo6;
import o.nb6;
import o.q18;
import o.u18;
import o.vv7;
import o.w3;
import o.wg3;
import org.json.JSONObject;
import rx.c;
@Keep
/* loaded from: classes3.dex */
public class SnapTubeLogger implements gg3 {
    private static final String KEY_CHANNEL = "channel";
    private static final String KEY_CPU_ABIS = "cpu_abis";
    private static final String KEY_LANGUAGE = "lang";
    private static final String KEY_LOCALE = "locale";
    private static final String KEY_MANUFACTURER = "manufacturer";
    private static final String KEY_MODEL = "model";
    private static final String KEY_RANDOM_ID = "random_id";
    private static final String KEY_REGION = "region";
    private static final String KEY_SIGNATURE = "signature";
    private static final String KEY_UDID = "udid";
    private static final String NETWORK_INFO = "networkInfo";
    private static final String TAG = "SnapTubeLogger";
    private ed3 nonFatalSampler = new l55();
    private AtomicBoolean isFirebaseInitialized = new AtomicBoolean(false);

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            FirebaseCrashlytics.getInstance().log(ILog.SnapNetworkInfo.b(false).toString());
            if (this.a != null) {
                FirebaseCrashlytics.getInstance().log(this.a);
            }
            FirebaseCrashlytics.getInstance().recordException(new Throwable(this.a, th));
            SnapTubeLoggerManager.Instance.recordLogcat(6, "", "", th);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    private TraceSearchException buildTraceException(Throwable th) {
        TraceSearchException traceSearchException = new TraceSearchException(u18.a(th, null));
        TraceContext.log(getCommonInfo());
        traceSearchException.setTraceItems(TraceContext.getItems());
        return traceSearchException;
    }

    private String execute(Callable<String> callable) {
        try {
            return callable.call();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("empty");
            if (th.getMessage() != null) {
                sb.append("-");
                sb.append(th.getMessage());
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static String getCpuAbis() {
        return e08.y(Arrays.asList(vv7.h()), RequestTimeModel.DELIMITER);
    }

    private Throwable getExtractExceptionFromThrowable(Throwable th) {
        while (!ExtractorException.class.getSimpleName().equals(th.getClass().getSimpleName())) {
            th = th.getCause();
            if (th.getCause() == null) {
                return null;
            }
        }
        return th;
    }

    private String getExtractSimpleMsg(String str, Throwable th) {
        return "url = " + str + ", exception = " + th;
    }

    private NonfatalSampleConfig getNonFatalSampleConfig() {
        String V0 = Config.V0();
        if (!TextUtils.isEmpty(V0)) {
            try {
                return (NonfatalSampleConfig) d03.b(V0, NonfatalSampleConfig.class);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("ParseNonfatalSampleConfigException", e);
            }
        }
        return null;
    }

    private static String getNormalizeExtractLog(Map<String, Object> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder("{\n");
            for (String str : map.keySet()) {
                sb.append("\t");
                sb.append(str);
                sb.append(":");
                recordNormValue(sb, map.get(str));
                sb.append("\n");
            }
            sb.append("}");
            return sb.toString();
        }
        return "";
    }

    private Throwable getSearchExceptionFromThrowable(Throwable th) {
        Throwable th2 = th;
        while (!(th2 instanceof wg3)) {
            if (SearchException.class.getSimpleName().equals(th2.getClass().getSimpleName())) {
                return buildTraceException(th);
            }
            th2 = th2.getCause();
            if (th2.getCause() == null) {
                return null;
            }
        }
        return th2;
    }

    private String getSearchSimpleMsg(String str, String str2, Throwable th) {
        return "id = " + str + ", method = " + str2 + ", exception = " + th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String getSignature(Context context) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        return cj0.m(context.getPackageManager().getPackageInfo(context.getPackageName(), 64));
    }

    private String getYoutubeAdapterSimpleMsg(String str, String str2, Throwable th) {
        return "id = " + str + ", method = " + str2 + ", exception = " + th;
    }

    private Throwable getYoutubeExceptionFromThrowable(Throwable th) {
        while (th != null) {
            if (YouTubeDataAdapterException.class.getSimpleName().equals(th.getClass().getSimpleName())) {
                return th;
            }
            th = th.getCause();
        }
        return null;
    }

    public static void i(String str, String str2) {
        sLogTracker().log(4, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setCrashlyticsInfo$2() throws Exception {
        return Locale.getDefault().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$setCrashlyticsInfo$5() throws Exception {
        return Integer.toString(nb6.a());
    }

    private static void recordNormValue(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else if (obj instanceof Throwable) {
            sb.append("error:");
            sb.append(obj.toString());
        } else if (!obj.getClass().isPrimitive() && !(obj instanceof Number) && !(obj instanceof String)) {
            try {
                sb.append(d03.h(obj));
            } catch (Exception e) {
                sb.append(obj);
                e(e);
            }
        } else {
            sb.append(obj);
        }
    }

    private static gg3 sLogTracker() {
        return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).G0();
    }

    private void setCrashlyticsInfo(final Context context) {
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        String execute = execute(new Callable() { // from class: o.ff7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String g;
                g = eb8.g(context);
                return g;
            }
        });
        firebaseCrashlytics.setUserId(execute);
        c91.a c = new c91.a().c(KEY_CHANNEL, execute(new Callable() { // from class: o.gf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Config.T();
            }
        })).c("lang", execute(new Callable() { // from class: o.hf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return rz3.a();
            }
        })).c("region", execute(new Callable() { // from class: o.if7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String C;
                C = vv7.C(context);
                return C;
            }
        })).c("locale", execute(new Callable() { // from class: o.jf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String lambda$setCrashlyticsInfo$2;
                lambda$setCrashlyticsInfo$2 = SnapTubeLogger.lambda$setCrashlyticsInfo$2();
                return lambda$setCrashlyticsInfo$2;
            }
        })).c(KEY_MANUFACTURER, execute(new Callable() { // from class: o.kf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                str = Build.MANUFACTURER;
                return str;
            }
        })).c("model", execute(new Callable() { // from class: o.lf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                str = Build.MODEL;
                return str;
            }
        })).c(KEY_RANDOM_ID, execute(new Callable() { // from class: o.mf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String lambda$setCrashlyticsInfo$5;
                lambda$setCrashlyticsInfo$5 = SnapTubeLogger.lambda$setCrashlyticsInfo$5();
                return lambda$setCrashlyticsInfo$5;
            }
        })).c(KEY_SIGNATURE, execute(new Callable() { // from class: o.nf7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String signature;
                signature = SnapTubeLogger.getSignature(context);
                return signature;
            }
        })).c(KEY_CPU_ABIS, execute(new Callable() { // from class: o.of7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String cpuAbis;
                cpuAbis = SnapTubeLogger.getCpuAbis();
                return cpuAbis;
            }
        }));
        if (TextUtils.isEmpty(execute)) {
            execute = "empty";
        }
        c.c("udid", execute);
        firebaseCrashlytics.setCustomKeys(c.b());
    }

    public static void v(String str, String str2) {
        sLogTracker().log(2, str, str2);
    }

    public static void w(String str, String str2) {
        sLogTracker().log(5, str, str2);
    }

    public void clearLogDownloadUrl() {
        SnapTubeLoggerManager.Instance.clearDownloadUrl();
    }

    @Override // o.gg3
    public String getCommonInfo() {
        return SnapTubeLoggerManager.Instance.getCommonInfo().toString();
    }

    @Override // o.gg3
    public List<String> getLogDownloadUrl() {
        return SnapTubeLoggerManager.Instance.getRecentDownloadUrls();
    }

    @Override // o.gg3
    @WorkerThread
    public void initialize(Context context) {
        try {
            setCrashlyticsInfo(context);
            this.nonFatalSampler.b(getNonFatalSampleConfig());
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("HistoryException", th);
        }
    }

    @Override // o.gg3
    public boolean isFeedbackExtractLogEnable() {
        return jo6.g();
    }

    @Override // o.gg3
    public void log(int i, String str, String str2) {
        if (i < 6) {
            SnapTubeLoggerManager.Instance.recordLogcat(i, str, str2, null);
            try {
                if (this.isFirebaseInitialized.compareAndSet(false, true)) {
                    fk2.a(PhoenixApplication.y());
                }
                FirebaseCrashlytics.getInstance().log(str2);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
        if (ProductionEnv.isLoggable()) {
            Log.println(i, str, str2);
        }
    }

    @Override // o.gg3
    public void logException(Throwable th) {
        logException("HistoryException", th);
    }

    @Override // o.gg3
    public void logExtractUrlFail(String str, Map<String, Object> map) {
        String str2;
        if (map == null || map.size() == 0) {
            return;
        }
        map.put(NETWORK_INFO, ILog.SnapNetworkInfo.b(false).toString());
        PluginId pluginId = PluginId.SITE_EXTRACTOR;
        String currentVersion = pluginId.getCurrentVersion();
        if (currentVersion == null) {
            currentVersion = pluginId.getRequiredMinVersion();
        }
        map.put(pluginId.getName(), currentVersion);
        String normalizeExtractLog = getNormalizeExtractLog(map);
        if (TextUtils.isEmpty(normalizeExtractLog)) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("extract info empty"));
            return;
        }
        HashMap hashMap = new HashMap();
        Object obj = map.get(SiteExtractLog.INFO_EXCEPTION_NAME);
        if (obj != null) {
            hashMap.put(SiteExtractLog.INFO_EXCEPTION_NAME, (String) obj);
        }
        Object obj2 = map.get(SiteExtractLog.INFO_HOST);
        if (obj2 != null) {
            hashMap.put(SiteExtractLog.INFO_HOST, (String) obj2);
        }
        hashMap.put("plugin_version", currentVersion);
        try {
            str2 = new JSONObject(hashMap).toString();
        } catch (Exception e) {
            ProductionEnv.errorLog(TAG, e.getMessage());
            str2 = null;
        }
        SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
        if (str2 == null) {
            str2 = "";
        }
        snapTubeLoggerManager.recordExtractLog(str, normalizeExtractLog, str2);
    }

    @Override // o.gg3
    public void logSearchFail(String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && th != null) {
            Throwable searchExceptionFromThrowable = getSearchExceptionFromThrowable(th);
            if (searchExceptionFromThrowable == null) {
                d(str, "wrong exception type , e = " + th);
                return;
            }
            SnapTubeLoggerManager.Instance.recordSearchLog(str, str2, searchExceptionFromThrowable);
            return;
        }
        ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("invalid search exception, " + getSearchSimpleMsg(str, str2, th)));
    }

    @Override // o.gg3
    public void logYoutubeDataAdapterFail(String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && th != null) {
            Throwable youtubeExceptionFromThrowable = getYoutubeExceptionFromThrowable(th);
            if (youtubeExceptionFromThrowable == null) {
                d(str, "wrong exception type , e = " + th);
                return;
            }
            SnapTubeLoggerManager.Instance.recordYoutubeDataLog(str, str2, youtubeExceptionFromThrowable);
            return;
        }
        ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("invalid youtube adapter exception, " + getYoutubeAdapterSimpleMsg(str, str2, th)));
    }

    public void reportCommonLog() {
        SnapTubeLoggerManager.Instance.checkFeedbackCommonLog();
    }

    public void startForceReport() {
        lo6.r();
    }

    public static void d(String str, String str2) {
        sLogTracker().log(3, str, str2);
    }

    public static void e(Throwable th) {
        sLogTracker().logException(th);
    }

    @Override // o.gg3
    public void logException(String str, Throwable th) {
        if (this.nonFatalSampler.a(str)) {
            c.O(th).x0(q18.c).s0(new a(str), new b());
        }
    }

    public static void e(String str, Throwable th) {
        w(TAG, str);
        sLogTracker().logException(th);
    }

    public static void e(String str, String str2, Throwable th) {
        w(str, str2);
        sLogTracker().logException(th);
    }

    @Override // o.gg3
    public void logExtractUrlFail(String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str) && th != null) {
            Throwable extractExceptionFromThrowable = getExtractExceptionFromThrowable(th);
            if (extractExceptionFromThrowable == null) {
                d(str, "wrong exception type , e = " + th);
                return;
            }
            SnapTubeLoggerManager.Instance.recordFeedbackExtractLog(str, extractExceptionFromThrowable, str2);
            return;
        }
        ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("invalid extractor exception, " + getExtractSimpleMsg(str, th)));
    }
}
