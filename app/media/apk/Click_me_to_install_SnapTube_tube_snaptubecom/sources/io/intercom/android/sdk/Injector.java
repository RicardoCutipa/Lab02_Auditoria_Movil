package io.intercom.android.sdk;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.NotificationManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.intercom.commons.utilities.TimeProvider;
import com.intercom.twig.Twig;
import io.intercom.android.nexus.NexusClient;
import io.intercom.android.sdk.api.Api;
import io.intercom.android.sdk.api.ApiFactory;
import io.intercom.android.sdk.api.DeDuper;
import io.intercom.android.sdk.api.MessengerApi;
import io.intercom.android.sdk.api.TaggingSocketFactory;
import io.intercom.android.sdk.api.UserUpdater;
import io.intercom.android.sdk.conversation.SoundPlayer;
import io.intercom.android.sdk.errorreporting.ErrorReporter;
import io.intercom.android.sdk.exceptions.IntercomIntegrationException;
import io.intercom.android.sdk.helpcenter.api.HelpCenterApi;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.AppIdentity;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.metrics.MetricsStore;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import io.intercom.android.sdk.overlay.OverlayPresenter;
import io.intercom.android.sdk.push.SystemNotificationManager;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.store.StoreFactory;
import io.intercom.android.sdk.utilities.ActivityFinisher;
import io.intercom.android.sdk.utilities.PreferenceKeys;
import io.intercom.android.sdk.utilities.SystemSettings;
import io.intercom.android.sdk.utilities.UuidStringProvider;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import o.b03;
import o.fe0;
import o.y08;
/* loaded from: classes5.dex */
public class Injector {
    private static final int NEXUS_TRAFFIC_TAG = 63987;
    private static final Twig TWIG = LumberMill.getLogger();
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static Injector instance;
    @Nullable
    private Api api;
    private final AppConfig appConfig;
    private final AppIdentity appIdentity;
    private final Application application;
    @Nullable
    private MainThreadBus bus;
    @Nullable
    private ErrorReporter errorReporter;
    @Nullable
    private b03 gson;
    @Nullable
    private HelpCenterApi helpCenterApi;
    @Nullable
    private LifecycleTracker lifecycleTracker;
    @Nullable
    private MessengerApi messengerApi;
    @Nullable
    private MetricTracker metricTracker;
    @Nullable
    private MetricsStore metricsStore;
    @Nullable
    private NexusWrapper nexusClient;
    @Nullable
    private OpsMetricTracker opsMetricTracker;
    @Nullable
    private OverlayPresenter overlayPresenter;
    @Nullable
    private ResetManager resetManager;
    @Nullable
    private Store<State> store;
    @Nullable
    private DeDuper superDeDuper;
    @Nullable
    private SystemNotificationManager systemNotificationManager;
    private final UserIdentity userIdentity;
    @Nullable
    private UserUpdater userUpdater;
    private final ActivityFinisher activityFinisher = new ActivityFinisher();
    private final Provider<AppConfig> appConfigProvider = new Provider<AppConfig>() { // from class: io.intercom.android.sdk.Injector.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public AppConfig get() {
            return Injector.this.appConfig;
        }
    };
    private final Provider<NexusClient> nexusClientProvider = new Provider<NexusClient>() { // from class: io.intercom.android.sdk.Injector.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public NexusClient get() {
            return Injector.this.getNexusClient();
        }
    };
    private final Provider<UserUpdater> userUpdaterProvider = new Provider<UserUpdater>() { // from class: io.intercom.android.sdk.Injector.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public UserUpdater get() {
            return Injector.this.getUserUpdater();
        }
    };
    private final Provider<Api> apiProvider = new Provider<Api>() { // from class: io.intercom.android.sdk.Injector.4
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public Api get() {
            return Injector.this.getApi();
        }
    };
    private final Provider<OverlayPresenter> overlayManagerProvider = new Provider<OverlayPresenter>() { // from class: io.intercom.android.sdk.Injector.5
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public OverlayPresenter get() {
            return Injector.this.getOverlayPresenter();
        }
    };
    private final Provider<UserIdentity> userIdentityProvider = new Provider<UserIdentity>() { // from class: io.intercom.android.sdk.Injector.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public UserIdentity get() {
            return Injector.this.getUserIdentity();
        }
    };
    private final Provider<MetricTracker> metricTrackerProvider = new Provider<MetricTracker>() { // from class: io.intercom.android.sdk.Injector.7
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.intercom.android.sdk.Provider
        public MetricTracker get() {
            return Injector.this.getMetricTracker();
        }
    };

    public Injector(Application application, AppIdentity appIdentity, AppConfig appConfig, UserIdentity userIdentity) {
        this.application = application;
        this.appIdentity = appIdentity;
        this.appConfig = appConfig;
        this.userIdentity = userIdentity;
    }

    public static synchronized Injector get() {
        Injector injector;
        synchronized (Injector.class) {
            injector = instance;
            if (injector == null) {
                throw new IntercomIntegrationException("Intercom was not initialized correctly, Intercom.initialize() needs to be called in onCreate() in your Application class.");
            }
        }
        return injector;
    }

    public static synchronized void initIfCachedCredentials(Application application) {
        synchronized (Injector.class) {
            if (instance != null) {
                return;
            }
            AppIdentity loadFromDevice = AppIdentity.loadFromDevice(application);
            String apiKey = loadFromDevice.apiKey();
            String appId = loadFromDevice.appId();
            if (!appId.isEmpty() && !apiKey.isEmpty()) {
                initWithAppCredentials(application, apiKey, appId);
            }
        }
    }

    public static synchronized void initWithAppCredentials(Application application, String str, String str2) {
        synchronized (Injector.class) {
            if (instance != null) {
                return;
            }
            TWIG.internal("Injector", "Initializing");
            AppIdentity create = AppIdentity.create(str, str2);
            create.persist(application);
            Injector injector = new Injector(application, create, new AppConfig(application), new UserIdentity(application));
            instance = injector;
            application.registerActivityLifecycleCallbacks(injector.getLifecycleTracker());
        }
    }

    public static synchronized boolean isNotInitialised() {
        boolean z;
        synchronized (Injector.class) {
            if (instance == null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    @VisibleForTesting
    public static void setSharedInstance(Injector injector) {
        instance = injector;
    }

    public ActivityFinisher getActivityFinisher() {
        return this.activityFinisher;
    }

    public synchronized Api getApi() {
        try {
            if (this.api == null) {
                this.api = ApiFactory.create(getApplication(), this.appIdentity, this.userIdentity, getBus(), getStore(), ApiFactory.getServerUrl(this.appIdentity, this.application), this.appConfigProvider, getGson(), getOpsMetricTracker());
                this.messengerApi = ApiFactory.messengerApi;
            }
            this.api.updateMaxRequests();
        } catch (Throwable th) {
            throw th;
        }
        return this.api;
    }

    public Provider<Api> getApiProvider() {
        return this.apiProvider;
    }

    public Provider<AppConfig> getAppConfigProvider() {
        return this.appConfigProvider;
    }

    public AppIdentity getAppIdentity() {
        return this.appIdentity;
    }

    public Application getApplication() {
        return this.application;
    }

    public synchronized fe0 getBus() {
        try {
            if (this.bus == null) {
                this.bus = new MainThreadBus(y08.a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.bus;
    }

    public synchronized DeDuper getDeDuper() {
        try {
            if (this.superDeDuper == null) {
                DeDuper deDuper = new DeDuper(this.appConfigProvider, this.application.getSharedPreferences(PreferenceKeys.INTERCOM_DEDUPER_PREFS, 0));
                this.superDeDuper = deDuper;
                deDuper.readPersistedCachedAttributes();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.superDeDuper;
    }

    public synchronized ErrorReporter getErrorReporter() {
        try {
            if (this.errorReporter == null) {
                this.errorReporter = ErrorReporter.create(this.application, getGson(), this.apiProvider);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.errorReporter;
    }

    public synchronized b03 getGson() {
        try {
            if (this.gson == null) {
                this.gson = new b03();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.gson;
    }

    public synchronized HelpCenterApi getHelpCenterApi() {
        try {
            if (this.helpCenterApi == null) {
                this.helpCenterApi = ApiFactory.createHelpCenterApi(getApplication(), this.appIdentity, this.userIdentity, ApiFactory.getServerUrl(this.appIdentity, this.application), getGson());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.helpCenterApi;
    }

    public synchronized LifecycleTracker getLifecycleTracker() {
        try {
            if (this.lifecycleTracker == null) {
                this.lifecycleTracker = LifecycleTracker.create(getSystemNotificationManager(), getMetricsStore(), getErrorReporter(), getDeDuper(), getTimeProvider(), getUserUpdater(), getStore(), getResetManager(), SystemSettings.getTransitionScale(this.application));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.lifecycleTracker;
    }

    public MessengerApi getMessengerApi() {
        if (this.messengerApi == null) {
            this.messengerApi = ApiFactory.messengerApi;
        }
        return this.messengerApi;
    }

    public synchronized MetricTracker getMetricTracker() {
        try {
            if (this.metricTracker == null) {
                this.metricTracker = new MetricTracker(this.userIdentity, getMetricsStore(), getApplication());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.metricTracker;
    }

    public synchronized MetricsStore getMetricsStore() {
        try {
            if (this.metricsStore == null) {
                this.metricsStore = new MetricsStore(getApplication(), getApiProvider(), this.appConfigProvider);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.metricsStore;
    }

    public synchronized NexusClient getNexusClient() {
        try {
            if (this.nexusClient == null) {
                this.nexusClient = new NexusWrapper(LumberMill.getNexusTwig(), NexusClient.defaultOkHttpClientBuilder().k0(new TaggingSocketFactory(SocketFactory.getDefault(), NEXUS_TRAFFIC_TAG)).c(), getBus(), getStore(), getNexusDebouncePeriod());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.nexusClient;
    }

    public long getNexusDebouncePeriod() {
        return TimeUnit.SECONDS.toMillis(1L);
    }

    public synchronized OpsMetricTracker getOpsMetricTracker() {
        try {
            if (this.opsMetricTracker == null) {
                this.opsMetricTracker = new OpsMetricTracker(getMetricsStore(), getTimeProvider(), UuidStringProvider.SYSTEM);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.opsMetricTracker;
    }

    public synchronized OverlayPresenter getOverlayPresenter() {
        try {
            if (this.overlayPresenter == null) {
                this.overlayPresenter = new OverlayPresenter(getApplication(), getBus(), getStore(), this.appConfigProvider, getMetricTracker(), this.userIdentity);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.overlayPresenter;
    }

    public synchronized ResetManager getResetManager() {
        try {
            if (this.resetManager == null) {
                this.resetManager = new ResetManager(getApiProvider(), getUserIdentity(), getOverlayPresenter(), this.appConfigProvider, getStore(), getUserUpdater(), this.application, this.activityFinisher);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.resetManager;
    }

    public synchronized Store<State> getStore() {
        try {
            if (this.store == null) {
                this.store = StoreFactory.createStore(this.apiProvider, this.appConfigProvider, this.nexusClientProvider, this.overlayManagerProvider, this.userUpdaterProvider, new SoundPlayer(this.application, this.appConfigProvider), this.userIdentityProvider, this.application, LumberMill.getLogger(), getBus(), this.metricTrackerProvider);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.store;
    }

    public synchronized SystemNotificationManager getSystemNotificationManager() {
        try {
            if (this.systemNotificationManager == null) {
                this.systemNotificationManager = new SystemNotificationManager((NotificationManager) this.application.getSystemService("notification"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.systemNotificationManager;
    }

    public TimeProvider getTimeProvider() {
        return TimeProvider.SYSTEM;
    }

    public UserIdentity getUserIdentity() {
        return this.userIdentity;
    }

    public synchronized UserUpdater getUserUpdater() {
        try {
            if (this.userUpdater == null) {
                this.userUpdater = new UserUpdater(getApiProvider(), getStore(), getOpsMetricTracker());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.userUpdater;
    }

    public Provider<UserUpdater> getUserUpdaterProvider() {
        return this.userUpdaterProvider;
    }
}
