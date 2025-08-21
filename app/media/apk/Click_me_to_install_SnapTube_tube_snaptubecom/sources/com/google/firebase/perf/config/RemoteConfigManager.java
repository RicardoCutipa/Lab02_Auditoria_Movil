package com.google.firebase.perf.config;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.b76;
import o.cm2;
import o.gj5;
import o.ml1;
import o.o11;
import o.oh;
import o.yf6;
import o.zl2;
@Keep
/* loaded from: classes2.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_APP_START_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_APP_START_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, cm2> allRcConfigMap;
    private final long appStartConfigFetchDelayInMs;
    private final long appStartTimeInMs;
    private final ml1 cache;
    private final Executor executor;
    @Nullable
    private zl2 firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;
    @Nullable
    private b76 firebaseRemoteConfigProvider;
    private static final oh logger = oh.e();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = TimeUnit.HOURS.toMillis(12);

    private RemoteConfigManager() {
        this(ml1.f(), new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, 5000 + new Random().nextInt(25000));
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private cm2 getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (isFirebaseRemoteConfigAvailable() && this.allRcConfigMap.containsKey(str)) {
            cm2 cm2Var = this.allRcConfigMap.get(str);
            if (cm2Var.a() == 2) {
                logger.b("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", cm2Var.b(), str);
                return cm2Var;
            }
            return null;
        }
        return null;
    }

    @VisibleForTesting
    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasAppStartConfigFetchDelayElapsed(long j) {
        if (j - this.appStartTimeInMs >= this.appStartConfigFetchDelayInMs) {
            return true;
        }
        return false;
    }

    private boolean hasLastFetchBecomeStale(long j) {
        if (j - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0(Boolean bool) {
        syncConfigValues(this.firebaseRemoteConfig.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(Exception exc) {
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        if (hasAppStartConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis)) {
            return true;
        }
        return false;
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfig.g().addOnSuccessListener(this.executor, new OnSuccessListener() { // from class: o.ag6
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RemoteConfigManager.this.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
            }
        }).addOnFailureListener(this.executor, new OnFailureListener() { // from class: o.bg6
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                RemoteConfigManager.this.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(exc);
            }
        });
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (!isFirebaseRemoteConfigAvailable()) {
            return;
        }
        if (this.allRcConfigMap.isEmpty()) {
            this.allRcConfigMap.putAll(this.firebaseRemoteConfig.h());
        }
        if (shouldFetchAndActivateRemoteConfigValues()) {
            triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
        }
    }

    public gj5 getBoolean(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config boolean value is null.");
            return gj5.a();
        }
        cm2 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return gj5.e(Boolean.valueOf(remoteConfigValue.e()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.b().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.b(), str);
                }
            }
        }
        return gj5.a();
    }

    @VisibleForTesting
    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public gj5 getFloat(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config float value is null.");
            return gj5.a();
        }
        cm2 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return gj5.e(Float.valueOf(Double.valueOf(remoteConfigValue.d()).floatValue()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.b().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.b(), str);
                }
            }
        }
        return gj5.a();
    }

    public gj5 getLong(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config long value is null.");
            return gj5.a();
        }
        cm2 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return gj5.e(Long.valueOf(remoteConfigValue.c()));
            } catch (IllegalArgumentException unused) {
                if (!remoteConfigValue.b().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.b(), str);
                }
            }
        }
        return gj5.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getRemoteConfigValueOrDefault(String str, T t) {
        Object obj;
        cm2 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t instanceof Boolean) {
                    obj = Boolean.valueOf(remoteConfigValue.e());
                } else if (t instanceof Float) {
                    obj = Float.valueOf(Double.valueOf(remoteConfigValue.d()).floatValue());
                } else {
                    if (!(t instanceof Long) && !(t instanceof Integer)) {
                        if (t instanceof String) {
                            obj = remoteConfigValue.b();
                        } else {
                            T t2 = (T) remoteConfigValue.b();
                            try {
                                logger.b("No matching type found for the defaultValue: '%s', using String.", t);
                                return t2;
                            } catch (IllegalArgumentException unused) {
                                t = t2;
                                if (!remoteConfigValue.b().isEmpty()) {
                                    logger.b("Could not parse value: '%s' for key: '%s'.", remoteConfigValue.b(), str);
                                    return t;
                                }
                                return t;
                            }
                        }
                    }
                    obj = Long.valueOf(remoteConfigValue.c());
                }
                return obj;
            } catch (IllegalArgumentException unused2) {
            }
        } else {
            return t;
        }
    }

    public gj5 getString(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config String value is null.");
            return gj5.a();
        }
        cm2 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            return gj5.e(remoteConfigValue.b());
        }
        return gj5.a();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        b76 b76Var;
        yf6 yf6Var;
        if (this.firebaseRemoteConfig == null && (b76Var = this.firebaseRemoteConfigProvider) != null && (yf6Var = (yf6) b76Var.get()) != null) {
            this.firebaseRemoteConfig = yf6Var.b(FIREPERF_FRC_NAMESPACE_NAME);
        }
        if (this.firebaseRemoteConfig != null) {
            return true;
        }
        return false;
    }

    public boolean isLastFetchFailed() {
        zl2 zl2Var = this.firebaseRemoteConfig;
        if (zl2Var == null || zl2Var.i().a() == 1) {
            return true;
        }
        return false;
    }

    public void setFirebaseRemoteConfigProvider(@Nullable b76 b76Var) {
        this.firebaseRemoteConfigProvider = b76Var;
    }

    @VisibleForTesting
    public void syncConfigValues(Map<String, cm2> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        o11 e = o11.e();
        cm2 cm2Var = this.allRcConfigMap.get(e.c());
        if (cm2Var != null) {
            try {
                this.cache.n(e.a(), cm2Var.e());
                return;
            } catch (Exception unused) {
                logger.a("ExperimentTTID remote config flag has invalid value, expected boolean.");
                return;
            }
        }
        logger.a("ExperimentTTID remote config flag does not exist.");
    }

    @VisibleForTesting
    public RemoteConfigManager(ml1 ml1Var, Executor executor, zl2 zl2Var, long j) {
        ConcurrentHashMap<String, cm2> concurrentHashMap;
        this.firebaseRemoteConfigLastFetchTimestampMs = 0L;
        this.cache = ml1Var;
        this.executor = executor;
        this.firebaseRemoteConfig = zl2Var;
        if (zl2Var == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>(zl2Var.h());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.appStartTimeInMs = TimeUnit.MICROSECONDS.toMillis(FirebasePerfProvider.getAppStartTime().f());
        this.appStartConfigFetchDelayInMs = j;
    }
}
