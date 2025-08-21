package net.pubnative.mediation.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.config.model.PubnativeConfigAPIResponseModel;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativeConfigRequestModel;
import net.pubnative.mediation.config.model.PubnativeDeliveryRuleModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.SnaptubePubnativeConfigAPIResponseModel;
import net.pubnative.mediation.dragger.PubnativeMediationDelegate;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.task.PubnativeHttpTask;
import net.pubnative.mediation.test.Testable;
import net.pubnative.mediation.utils.WaterfallPlugin;
import o.b03;
import o.ca;
import o.d03;
import o.fb1;
import o.o18;
/* loaded from: classes5.dex */
public class PubnativeConfigManager extends Testable {
    private static volatile PubnativeConfigManager pubnativeConfigManager;
    private int maxRequestContinuousFailCount;
    @Inject
    PubnativeMediationDelegate pubnativeMediationDelegate;
    private int requestCounterTimeoutMs;
    public final String PROP_CONFIG_URL = "config_url.pubnative.prop";
    private final String TAG = PubnativeConfigManager.class.getSimpleName();
    private final String SHARED_PREFERENCES_CONFIG = "net.pubnative.mediation";
    private final String CONFIG_STRING_KEY = "config";
    private final String APP_TOKEN_STRING_KEY = "appToken";
    private final String MEDIATION_CONFIG_KEY = "mediation.config";
    private final String TIMESTAMP_LONG_KEY = "config.timestamp";
    private final String REFRESH_LONG_KEY = "refresh";
    private final String APP_TOKEN_KEY = "?app_token=";
    private List<PubnativeConfigRequestModel> sQueue = null;
    private boolean sIdle = true;
    private final Object sQueueLock = new Object();
    public final String PREF_NAME = PubnativeAdModel.PREF_NAME;
    private final int DEFAULT_MAX_REQUEST_CONTINUOUS_FAIL_COUNT = 10;
    private final int DEFAULT_REQUEST_COUNTER_TIMEOUT = 3600;
    private final long INVALID_START_TIME = -1;
    private long startTime = -1;
    private int continuousFailCount = 0;
    private String appToken = null;
    private Long storedTimestamp = null;
    private Long storedRefresh = null;
    private String mediationConfigId = null;
    private final AtomicReference<String> segmentJsonString = new AtomicReference<>();
    private Boolean needUpdateConfig = null;
    private final AtomicBoolean downloadingConfig = new AtomicBoolean(false);
    private final String VALUE_REMOVED = "_removed_";

    /* loaded from: classes5.dex */
    public interface ConfigFetchListener {
        void onMediationConfigFetchError(String str);

        void onMediationConfigFetchSuccess(String str);
    }

    /* loaded from: classes5.dex */
    public interface Injector {
        void injector(PubnativeConfigManager pubnativeConfigManager);
    }

    /* loaded from: classes5.dex */
    public interface Listener {
        void onConfigLoaded(PubnativeConfigModel pubnativeConfigModel);
    }

    /* loaded from: classes5.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Listener b;

        public a(Context context, Listener listener) {
            this.a = context;
            this.b = listener;
        }

        public final /* synthetic */ void b(Listener listener, PubnativeConfigModel pubnativeConfigModel) {
            PubnativeConfigManager.this.invokeLoaded(listener, pubnativeConfigModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            final PubnativeConfigModel storedConfig = PubnativeConfigManager.this.getStoredConfig(this.a);
            final Listener listener = this.b;
            CoroutineKt.a(new Runnable() { // from class: o.ba6
                @Override // java.lang.Runnable
                public final void run() {
                    PubnativeConfigManager.a.this.b(listener, storedConfig);
                }
            });
        }
    }

    /* loaded from: classes5.dex */
    public class b implements ConfigFetchListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ PubnativeConfigRequestModel b;

        public b(long j, PubnativeConfigRequestModel pubnativeConfigRequestModel) {
            this.a = j;
            this.b = pubnativeConfigRequestModel;
        }

        @Override // net.pubnative.mediation.config.PubnativeConfigManager.ConfigFetchListener
        public void onMediationConfigFetchError(String str) {
            String str2 = PubnativeConfigManager.this.TAG;
            ProductionEnv.v(str2, "fetchConfigError: " + str);
            PubnativeConfigManager.this.processConfigResult(this.b, str, false);
        }

