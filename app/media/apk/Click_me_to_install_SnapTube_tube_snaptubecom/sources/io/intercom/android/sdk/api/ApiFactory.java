package io.intercom.android.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.intercom.commons.utilities.TimeProvider;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.api.RetryInterceptor;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponseAdapterFactory;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.AppIdentity;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.utilities.UtilsKt;
import java.io.File;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import o.b03;
import o.ee5;
import o.ef0;
import o.fe0;
import o.iq3;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
/* loaded from: classes5.dex */
public class ApiFactory {
    private static final String CACHE_NAME = "Intercom_SDK/HttpCache";
    private static final int CACHE_SIZE = 10485760;
    private static final String ENDPOINT = "/messenger/mobile/";
    private static final int INTERCOM_TRAFFIC_TAG = 46837266;
    private static final int MAX_DNS_SEGMENT_SIZE = 63;
    private static final String PARTIAL_HOSTNAME = ".mobile-messenger.intercom.com";
    private static final String PROTOCOL = "https://";
    @Nullable
    private static Retrofit kotlinxRetrofit;
    @Nullable
    private static Retrofit legacyRetrofit;
    @Nullable
    public static MessengerApi messengerApi;
    @Nullable
    private static ee5 okHttpClient;

    public static String convertHostnameToUrl(String str) {
        return "https://" + str + ENDPOINT;
    }

    public static Api create(Context context, AppIdentity appIdentity, UserIdentity userIdentity, fe0 fe0Var, Store<State> store, String str, Provider<AppConfig> provider, b03 b03Var, OpsMetricTracker opsMetricTracker) {
        return createWithNetworkClient(context, appIdentity, userIdentity, fe0Var, createConfigurableHttpClient(context, appIdentity, userIdentity, null), store, str, provider, b03Var, opsMetricTracker);
    }

    public static ee5 createConfigurableHttpClient(Context context, AppIdentity appIdentity, UserIdentity userIdentity, @Nullable iq3 iq3Var) {
        if (okHttpClient == null) {
            ee5.a aVar = new ee5.a();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            ee5.a b = aVar.S(2L, timeUnit).e(2L, timeUnit).m0(2L, timeUnit).k0(new TaggingSocketFactory(SocketFactory.getDefault(), INTERCOM_TRAFFIC_TAG)).a(new UserIdentityInterceptor(userIdentity)).a(new RetryInterceptor(new RetryInterceptor.Sleeper())).a(new ShutdownInterceptor(new ShutdownState(context, appIdentity, TimeProvider.SYSTEM))).b(HeaderInterceptor.create(context, appIdentity));
            if (iq3Var != null) {
                b.b(iq3Var);
            }
            File cacheDir = context.getCacheDir();
            if (cacheDir != null) {
                b.d(new ef0(new File(cacheDir.getAbsolutePath(), CACHE_NAME), 10485760L));
            }
            okHttpClient = b.c();
        }
        return okHttpClient;
    }

    public static HelpCenterApi createHelpCenterApi(Context context, AppIdentity appIdentity, UserIdentity userIdentity, String str, b03 b03Var) {
        createRetrofit(str, createConfigurableHttpClient(context, appIdentity, userIdentity, null), b03Var);
        return (HelpCenterApi) kotlinxRetrofit.create(HelpCenterApi.class);
    }

    private static MessengerApi createMessengerApi(ee5 ee5Var, String str, b03 b03Var) {
        createRetrofit(str, ee5Var, b03Var);
        return (MessengerApi) legacyRetrofit.create(MessengerApi.class);
    }

    private static void createRetrofit(String str, ee5 ee5Var, b03 b03Var) {
        if (legacyRetrofit == null) {
            legacyRetrofit = new Retrofit.Builder().baseUrl(str).addCallAdapterFactory(new NetworkResponseAdapterFactory()).client(ee5Var).addConverterFactory(GsonConverterFactory.create(b03Var)).build();
        }
        if (kotlinxRetrofit == null) {
            kotlinxRetrofit = new Retrofit.Builder().baseUrl(str).addCallAdapterFactory(new NetworkResponseAdapterFactory()).client(ee5Var).addConverterFactory(KotlinXConvertorFactory.INSTANCE.getConvertorFactory()).build();
        }
    }

    public static String createUniqueIdentifier(String str) {
        String str2 = removeInvalidCharacters(str) + "-android";
        int i = 63;
        if (str2.length() > 63) {
            if (str2.charAt(62) == '-') {
                i = 62;
            }
            return str2.substring(0, i);
        }
        return str2;
    }

    public static Api createWithNetworkClient(Context context, AppIdentity appIdentity, UserIdentity userIdentity, fe0 fe0Var, ee5 ee5Var, Store<State> store, String str, Provider<AppConfig> provider, b03 b03Var, OpsMetricTracker opsMetricTracker) {
        if (messengerApi == null) {
            messengerApi = createMessengerApi(ee5Var, str, b03Var);
        }
        return new Api(context, appIdentity, userIdentity, fe0Var, ee5Var, messengerApi, new CallbackHolder(fe0Var, store), new RateLimiter(provider.get()), store, provider, b03Var, opsMetricTracker);
    }

    public static String getFullHostname(String str) {
        return createUniqueIdentifier(str) + PARTIAL_HOSTNAME;
    }

    public static String getServerUrl(AppIdentity appIdentity, Context context) {
        String str;
        String readHostFromManifest = UtilsKt.readHostFromManifest(context);
        if (TextUtils.isEmpty(readHostFromManifest)) {
            str = getFullHostname(appIdentity.appId());
        } else {
            str = createUniqueIdentifier(appIdentity.appId()) + readHostFromManifest;
        }
        return convertHostnameToUrl(str);
    }

    public static String removeInvalidCharacters(String str) {
        return str.replaceAll("[^A-Za-z0-9\\-$]", "");
    }
}
