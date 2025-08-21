package com.vungle.ads.internal;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InvalidEndpointError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.TimeIntervalMetric;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.model.Cookie;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.Callback;
import com.vungle.ads.internal.network.Response;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.LogEntry;
import com.vungle.ads.internal.util.Logger;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import o.b47;
import o.cr3;
import o.dd8;
import o.i14;
import o.iv3;
import o.nu3;
import o.qu3;
import o.tu2;
import o.ux3;
import o.ve6;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010 \u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u0010)J\r\u0010,\u001a\u00020\u0004¢\u0006\u0004\b,\u0010)J\u000f\u0010-\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010)J\u000f\u0010.\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b.\u0010)J\u000f\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b/\u0010)J\u000f\u00100\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b0\u0010)J\r\u00101\u001a\u00020\u0004¢\u0006\u0004\b1\u0010)J\r\u00102\u001a\u00020\r¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\r¢\u0006\u0004\b7\u00103J\r\u00108\u001a\u00020\r¢\u0006\u0004\b8\u00103J\r\u00109\u001a\u00020\u0004¢\u0006\u0004\b9\u0010)J\r\u0010;\u001a\u00020:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\r¢\u0006\u0004\b=\u00103J\r\u0010>\u001a\u00020\u0004¢\u0006\u0004\b>\u0010)J\r\u0010?\u001a\u00020\u0004¢\u0006\u0004\b?\u0010)J\r\u0010@\u001a\u00020\r¢\u0006\u0004\b@\u00103J\r\u0010B\u001a\u00020A¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020:¢\u0006\u0004\bD\u0010<J\r\u0010E\u001a\u00020:¢\u0006\u0004\bE\u0010<J\r\u0010F\u001a\u00020\r¢\u0006\u0004\bF\u00103J\r\u0010G\u001a\u00020\r¢\u0006\u0004\bG\u00103J\r\u0010H\u001a\u00020\r¢\u0006\u0004\bH\u00103J\r\u0010I\u001a\u00020\r¢\u0006\u0004\bI\u00103J\r\u0010J\u001a\u00020\r¢\u0006\u0004\bJ\u00103J\r\u0010K\u001a\u00020:¢\u0006\u0004\bK\u0010<J\u0019\u0010O\u001a\u00020A2\b\u0010L\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\bM\u0010NJ\u0019\u0010R\u001a\u00020\r2\b\u0010L\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\bP\u0010QJ\u001b\u0010W\u001a\u00020\r2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010SH\u0001¢\u0006\u0004\bU\u0010VJ\r\u0010X\u001a\u00020\r¢\u0006\u0004\bX\u00103J\r\u0010Y\u001a\u00020:¢\u0006\u0004\bY\u0010<J\r\u0010Z\u001a\u00020A¢\u0006\u0004\bZ\u0010CJ\u001f\u0010^\u001a\u0004\u0018\u00010\u00192\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0004¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u00020\u0006H\u0001¢\u0006\u0004\bb\u0010\u0003R\u0014\u0010d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020:8\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020A8\u0002X\u0082T¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020A8\u0002X\u0082T¢\u0006\u0006\n\u0004\bj\u0010iR\u0014\u0010k\u001a\u00020A8\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u0010iR\u0014\u0010l\u001a\u00020A8\u0002X\u0082T¢\u0006\u0006\n\u0004\bl\u0010iR\u0014\u0010m\u001a\u00020A8\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u0010iR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010nR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010oR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010eR\u0014\u0010s\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0005\u0010e¨\u0006y²\u0006\f\u0010v\u001a\u00020u8\nX\u008a\u0084\u0002²\u0006\f\u0010\\\u001a\u00020[8\nX\u008a\u0084\u0002²\u0006\f\u0010\\\u001a\u00020[8\nX\u008a\u0084\u0002²\u0006\f\u0010x\u001a\u00020w8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/vungle/ads/internal/ConfigManager;", "", "<init>", "()V", "", "applicationId", "Lo/dd8;", "setAppId$vungle_ads_release", "(Ljava/lang/String;)V", "setAppId", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", DbParams.KEY_CHANNEL_RESULT, "onComplete", "fetchConfigAsync$vungle_ads_release", "(Landroid/content/Context;Lo/vu2;)V", "fetchConfigAsync", Format.Fields.EXT, "updateConfigExtension$vungle_ads_release", "(Landroid/content/Context;Ljava/lang/String;)V", "updateConfigExtension", "Lcom/vungle/ads/internal/model/ConfigPayload;", "config", "fromCachedConfig", "Lcom/vungle/ads/SingleValueMetric;", "metric", "initWithConfig$vungle_ads_release", "(Landroid/content/Context;Lcom/vungle/ads/internal/model/ConfigPayload;ZLcom/vungle/ads/SingleValueMetric;)V", "initWithConfig", "", "Lcom/vungle/ads/internal/model/Placement;", "placements", "()Ljava/util/List;", "id", "getPlacement", "(Ljava/lang/String;)Lcom/vungle/ads/internal/model/Placement;", "getAdsEndpoint", "()Ljava/lang/String;", "getRiEndpoint", "getMraidEndpoint", "getMraidJsVersion", "getGDPRConsentMessage", "getGDPRConsentTitle", "getGDPRButtonAccept", "getGDPRButtonDeny", "getGDPRConsentMessageVersion", "getGDPRIsCountryDataProtected", "()Z", "Lcom/vungle/ads/internal/model/ConfigPayload$IABSettings$TcfStatus;", "getTcfStatus", "()Lcom/vungle/ads/internal/model/ConfigPayload$IABSettings$TcfStatus;", "shouldDisableAdId", "isReportIncentivizedEnabled", "getConfigExtension", "", "configLastValidatedTimestamp", "()J", "omEnabled", "getMetricsEndpoint", "getErrorLoggingEndpoint", "getMetricsEnabled", "", "getLogLevel", "()I", "getSessionTimeout", "getSignalsSessionTimeout", "rtaDebuggingEnabled", "isCacheableAssetsRequired", "signalsDisabled", "fpdEnabled", "allowAutoRedirects", "afterClickDuration", "configPayload", "checkConfigPayload$vungle_ads_release", "(Lcom/vungle/ads/internal/model/ConfigPayload;)I", "checkConfigPayload", "validateConfig$vungle_ads_release", "(Lcom/vungle/ads/internal/model/ConfigPayload;)Z", "validateConfig", "Lcom/vungle/ads/internal/model/ConfigPayload$Endpoints;", "endpoints", "validateEndpoints$vungle_ads_release", "(Lcom/vungle/ads/internal/model/ConfigPayload$Endpoints;)Z", "validateEndpoints", "isCleverCacheEnabled", "getCleverCacheDiskSize", "getCleverCacheDiskPercentage", "Lcom/vungle/ads/internal/persistence/FilePreferences;", "filePreferences", RemoteConfigConstants$RequestFieldKey.APP_ID, "getCachedConfig", "(Lcom/vungle/ads/internal/persistence/FilePreferences;Ljava/lang/String;)Lcom/vungle/ads/internal/model/ConfigPayload;", "updateCachedConfig", "(Lcom/vungle/ads/internal/model/ConfigPayload;Lcom/vungle/ads/internal/persistence/FilePreferences;)V", "clearConfig$vungle_ads_release", "clearConfig", "TAG", "Ljava/lang/String;", "CONFIG_LAST_VALIDATE_TS_DEFAULT", "J", "DEFAULT_SESSION_TIMEOUT_SECONDS", "I", "DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS", "CONFIG_NOT_AVAILABLE", "CONFIG_LAST_VALIDATED_TIMESTAMP_ONLY", "CONFIG_ALL_DATA", "Lcom/vungle/ads/internal/model/ConfigPayload;", "Lcom/vungle/ads/internal/model/ConfigPayload$Endpoints;", "Ljava/util/List;", "configExt", "Lo/nu3;", "json", "Lo/nu3;", "Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient", "Lcom/vungle/ads/internal/omsdk/OMInjector;", "omInjector", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class ConfigManager {
    private static final int CONFIG_ALL_DATA = 2;
    private static final int CONFIG_LAST_VALIDATED_TIMESTAMP_ONLY = 1;
    public static final long CONFIG_LAST_VALIDATE_TS_DEFAULT = -1;
    private static final int CONFIG_NOT_AVAILABLE = 0;
    private static final int DEFAULT_SESSION_TIMEOUT_SECONDS = 900;
    private static final int DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS = 1800;
    @NotNull
    public static final String TAG = "ConfigManager";
    private static String applicationId;
    @Nullable
    private static ConfigPayload config;
    @Nullable
    private static String configExt;
    @Nullable
    private static ConfigPayload.Endpoints endpoints;
    @Nullable
    private static List<Placement> placements;
    @NotNull
    public static final ConfigManager INSTANCE = new ConfigManager();
    @NotNull
    private static final nu3 json = iv3.b(null, new vu2() { // from class: com.vungle.ads.internal.ConfigManager$json$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((qu3) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull qu3 qu3Var) {
            cr3.f(qu3Var, "$this$Json");
            qu3Var.f(true);
            qu3Var.d(true);
            qu3Var.e(false);
        }
    }, 1, null);

    private ConfigManager() {
    }

    /* renamed from: fetchConfigAsync$lambda-0  reason: not valid java name */
    private static final VungleApiClient m272fetchConfigAsync$lambda0(i14 i14Var) {
        return (VungleApiClient) i14Var.getValue();
    }

    /* renamed from: initWithConfig$lambda-2  reason: not valid java name */
    private static final FilePreferences m273initWithConfig$lambda2(i14 i14Var) {
        return (FilePreferences) i14Var.getValue();
    }

    /* renamed from: initWithConfig$lambda-5  reason: not valid java name */
    private static final OMInjector m274initWithConfig$lambda5(i14 i14Var) {
        return (OMInjector) i14Var.getValue();
    }

    public static /* synthetic */ void initWithConfig$vungle_ads_release$default(ConfigManager configManager, Context context, ConfigPayload configPayload, boolean z, SingleValueMetric singleValueMetric, int i, Object obj) {
        if ((i & 8) != 0) {
            singleValueMetric = null;
        }
        configManager.initWithConfig$vungle_ads_release(context, configPayload, z, singleValueMetric);
    }

    /* renamed from: updateConfigExtension$lambda-1  reason: not valid java name */
    private static final FilePreferences m275updateConfigExtension$lambda1(i14 i14Var) {
        return (FilePreferences) i14Var.getValue();
    }

    public static /* synthetic */ boolean validateEndpoints$vungle_ads_release$default(ConfigManager configManager, ConfigPayload.Endpoints endpoints2, int i, Object obj) {
        if ((i & 1) != 0) {
            endpoints2 = endpoints;
        }
        return configManager.validateEndpoints$vungle_ads_release(endpoints2);
    }

    public final long afterClickDuration() {
        ConfigPayload.AutoRedirect autoRedirect;
        Long afterClickDuration;
        ConfigPayload configPayload = config;
        if (configPayload != null && (autoRedirect = configPayload.getAutoRedirect()) != null && (afterClickDuration = autoRedirect.getAfterClickDuration()) != null) {
            return afterClickDuration.longValue();
        }
        return Long.MAX_VALUE;
    }

    public final boolean allowAutoRedirects() {
        ConfigPayload.AutoRedirect autoRedirect;
        Boolean allowAutoRedirect;
        ConfigPayload configPayload = config;
        if (configPayload != null && (autoRedirect = configPayload.getAutoRedirect()) != null && (allowAutoRedirect = autoRedirect.getAllowAutoRedirect()) != null) {
            return allowAutoRedirect.booleanValue();
        }
        return false;
    }

    @VisibleForTesting
    public final int checkConfigPayload$vungle_ads_release(@Nullable ConfigPayload configPayload) {
        if (configPayload == null || configPayload.getConfigLastValidatedTimestamp() == null) {
            return 0;
        }
        Long configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp();
        if (configLastValidatedTimestamp != null && configLastValidatedTimestamp.longValue() == -1) {
            return 0;
        }
        if (configPayload.getEndpoints() == null) {
            return 1;
        }
        return 2;
    }

    @VisibleForTesting
    public final void clearConfig$vungle_ads_release() {
        endpoints = null;
        placements = null;
        config = null;
    }

    public final long configLastValidatedTimestamp() {
        Long configLastValidatedTimestamp;
        ConfigPayload configPayload = config;
        if (configPayload != null && (configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp()) != null) {
            return configLastValidatedTimestamp.longValue();
        }
        return -1L;
    }

    public final void fetchConfigAsync$vungle_ads_release(@NotNull final Context context, @NotNull final vu2 vu2Var) {
        boolean z;
        cr3.f(context, "context");
        cr3.f(vu2Var, "onComplete");
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        i14 a = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.vungle.ads.internal.ConfigManager$fetchConfigAsync$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.VungleApiClient, java.lang.Object] */
            @Override // o.tu2
            @NotNull
            public final VungleApiClient invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(VungleApiClient.class);
            }
        });
        try {
            final TimeIntervalMetric timeIntervalMetric = new TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType.INIT_REQUEST_TO_RESPONSE_DURATION_MS);
            timeIntervalMetric.markStart();
            Call<ConfigPayload> config2 = m272fetchConfigAsync$lambda0(a).config();
            if (config2 != null) {
                config2.enqueue(new Callback<ConfigPayload>() { // from class: com.vungle.ads.internal.ConfigManager$fetchConfigAsync$1
                    @Override // com.vungle.ads.internal.network.Callback
                    public void onFailure(@Nullable Call<ConfigPayload> call, @Nullable Throwable th) {
                        String str;
                        TimeIntervalMetric.this.markEnd();
                        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, TimeIntervalMetric.this, (LogEntry) null, VungleApiClient.Companion.getBASE_URL$vungle_ads_release(), 2, (Object) null);
                        StringBuilder sb = new StringBuilder();
                        sb.append("Error while fetching config: ");
                        if (th != null) {
                            str = th.getMessage();
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        new NetworkUnreachable(sb.toString()).logErrorNoReturnValue$vungle_ads_release();
                        vu2Var.invoke(Boolean.FALSE);
                    }

                    @Override // com.vungle.ads.internal.network.Callback
                    public void onResponse(@Nullable Call<ConfigPayload> call, @Nullable Response<ConfigPayload> response) {
                        Integer num;
                        TimeIntervalMetric.this.markEnd();
                        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, TimeIntervalMetric.this, (LogEntry) null, VungleApiClient.Companion.getBASE_URL$vungle_ads_release(), 2, (Object) null);
                        if (response != null && response.isSuccessful() && response.body() != null) {
                            SingleValueMetric singleValueMetric = new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_INIT);
                            ConfigManager.INSTANCE.initWithConfig$vungle_ads_release(context, response.body(), false, singleValueMetric);
                            vu2Var.invoke(Boolean.TRUE);
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("config API: ");
                        if (response != null) {
                            num = Integer.valueOf(response.code());
                        } else {
                            num = null;
                        }
                        sb.append(num);
                        new APIFailedStatusCodeError(sb.toString()).logErrorNoReturnValue$vungle_ads_release();
                    }
                });
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException) {
                z = true;
            } else {
                z = th instanceof SecurityException;
            }
            if (z) {
                new NetworkUnreachable("Config unknown: " + th.getMessage()).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new NetworkUnreachable("Config: " + th.getMessage()).logErrorNoReturnValue$vungle_ads_release();
            }
            vu2Var.invoke(Boolean.FALSE);
        }
    }

    public final boolean fpdEnabled() {
        Boolean fpdEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (fpdEnabled = configPayload.getFpdEnabled()) != null) {
            return fpdEnabled.booleanValue();
        }
        return true;
    }

    @NotNull
    public final String getAdsEndpoint() {
        String str;
        ConfigPayload.Endpoints endpoints2 = endpoints;
        String str2 = null;
        if (endpoints2 != null) {
            str = endpoints2.getAdsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            str2 = str;
        }
        if (str2 == null) {
            return Constants.DEFAULT_ADS_ENDPOINT;
        }
        return str2;
    }

    @Nullable
    public final ConfigPayload getCachedConfig(@NotNull FilePreferences filePreferences, @NotNull String str) {
        long j;
        Long refreshTime;
        cr3.f(filePreferences, "filePreferences");
        cr3.f(str, RemoteConfigConstants$RequestFieldKey.APP_ID);
        try {
            String string = filePreferences.getString(Cookie.CONFIG_APP_ID);
            if (string != null && string.length() != 0 && wq7.x(string, str, true)) {
                String string2 = filePreferences.getString(Cookie.CONFIG_RESPONSE);
                if (string2 == null) {
                    return null;
                }
                long j2 = filePreferences.getLong(Cookie.CONFIG_UPDATE_TIME, 0L);
                nu3 nu3Var = json;
                ux3 c = b47.c(nu3Var.a(), ve6.l(ConfigPayload.class));
                cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                ConfigPayload configPayload = (ConfigPayload) nu3Var.b(c, string2);
                ConfigPayload.ConfigSettings configSettings = configPayload.getConfigSettings();
                if (configSettings != null && (refreshTime = configSettings.getRefreshTime()) != null) {
                    j = refreshTime.longValue();
                } else {
                    j = -1;
                }
                if (j + j2 < System.currentTimeMillis()) {
                    Logger.Companion.w(TAG, "cache config expired. re-config");
                    return null;
                }
                Logger.Companion.w(TAG, "use cache config.");
                return configPayload;
            }
            Logger.Companion.w(TAG, "app id mismatch, re-config");
            return null;
        } catch (Exception e) {
            Logger.Companion companion = Logger.Companion;
            companion.e(TAG, "Error while parsing cached config: " + e.getMessage());
            return null;
        }
    }

    public final int getCleverCacheDiskPercentage() {
        ConfigPayload.CleverCache cleverCache;
        Integer diskPercentage;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (diskPercentage = cleverCache.getDiskPercentage()) != null) {
            return diskPercentage.intValue();
        }
        return 3;
    }

    public final long getCleverCacheDiskSize() {
        ConfigPayload.CleverCache cleverCache;
        Long diskSize;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (diskSize = cleverCache.getDiskSize()) != null) {
            long j = 1024;
            return diskSize.longValue() * j * j;
        }
        return 1048576000L;
    }

    @NotNull
    public final String getConfigExtension() {
        String str = configExt;
        if (str == null) {
            return "";
        }
        return str;
    }

    @NotNull
    public final String getErrorLoggingEndpoint() {
        String str;
        ConfigPayload.Endpoints endpoints2 = endpoints;
        String str2 = null;
        if (endpoints2 != null) {
            str = endpoints2.getErrorLogsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            str2 = str;
        }
        if (str2 == null) {
            return Constants.DEFAULT_ERROR_LOGS_ENDPOINT;
        }
        return str2;
    }

    @Nullable
    public final String getGDPRButtonAccept() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getButtonAccept();
        }
        return null;
    }

    @Nullable
    public final String getGDPRButtonDeny() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getButtonDeny();
        }
        return null;
    }

    @Nullable
    public final String getGDPRConsentMessage() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getConsentMessage();
        }
        return null;
    }

    @NotNull
    public final String getGDPRConsentMessageVersion() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        String consentMessageVersion;
        ConfigPayload configPayload = config;
        if (configPayload == null || (userPrivacy = configPayload.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null || (consentMessageVersion = gdpr.getConsentMessageVersion()) == null) {
            return "";
        }
        return consentMessageVersion;
    }

    @Nullable
    public final String getGDPRConsentTitle() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null) {
            return gdpr.getConsentTitle();
        }
        return null;
    }

    public final boolean getGDPRIsCountryDataProtected() {
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.GDPRSettings gdpr;
        Boolean isCountryDataProtected;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (gdpr = userPrivacy.getGdpr()) != null && (isCountryDataProtected = gdpr.isCountryDataProtected()) != null) {
            return isCountryDataProtected.booleanValue();
        }
        return false;
    }

    public final int getLogLevel() {
        ConfigPayload.LogMetricsSettings logMetricsSettings;
        Integer errorLogLevel;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null && (errorLogLevel = logMetricsSettings.getErrorLogLevel()) != null) {
            return errorLogLevel.intValue();
        }
        return AnalyticsClient.LogLevel.ERROR_LOG_LEVEL_ERROR.getLevel();
    }

    public final boolean getMetricsEnabled() {
        ConfigPayload.LogMetricsSettings logMetricsSettings;
        Boolean metricsEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (logMetricsSettings = configPayload.getLogMetricsSettings()) != null && (metricsEnabled = logMetricsSettings.getMetricsEnabled()) != null) {
            return metricsEnabled.booleanValue();
        }
        return false;
    }

    @NotNull
    public final String getMetricsEndpoint() {
        String str;
        ConfigPayload.Endpoints endpoints2 = endpoints;
        String str2 = null;
        if (endpoints2 != null) {
            str = endpoints2.getMetricsEndpoint();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            str2 = str;
        }
        if (str2 == null) {
            return Constants.DEFAULT_METRICS_ENDPOINT;
        }
        return str2;
    }

    @Nullable
    public final String getMraidEndpoint() {
        ConfigPayload.Endpoints endpoints2 = endpoints;
        if (endpoints2 != null) {
            return endpoints2.getMraidEndpoint();
        }
        return null;
    }

    @NotNull
    public final String getMraidJsVersion() {
        String mraidEndpoint;
        if (getMraidEndpoint() != null) {
            String str = "mraid_" + Uri.parse(mraidEndpoint).getLastPathSegment();
            if (str != null) {
                return str;
            }
        }
        return "mraid_1";
    }

    @Nullable
    public final Placement getPlacement(@Nullable String str) {
        List<Placement> list = placements;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (cr3.a(((Placement) next).getReferenceId(), str)) {
                obj = next;
                break;
            }
        }
        return (Placement) obj;
    }

    @Nullable
    public final String getRiEndpoint() {
        ConfigPayload.Endpoints endpoints2 = endpoints;
        if (endpoints2 != null) {
            return endpoints2.getRiEndpoint();
        }
        return null;
    }

    public final long getSessionTimeout() {
        int i;
        Integer sessionTimeout;
        ConfigPayload configPayload = config;
        if (configPayload != null && (sessionTimeout = configPayload.getSessionTimeout()) != null) {
            i = sessionTimeout.intValue();
        } else {
            i = DEFAULT_SESSION_TIMEOUT_SECONDS;
        }
        return i * 1000;
    }

    public final long getSignalsSessionTimeout() {
        int i;
        Integer signalSessionTimeout;
        ConfigPayload configPayload = config;
        if (configPayload != null && (signalSessionTimeout = configPayload.getSignalSessionTimeout()) != null) {
            i = signalSessionTimeout.intValue();
        } else {
            i = DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS;
        }
        return i * 1000;
    }

    @Nullable
    public final ConfigPayload.IABSettings.TcfStatus getTcfStatus() {
        Integer num;
        ConfigPayload.UserPrivacy userPrivacy;
        ConfigPayload.IABSettings iab;
        ConfigPayload.IABSettings.TcfStatus.Companion companion = ConfigPayload.IABSettings.TcfStatus.Companion;
        ConfigPayload configPayload = config;
        if (configPayload != null && (userPrivacy = configPayload.getUserPrivacy()) != null && (iab = userPrivacy.getIab()) != null) {
            num = iab.getTcfStatus();
        } else {
            num = null;
        }
        return companion.fromRawValue(num);
    }

    public final synchronized void initWithConfig$vungle_ads_release(@NotNull final Context context, @Nullable ConfigPayload configPayload, boolean z, @Nullable SingleValueMetric singleValueMetric) {
        long j;
        ConfigPayload.Endpoints endpoints2;
        try {
            cr3.f(context, "context");
            try {
                ServiceLocator.Companion companion = ServiceLocator.Companion;
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
                i14 a = b.a(lazyThreadSafetyMode, new tu2() { // from class: com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.FilePreferences, java.lang.Object] */
                    @Override // o.tu2
                    @NotNull
                    public final FilePreferences invoke() {
                        return ServiceLocator.Companion.getInstance(context).getService(FilePreferences.class);
                    }
                });
                int checkConfigPayload$vungle_ads_release = checkConfigPayload$vungle_ads_release(configPayload);
                if (checkConfigPayload$vungle_ads_release != 0) {
                    if (checkConfigPayload$vungle_ads_release != 1) {
                        config = configPayload;
                        List<Placement> list = null;
                        if (configPayload != null) {
                            endpoints2 = configPayload.getEndpoints();
                        } else {
                            endpoints2 = null;
                        }
                        endpoints = endpoints2;
                        if (configPayload != null) {
                            list = configPayload.getPlacements();
                        }
                        placements = list;
                        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                        analyticsClient.updateErrorLevelAndMetricEnabled$vungle_ads_release(getLogLevel(), getMetricsEnabled());
                        if (!z && configPayload != null) {
                            updateCachedConfig(configPayload, m273initWithConfig$lambda2(a));
                            String configExtension = configPayload.getConfigExtension();
                            if (configExtension != null) {
                                INSTANCE.updateConfigExtension$vungle_ads_release(context, configExtension);
                            }
                        }
                        if (omEnabled()) {
                            m274initWithConfig$lambda5(b.a(lazyThreadSafetyMode, new tu2() { // from class: com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.omsdk.OMInjector] */
                                @Override // o.tu2
                                @NotNull
                                public final OMInjector invoke() {
                                    return ServiceLocator.Companion.getInstance(context).getService(OMInjector.class);
                                }
                            })).init();
                        }
                        if (singleValueMetric != null) {
                            AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, singleValueMetric, (LogEntry) null, (String) null, 6, (Object) null);
                        }
                        PrivacyManager.INSTANCE.updateDisableAdId(shouldDisableAdId());
                        return;
                    }
                    if (!z && configPayload != null) {
                        Long configLastValidatedTimestamp = configPayload.getConfigLastValidatedTimestamp();
                        if (configLastValidatedTimestamp != null) {
                            j = configLastValidatedTimestamp.longValue();
                        } else {
                            j = -1;
                        }
                        ConfigPayload configPayload2 = config;
                        if (configPayload2 != null) {
                            configPayload2.setConfigLastValidatedTimestamp(Long.valueOf(j));
                        }
                        ConfigPayload configPayload3 = config;
                        if (configPayload3 != null) {
                            INSTANCE.updateCachedConfig(configPayload3, m273initWithConfig$lambda2(a));
                        }
                    }
                    return;
                }
                Logger.Companion.e(TAG, "Config is not available.");
            } catch (Exception e) {
                Logger.Companion.e(TAG, "Error while validating config: " + e.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean isCacheableAssetsRequired() {
        Boolean isCacheableAssetsRequired;
        ConfigPayload configPayload = config;
        if (configPayload != null && (isCacheableAssetsRequired = configPayload.isCacheableAssetsRequired()) != null) {
            return isCacheableAssetsRequired.booleanValue();
        }
        return false;
    }

    public final boolean isCleverCacheEnabled() {
        ConfigPayload.CleverCache cleverCache;
        Boolean enabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (cleverCache = configPayload.getCleverCache()) != null && (enabled = cleverCache.getEnabled()) != null) {
            return enabled.booleanValue();
        }
        return false;
    }

    public final boolean isReportIncentivizedEnabled() {
        Boolean isReportIncentivizedEnabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (isReportIncentivizedEnabled = configPayload.isReportIncentivizedEnabled()) != null) {
            return isReportIncentivizedEnabled.booleanValue();
        }
        return false;
    }

    public final boolean omEnabled() {
        ConfigPayload.ViewAbilitySettings viewAbility;
        Boolean om;
        ConfigPayload configPayload = config;
        if (configPayload != null && (viewAbility = configPayload.getViewAbility()) != null && (om = viewAbility.getOm()) != null) {
            return om.booleanValue();
        }
        return false;
    }

    @Nullable
    public final List<Placement> placements() {
        return placements;
    }

    public final boolean rtaDebuggingEnabled() {
        Boolean rtaDebugging;
        ConfigPayload configPayload = config;
        if (configPayload != null && (rtaDebugging = configPayload.getRtaDebugging()) != null) {
            return rtaDebugging.booleanValue();
        }
        return false;
    }

    public final void setAppId$vungle_ads_release(@NotNull String str) {
        cr3.f(str, "applicationId");
        applicationId = str;
    }

    public final boolean shouldDisableAdId() {
        Boolean disableAdId;
        ConfigPayload configPayload = config;
        if (configPayload != null && (disableAdId = configPayload.getDisableAdId()) != null) {
            return disableAdId.booleanValue();
        }
        return true;
    }

    public final boolean signalsDisabled() {
        Boolean signalsDisabled;
        ConfigPayload configPayload = config;
        if (configPayload != null && (signalsDisabled = configPayload.getSignalsDisabled()) != null) {
            return signalsDisabled.booleanValue();
        }
        return false;
    }

    public final void updateCachedConfig(@NotNull ConfigPayload configPayload, @NotNull FilePreferences filePreferences) {
        cr3.f(configPayload, "config");
        cr3.f(filePreferences, "filePreferences");
        try {
            String str = applicationId;
            if (str == null) {
                cr3.w("applicationId");
                str = null;
            }
            filePreferences.put(Cookie.CONFIG_APP_ID, str);
            filePreferences.put(Cookie.CONFIG_UPDATE_TIME, System.currentTimeMillis());
            nu3 nu3Var = json;
            ux3 c = b47.c(nu3Var.a(), ve6.l(ConfigPayload.class));
            cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.put(Cookie.CONFIG_RESPONSE, nu3Var.c(c, configPayload));
            filePreferences.apply();
        } catch (Exception e) {
            Logger.Companion companion = Logger.Companion;
            companion.e(TAG, "Exception: " + e.getMessage() + " for updating cached config");
        }
    }

    @VisibleForTesting
    public final void updateConfigExtension$vungle_ads_release(@NotNull final Context context, @NotNull String str) {
        cr3.f(context, "context");
        cr3.f(str, Format.Fields.EXT);
        configExt = str;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        m275updateConfigExtension$lambda1(b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.vungle.ads.internal.ConfigManager$updateConfigExtension$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.FilePreferences, java.lang.Object] */
            @Override // o.tu2
            @NotNull
            public final FilePreferences invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(FilePreferences.class);
            }
        })).put(Cookie.CONFIG_EXTENSION, str).apply();
    }

    @VisibleForTesting
    public final boolean validateConfig$vungle_ads_release(@Nullable ConfigPayload configPayload) {
        ConfigPayload.Endpoints endpoints2;
        if (configPayload != null) {
            endpoints2 = configPayload.getEndpoints();
        } else {
            endpoints2 = null;
        }
        if (endpoints2 != null && validateEndpoints$vungle_ads_release(configPayload.getEndpoints()) && configPayload.getPlacements() != null) {
            return true;
        }
        return false;
    }

    @VisibleForTesting
    public final boolean validateEndpoints$vungle_ads_release(@Nullable ConfigPayload.Endpoints endpoints2) {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if (endpoints2 != null) {
            str = endpoints2.getAdsEndpoint();
        } else {
            str = null;
        }
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = true;
        } else {
            new InvalidEndpointError(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT, "The ads endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
            z = false;
        }
        if (endpoints2 != null) {
            str2 = endpoints2.getRiEndpoint();
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            new InvalidEndpointError(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT, "The ri endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (endpoints2 != null) {
            str3 = endpoints2.getMraidEndpoint();
        } else {
            str3 = null;
        }
        if (str3 != null && str3.length() != 0) {
            z2 = z;
        } else {
            new InvalidEndpointError(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "The mraid endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (endpoints2 != null) {
            str4 = endpoints2.getMetricsEndpoint();
        } else {
            str4 = null;
        }
        if (str4 == null || str4.length() == 0) {
            new InvalidEndpointError(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT, "The metrics endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (endpoints2 != null) {
            str5 = endpoints2.getErrorLogsEndpoint();
        }
        if (str5 == null || str5.length() == 0) {
            Logger.Companion.e(TAG, "The error logging endpoint was not provided in the config.");
        }
        return z2;
    }
}