        @Override // net.pubnative.mediation.config.PubnativeConfigManager.ConfigFetchListener
        public void onMediationConfigFetchSuccess(String str) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            String str2 = PubnativeConfigManager.this.TAG;
            ProductionEnv.v(str2, "fetchConfigSuccess duration = " + currentTimeMillis);
            PubnativeConfigManager.this.processConfigResult(this.b, str, true);
        }
    }

    /* loaded from: classes5.dex */
    public class c implements PubnativeHttpTask.Listener {
        public final /* synthetic */ PubnativeConfigRequestModel a;

        public c(PubnativeConfigRequestModel pubnativeConfigRequestModel) {
            this.a = pubnativeConfigRequestModel;
        }

        @Override // net.pubnative.mediation.task.PubnativeHttpTask.Listener
        public void onHttpTaskFailed(PubnativeHttpTask pubnativeHttpTask, String str) {
            String str2 = PubnativeConfigManager.this.TAG;
            ProductionEnv.v(str2, "onHttpTaskFailed: " + str);
            PubnativeConfigManager.this.processConfigResult(this.a, str, false);
        }

        @Override // net.pubnative.mediation.task.PubnativeHttpTask.Listener
        public void onHttpTaskSuccess(PubnativeHttpTask pubnativeHttpTask, String str) {
            ProductionEnv.v(PubnativeConfigManager.this.TAG, "onHttpTaskSuccess");
            PubnativeConfigManager.this.processConfigResult(this.a, str, true);
        }
    }

    /* loaded from: classes5.dex */
    public class d implements Runnable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ PubnativeConfigRequestModel b;
        public final /* synthetic */ String c;

        public d(boolean z, PubnativeConfigRequestModel pubnativeConfigRequestModel, String str) {
            this.a = z;
            this.b = pubnativeConfigRequestModel;
            this.c = str;
        }

        public final /* synthetic */ void b(PubnativeConfigRequestModel pubnativeConfigRequestModel, PubnativeConfigModel pubnativeConfigModel, boolean z) {
            PubnativeConfigManager.this.downloadingConfig.set(false);
            PubnativeConfigManager.this.invokeLoaded(pubnativeConfigRequestModel.listener, pubnativeConfigModel);
            PubnativeConfigManager.this.updateRetryInfo(z);
        }

        @Override // java.lang.Runnable
        public void run() {
            final PubnativeConfigModel pubnativeConfigModel;
            if (this.a) {
                PubnativeConfigManager pubnativeConfigManager = PubnativeConfigManager.this;
                PubnativeConfigRequestModel pubnativeConfigRequestModel = this.b;
                pubnativeConfigModel = pubnativeConfigManager.processConfigDownloadResponse(pubnativeConfigRequestModel.context, pubnativeConfigRequestModel.getAppToken(), this.c);
            } else {
                pubnativeConfigModel = null;
            }
            if (pubnativeConfigModel == null) {
                pubnativeConfigModel = PubnativeConfigManager.this.getStoredConfig(this.b.context);
            }
            PubnativeConfigManager.this.segmentJsonString.set(PubnativeConfigManager.this.getSegmentFromConfigModel(pubnativeConfigModel));
            final PubnativeConfigRequestModel pubnativeConfigRequestModel2 = this.b;
            final boolean z = this.a;
            CoroutineKt.a(new Runnable() { // from class: o.ca6
                @Override // java.lang.Runnable
                public final void run() {
                    PubnativeConfigManager.d.this.b(pubnativeConfigRequestModel2, pubnativeConfigModel, z);
                }
            });
        }
    }

    private PubnativeConfigManager(Context context) {
        this.maxRequestContinuousFailCount = 10;
        this.requestCounterTimeoutMs = 3600000;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
        if (sharedPreferences != null) {
            this.maxRequestContinuousFailCount = sharedPreferences.getInt("/adsconfig_request_retry/max_request_continuous_fail_count", 10);
            this.requestCounterTimeoutMs = sharedPreferences.getInt("/adsconfig_request_retry/request_counter_timeout", 3600) * 1000;
        }
    }

    private void executeOnBackgroundThread(Runnable runnable) {
        if (o18.c()) {
            ThreadPool.a(runnable);
        } else {
            runnable.run();
        }
    }

    public static PubnativeConfigManager getInstance(Context context) {
        if (pubnativeConfigManager == null) {
            synchronized (PubnativeConfigManager.class) {
                try {
                    if (pubnativeConfigManager == null) {
                        pubnativeConfigManager = new PubnativeConfigManager(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return pubnativeConfigManager;
    }

    private void getNextConfig(PubnativeConfigRequestModel pubnativeConfigRequestModel) {
        String str = this.TAG;
        ProductionEnv.v(str, "getNextConfig: " + pubnativeConfigRequestModel.getAppToken());
        if (pubnativeConfigRequestModel.context != null && !TextUtils.isEmpty(pubnativeConfigRequestModel.getAppToken())) {
            Boolean bool = this.needUpdateConfig;
            if ((bool != null && bool.booleanValue()) || !TextUtils.equals(getStoredAppToken(pubnativeConfigRequestModel.context), pubnativeConfigRequestModel.getAppToken())) {
                this.needUpdateConfig = Boolean.FALSE;
                downloadConfig(pubnativeConfigRequestModel);
                return;
            }
            serveStoredConfig(pubnativeConfigRequestModel.context, pubnativeConfigRequestModel.listener);
            if (configNeedsUpdate(pubnativeConfigRequestModel.context, pubnativeConfigRequestModel.getAppToken())) {
                PubnativeConfigRequestModel pubnativeConfigRequestModel2 = new PubnativeConfigRequestModel();
                pubnativeConfigRequestModel2.context = pubnativeConfigRequestModel.context;
                pubnativeConfigRequestModel2.listener = null;
                pubnativeConfigRequestModel2.parameters = new HashMap(pubnativeConfigRequestModel.parameters);
                pubnativeConfigRequestModel2.setAppToken(pubnativeConfigRequestModel.getAppToken());
                downloadConfig(pubnativeConfigRequestModel2);
                return;
            }
            return;
        }
        invokeLoaded(pubnativeConfigRequestModel.listener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSegmentFromConfigModel(PubnativeConfigModel pubnativeConfigModel) {
        Map<String, Integer> map;
        if (pubnativeConfigModel != null && (map = pubnativeConfigModel.segment) != null && !map.isEmpty()) {
            return d03.h(pubnativeConfigModel.segment);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        if (r5.isNullOrEmpty() != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized net.pubnative.mediation.config.model.PubnativeConfigModel getStoredConfig(android.content.Context r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r5 = r4.getStoredConfigString(r5)     // Catch: java.lang.Throwable -> L32
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L32
            r1 = 0
            if (r0 != 0) goto L34
            o.b03 r0 = new o.b03     // Catch: java.lang.Throwable -> L1a
            r0.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.Class<net.pubnative.mediation.config.model.PubnativeConfigModel> r2 = net.pubnative.mediation.config.model.PubnativeConfigModel.class
            java.lang.Object r5 = r0.k(r5, r2)     // Catch: java.lang.Throwable -> L1a
            net.pubnative.mediation.config.model.PubnativeConfigModel r5 = (net.pubnative.mediation.config.model.PubnativeConfigModel) r5     // Catch: java.lang.Throwable -> L1a
            goto L35
        L1a:
            r5 = move-exception
            java.lang.String r0 = r4.TAG     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r2.<init>()     // Catch: java.lang.Throwable -> L32
            java.lang.String r3 = "getStoredConfig - Error: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L32
            r2.append(r5)     // Catch: java.lang.Throwable -> L32
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L32
            com.snaptube.util.ProductionEnv.errorLog(r0, r5)     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r5 = move-exception
            goto L41
        L34:
            r5 = r1
        L35:
            if (r5 == 0) goto L3e
            boolean r0 = r5.isNullOrEmpty()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L3e
            goto L3f
        L3e:
            r1 = r5
        L3f:
            monitor-exit(r4)
            return r1
        L41:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.pubnative.mediation.config.PubnativeConfigManager.getStoredConfig(android.content.Context):net.pubnative.mediation.config.model.PubnativeConfigModel");
    }

    private String getSystemProperty(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getDeclaredMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(null, str);
            if ("_removed_".equals(str3)) {
                return str2;
            }
            return str3;
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processConfigResult(PubnativeConfigRequestModel pubnativeConfigRequestModel, String str, boolean z) {
        executeOnBackgroundThread(new d(z, pubnativeConfigRequestModel, str));
    }

    private boolean shouldDownloadConfig() {
        if (this.continuousFailCount >= this.maxRequestContinuousFailCount && System.currentTimeMillis() - this.startTime < this.requestCounterTimeoutMs) {
            return false;
        }
        return true;
    }

    private void updateDeliveryManagerCache(Context context, PubnativeConfigModel pubnativeConfigModel) {
        PubnativeConfigModel storedConfig;
        ProductionEnv.v(this.TAG, "updateDeliveryManagerCache");
        if (pubnativeConfigModel == null || (storedConfig = getStoredConfig(context)) == null) {
            return;
        }
        for (String str : storedConfig.placements.keySet()) {
            PubnativePlacementModel pubnativePlacementModel = pubnativeConfigModel.placements.get(str);
            PubnativePlacementModel pubnativePlacementModel2 = storedConfig.placements.get(str);
            if (pubnativePlacementModel == null) {
                PubnativeDeliveryManager.resetHourlyImpressionCount(context, str);
                PubnativeDeliveryManager.resetDailyImpressionCount(context, str);
                PubnativeDeliveryManager.resetPacingCalendar(str);
            } else if (pubnativePlacementModel2 != null) {
                if (pubnativePlacementModel2.delivery_rule.imp_cap_hour != pubnativePlacementModel.delivery_rule.imp_cap_hour) {
                    PubnativeDeliveryManager.resetHourlyImpressionCount(context, str);
                }
                if (pubnativePlacementModel2.delivery_rule.imp_cap_day != pubnativePlacementModel.delivery_rule.imp_cap_day) {
                    PubnativeDeliveryManager.resetDailyImpressionCount(context, str);
                }
                PubnativeDeliveryRuleModel pubnativeDeliveryRuleModel = pubnativePlacementModel2.delivery_rule;
                int i = pubnativeDeliveryRuleModel.pacing_cap_minute;
                PubnativeDeliveryRuleModel pubnativeDeliveryRuleModel2 = pubnativePlacementModel.delivery_rule;
                if (i != pubnativeDeliveryRuleModel2.pacing_cap_minute || pubnativeDeliveryRuleModel.pacing_cap_hour != pubnativeDeliveryRuleModel2.pacing_cap_hour) {
                    PubnativeDeliveryManager.resetPacingCalendar(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRetryInfo(boolean z) {
        if (!z && (this.startTime <= 0 || System.currentTimeMillis() - this.startTime < this.requestCounterTimeoutMs)) {
            if (this.continuousFailCount == 0) {
                this.startTime = System.currentTimeMillis();
            }
            this.continuousFailCount++;
            return;
        }
        this.startTime = -1L;
        this.continuousFailCount = 0;
    }

    public void clean(Context context) {
        ProductionEnv.v(this.TAG, "clean");
        setStoredAppToken(context, null);
        setStoredTimestamp(context, null);
        setStoredRefresh(context, null);
        setStoredConfig(context, null);
    }

    public boolean configNeedsUpdate(Context context, String str) {
        if (context == null) {
            ProductionEnv.w(this.TAG, "configNeedsUpdate return because of context is null.");
            return true;
        } else if (getStoredConfig(context) == null) {
            ProductionEnv.w(this.TAG, "configNeedsUpdate return because of stored config is null or empty.");
            return true;
        } else {
            String storedAppToken = getStoredAppToken(context);
            if (!TextUtils.isEmpty(storedAppToken) && !TextUtils.isEmpty(str) && storedAppToken.equals(str)) {
                String a2 = ca.a(context);
                String mediationConfigID = getMediationConfigID(context);
                if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(mediationConfigID) && a2.equals(mediationConfigID)) {
                    Long storedRefresh = getStoredRefresh(context);
                    Long storedTimestamp = getStoredTimestamp(context);
                    if (storedRefresh != null && storedTimestamp != null) {
                        if (TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - storedTimestamp.longValue()) >= storedRefresh.longValue()) {
                            return true;
                        }
                        return false;
                    }
                    ProductionEnv.w(this.TAG, "configNeedsUpdate return because of Invalid/unset refresh or timestamp value.");
                    return true;
                }
                ProductionEnv.w(this.TAG, "configNeedsUpdate return because of mediation config ID changed.");
                return true;
            }
            ProductionEnv.w(this.TAG, "configNeedsUpdate return because of appToken not matched.");
            return true;
        }
    }

    public PubnativeConfigRequestModel dequeueRequest() {
        PubnativeConfigRequestModel pubnativeConfigRequestModel;
        ProductionEnv.v(this.TAG, "dequeueRequest");
        synchronized (this.sQueueLock) {
            try {
                List<PubnativeConfigRequestModel> list = this.sQueue;
                if (list != null && list.size() > 0) {
                    pubnativeConfigRequestModel = this.sQueue.remove(0);
                } else {
                    pubnativeConfigRequestModel = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pubnativeConfigRequestModel;
    }

    public void doNextConfigRequest() {
        PubnativeConfigRequestModel dequeueRequest;
        ProductionEnv.v(this.TAG, "doNextConfigRequest");
        if (this.sIdle && (dequeueRequest = dequeueRequest()) != null) {
            this.sIdle = false;
            getNextConfig(dequeueRequest);
        }
    }

    public synchronized void downloadConfig(PubnativeConfigRequestModel pubnativeConfigRequestModel) {
        try {
            ProductionEnv.v(this.TAG, "downloadConfig");
            if (pubnativeConfigRequestModel.context != null && !TextUtils.isEmpty(pubnativeConfigRequestModel.getAppToken())) {
                if (this.downloadingConfig.compareAndSet(false, true)) {
                    Uri.Builder buildUpon = Uri.parse(getConfigDownloadBaseUrl(pubnativeConfigRequestModel.context)).buildUpon();
                    for (String str : pubnativeConfigRequestModel.parameters.keySet()) {
                        buildUpon.appendQueryParameter(str, pubnativeConfigRequestModel.parameters.get(str));
                    }
                    buildUpon.appendQueryParameter("manufacturer", Build.MANUFACTURER);
                    String uri = buildUpon.build().toString();
                    long currentTimeMillis = System.currentTimeMillis();
                    String str2 = this.TAG;
                    ProductionEnv.v(str2, "downloadConfigurl >> " + uri);
                    if (!shouldDownloadConfig()) {
                        invokeLoaded(pubnativeConfigRequestModel.listener, null);
                        return;
                    }
                    if (this.pubnativeMediationDelegate == null) {
                        ((Injector) fb1.a(pubnativeConfigRequestModel.context)).injector(this);
                    }
                    PubnativeMediationDelegate pubnativeMediationDelegate = this.pubnativeMediationDelegate;
                    if (pubnativeMediationDelegate != null) {
                        pubnativeMediationDelegate.fetchMediationConfig(uri, new b(currentTimeMillis, pubnativeConfigRequestModel));
                    } else {
                        PubnativeHttpTask pubnativeHttpTask = new PubnativeHttpTask(pubnativeConfigRequestModel.context);
                        pubnativeHttpTask.setListener(new c(pubnativeConfigRequestModel));
                        pubnativeHttpTask.execute(uri);
                    }
                } else {
                    invokeLoaded(pubnativeConfigRequestModel.listener, null);
                }
            } else {
                serveStoredConfig(pubnativeConfigRequestModel.context, pubnativeConfigRequestModel.listener);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void enqueueRequest(PubnativeConfigRequestModel pubnativeConfigRequestModel) {
        ProductionEnv.v(this.TAG, "enqueueRequest");
        if (pubnativeConfigRequestModel != null) {
            synchronized (this.sQueueLock) {
                try {
                    if (this.sQueue == null) {
                        this.sQueue = new ArrayList();
                    }
                    this.sQueue.add(pubnativeConfigRequestModel);
                } finally {
                }
            }
        }
    }

    public synchronized void getConfig(Context context, String str, Map<String, String> map, Listener listener) {
        try {
            String str2 = this.TAG;
            ProductionEnv.v(str2, "getConfig: " + str);
            if (context != null && !TextUtils.isEmpty(str)) {
                if (listener != null) {
                    PubnativeConfigRequestModel pubnativeConfigRequestModel = new PubnativeConfigRequestModel();
                    pubnativeConfigRequestModel.context = context;
                    pubnativeConfigRequestModel.listener = listener;
                    pubnativeConfigRequestModel.parameters = map;
                    pubnativeConfigRequestModel.setAppToken(str);
                    enqueueRequest(pubnativeConfigRequestModel);
                    doNextConfigRequest();
                }
            } else {
                invokeLoaded(listener, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getConfigDownloadBaseUrl(Context context) {
        ProductionEnv.v(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, "mediation config url: https://config.ad.falconnet.app/v2/config?configName=android_ads_for_mediation_merge.json");
        return "https://config.ad.falconnet.app/v2/config?configName=android_ads_for_mediation_merge.json";
    }

    public Long getLongSharedPreference(Context context, String str) {
        ProductionEnv.v(this.TAG, "getLongSharedPreference");
        SharedPreferences sharedPreferences = getSharedPreferences(context);
        if (context != null && sharedPreferences.contains(str)) {
            long j = sharedPreferences.getLong(str, 0L);
            Long valueOf = Long.valueOf(j);
            if (j > 0) {
                return valueOf;
            }
        }
        return null;
    }

    public String getMediationConfigID(Context context) {
        if (this.mediationConfigId == null) {
            this.mediationConfigId = getStringSharedPreference(context, "mediation.config");
        }
        return this.mediationConfigId;
    }

    public String getSegmentJsonString(@NonNull Context context) {
        if (TextUtils.isEmpty(this.segmentJsonString.get())) {
            this.segmentJsonString.set(getSegmentFromConfigModel(getStoredConfig(context)));
        }
        return this.segmentJsonString.get();
    }

    public SharedPreferences getSharedPreferences(Context context) {
        ProductionEnv.v(this.TAG, "getSharedPreferences");
        if (context != null) {
            return context.getSharedPreferences("net.pubnative.mediation", 0);
        }
        return null;
    }

    public String getStoredAppToken(Context context) {
        ProductionEnv.v(this.TAG, "getStoredAppToken");
        if (this.appToken == null) {
            this.appToken = getStringSharedPreference(context, "appToken");
        }
        return this.appToken;
    }

    public synchronized String getStoredConfigString(Context context) {
        return getStringSharedPreference(context, "config");
    }

    public Long getStoredRefresh(Context context) {
        ProductionEnv.v(this.TAG, "getStoredRefresh");
        if (this.storedRefresh == null) {
            this.storedRefresh = getLongSharedPreference(context, "refresh");
        }
        return this.storedRefresh;
    }

    public Long getStoredTimestamp(Context context) {
        if (this.storedTimestamp == null) {
            this.storedTimestamp = getLongSharedPreference(context, "config.timestamp");
        }
        String str = this.TAG;
        ProductionEnv.v(str, "getStoredTimestamp " + this.storedTimestamp);
        return this.storedTimestamp;
    }

    public String getStringSharedPreference(Context context, String str) {
        SharedPreferences sharedPreferences;
        ProductionEnv.v(this.TAG, "getStringSharedPreference");
        if (context == null || TextUtils.isEmpty(str) || (sharedPreferences = getSharedPreferences(context)) == null || !sharedPreferences.contains(str)) {
            return null;
        }
        return sharedPreferences.getString(str, null);
    }

    public void invokeLoaded(Listener listener, PubnativeConfigModel pubnativeConfigModel) {
        ProductionEnv.v(this.TAG, "invokeLoaded");
        if (listener != null) {
            listener.onConfigLoaded(WaterfallPlugin.getInstance().handleConfig(pubnativeConfigModel));
        }
        this.sIdle = true;
        doNextConfigRequest();
    }

    public PubnativeConfigModel processConfigDownloadResponse(Context context, String str, String str2) {
        List<SnaptubePubnativeConfigAPIResponseModel.ModelItem> list;
        ProductionEnv.v(this.TAG, "processConfigDownloadResponse");
        if (!TextUtils.isEmpty(str2)) {
            try {
                SnaptubePubnativeConfigAPIResponseModel snaptubePubnativeConfigAPIResponseModel = (SnaptubePubnativeConfigAPIResponseModel) d03.b(str2, SnaptubePubnativeConfigAPIResponseModel.class);
                if (snaptubePubnativeConfigAPIResponseModel != null && (list = snaptubePubnativeConfigAPIResponseModel.config) != null && list.size() > 0) {
                    PubnativeConfigAPIResponseModel pubnativeConfigAPIResponseModel = snaptubePubnativeConfigAPIResponseModel.config.get(0).value;
                    PubnativeConfigModel pubnativeConfigModel = pubnativeConfigAPIResponseModel.config;
                    if (pubnativeConfigModel != null && !pubnativeConfigModel.isNullOrEmpty()) {
                        PubnativeConfigModel pubnativeConfigModel2 = pubnativeConfigAPIResponseModel.config;
                        pubnativeConfigModel2.version = snaptubePubnativeConfigAPIResponseModel._version;
                        pubnativeConfigModel2.segment = snaptubePubnativeConfigAPIResponseModel.segment;
                        updateDeliveryManagerCache(context, pubnativeConfigModel2);
                        updateConfig(context, str, pubnativeConfigAPIResponseModel.config);
                        setMediationConfigID(context, snaptubePubnativeConfigAPIResponseModel._version);
                        return pubnativeConfigAPIResponseModel.config;
                    }
                    return null;
                }
                throw new Exception("get empty config");
            } catch (Throwable th) {
                String str3 = this.TAG;
                ProductionEnv.debugLog(str3, "downloadConfig - Error: " + th);
                return null;
            }
        }
        return null;
    }

    public void serveStoredConfig(Context context, Listener listener) {
        ProductionEnv.v(this.TAG, "serveStoredConfig");
        executeOnBackgroundThread(new a(context, listener));
    }

    public void setLongSharedPreference(Context context, String str, Long l) {
        SharedPreferences.Editor edit;
        ProductionEnv.v(this.TAG, "setLongSharedPreference");
        if (context != null && !TextUtils.isEmpty(str) && (edit = getSharedPreferences(context).edit()) != null) {
            if (l == null) {
                edit.remove(str);
            } else {
                edit.putLong(str, l.longValue());
            }
            edit.apply();
        }
    }

    public void setMediationConfigID(Context context, String str) {
        this.mediationConfigId = str;
        setStringSharedPreference(context, "mediation.config", str);
    }

    public void setNeedUpdateConfig(boolean z) {
        if (this.needUpdateConfig == null) {
            this.needUpdateConfig = Boolean.valueOf(z);
        }
    }

    public void setStoredAppToken(Context context, String str) {
        String str2 = this.TAG;
        ProductionEnv.v(str2, "getStoredAppToken appToken=" + str);
        this.appToken = str;
        setStringSharedPreference(context, "appToken", str);
    }

    public synchronized void setStoredConfig(Context context, PubnativeConfigModel pubnativeConfigModel) {
        String str;
        try {
            ProductionEnv.v(this.TAG, "setStoredConfig");
            if (pubnativeConfigModel != null) {
                str = new b03().x(pubnativeConfigModel);
            } else {
                str = null;
            }
            setStringSharedPreference(context, "config", str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setStoredRefresh(Context context, Long l) {
        String str = this.TAG;
        ProductionEnv.v(str, "setStoredRefresh refresh=" + l);
        this.storedRefresh = l;
        setLongSharedPreference(context, "refresh", l);
    }

    public void setStoredTimestamp(Context context, Long l) {
        ProductionEnv.v(this.TAG, "getStoredTimestamp");
        this.storedTimestamp = l;
        setLongSharedPreference(context, "config.timestamp", l);
    }

    public void setStringSharedPreference(Context context, String str, String str2) {
        SharedPreferences.Editor edit;
        ProductionEnv.v(this.TAG, "setStringSharedPreference");
        if (context != null && !TextUtils.isEmpty(str) && (edit = getSharedPreferences(context).edit()) != null) {
            if (TextUtils.isEmpty(str2)) {
                edit.remove(str);
            } else {
                edit.putString(str, str2);
            }
            edit.apply();
        }
    }

    public void updateConfig(Context context, String str, PubnativeConfigModel pubnativeConfigModel) {
        ProductionEnv.v(this.TAG, "updateConfig");
        if (context != null && !TextUtils.isEmpty(str)) {
            if (pubnativeConfigModel != null && !pubnativeConfigModel.isNullOrEmpty()) {
                if (isTestMode()) {
                    ConfigExtKt.syncConfigStatus(pubnativeConfigModel, getStoredConfig(context));
                }
                setStoredConfig(context, pubnativeConfigModel);
                setStoredAppToken(context, str);
                setStoredTimestamp(context, Long.valueOf(System.currentTimeMillis()));
                if (pubnativeConfigModel.globals.containsKey("refresh")) {
                    setStoredRefresh(context, Long.valueOf(((Double) pubnativeConfigModel.globals.get("refresh")).longValue()));
                    return;
                }
                return;
            }
            clean(context);
            return;
        }
        clean(context);
    }
}
