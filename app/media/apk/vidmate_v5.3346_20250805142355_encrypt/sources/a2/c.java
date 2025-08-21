package a2;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.MissingNativeComponent;
import com.google.firebase.crashlytics.internal.Onboarding;
import com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BreadcrumbAnalyticsEventReceiver;
import com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.UnavailableAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.DisabledBreadcrumbSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.ExecutorUtils;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import p1.c7;
import p1.j4;
import p1.k3;
import p1.m3;
import p1.m4;
import p1.o7;
import p1.v6;
import p1.w3;
import p1.y4;
/* compiled from: Component.java */
/* loaded from: classes.dex */
public /* synthetic */ class c implements f, y4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f97a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f98b;

    public /* synthetic */ c(int i6, Object obj) {
        this.f97a = i6;
        this.f98b = obj;
    }

    public void a(Runnable runnable) {
        v6 a6 = v6.a((Context) this.f98b);
        a6.i().a(new r0.e(a6, runnable));
    }

    public void b() {
        switch (this.f97a) {
            case 0:
                m4.a((Context) this.f98b, null, null).k().f3775o.b("Local AppMeasurementService is starting up");
                return;
            default:
                ((m4) this.f98b).getClass();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger] */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver, com.google.firebase.crashlytics.internal.analytics.BreadcrumbAnalyticsEventReceiver] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver, com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger] */
    @Override // a2.f
    public Object c(t tVar) {
        CrashlyticsNativeComponent crashlyticsNativeComponent;
        DisabledBreadcrumbSource disabledBreadcrumbSource;
        UnavailableAnalyticsEventLogger unavailableAnalyticsEventLogger;
        DisabledBreadcrumbSource disabledBreadcrumbSource2;
        UnavailableAnalyticsEventLogger unavailableAnalyticsEventLogger2;
        switch (this.f97a) {
            case 0:
                return this.f98b;
            default:
                ((CrashlyticsRegistrar) this.f98b).getClass();
                u1.c cVar = (u1.c) tVar.a(u1.c.class);
                CrashlyticsNativeComponent crashlyticsNativeComponent2 = (CrashlyticsNativeComponent) tVar.a(CrashlyticsNativeComponent.class);
                y1.a aVar = (y1.a) tVar.a(y1.a.class);
                cVar.a();
                Context context = cVar.f4488a;
                IdManager idManager = new IdManager(context, context.getPackageName(), (m2.c) tVar.a(m2.c.class));
                DataCollectionArbiter dataCollectionArbiter = new DataCollectionArbiter(cVar);
                if (crashlyticsNativeComponent2 == null) {
                    crashlyticsNativeComponent = new MissingNativeComponent();
                } else {
                    crashlyticsNativeComponent = crashlyticsNativeComponent2;
                }
                Onboarding onboarding = new Onboarding(cVar, context, idManager, dataCollectionArbiter);
                if (aVar != null) {
                    Logger.getLogger().d("Firebase Analytics is available.");
                    ?? crashlyticsOriginAnalyticsEventLogger = new CrashlyticsOriginAnalyticsEventLogger(aVar);
                    b2.a aVar2 = new b2.a();
                    y1.b b6 = aVar.b("clx", aVar2);
                    if (b6 == null) {
                        Logger.getLogger().d("Could not register AnalyticsConnectorListener with Crashlytics origin.");
                        b6 = aVar.b("crash", aVar2);
                        if (b6 != null) {
                            Logger.getLogger().w("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
                        }
                    }
                    if (b6 != null) {
                        Logger.getLogger().d("Firebase Analytics listener registered successfully.");
                        ?? breadcrumbAnalyticsEventReceiver = new BreadcrumbAnalyticsEventReceiver();
                        ?? blockingAnalyticsEventLogger = new BlockingAnalyticsEventLogger(crashlyticsOriginAnalyticsEventLogger, 500, TimeUnit.MILLISECONDS);
                        aVar2.f321b = breadcrumbAnalyticsEventReceiver;
                        aVar2.f320a = blockingAnalyticsEventLogger;
                        unavailableAnalyticsEventLogger2 = blockingAnalyticsEventLogger;
                        disabledBreadcrumbSource2 = breadcrumbAnalyticsEventReceiver;
                    } else {
                        Logger.getLogger().d("Firebase Analytics listener registration failed.");
                        unavailableAnalyticsEventLogger2 = crashlyticsOriginAnalyticsEventLogger;
                        disabledBreadcrumbSource2 = new DisabledBreadcrumbSource();
                    }
                    unavailableAnalyticsEventLogger = unavailableAnalyticsEventLogger2;
                    disabledBreadcrumbSource = disabledBreadcrumbSource2;
                } else {
                    Logger.getLogger().d("Firebase Analytics is unavailable.");
                    disabledBreadcrumbSource = new DisabledBreadcrumbSource();
                    unavailableAnalyticsEventLogger = new UnavailableAnalyticsEventLogger();
                }
                CrashlyticsCore crashlyticsCore = new CrashlyticsCore(cVar, idManager, crashlyticsNativeComponent, dataCollectionArbiter, disabledBreadcrumbSource, unavailableAnalyticsEventLogger, ExecutorUtils.buildSingleThreadExecutorService("Crashlytics Exception Handler"));
                if (!onboarding.onPreExecute()) {
                    Logger.getLogger().e("Unable to start Crashlytics.");
                    return null;
                }
                ExecutorService buildSingleThreadExecutorService = ExecutorUtils.buildSingleThreadExecutorService("com.google.firebase.crashlytics.startup");
                SettingsController retrieveSettingsData = onboarding.retrieveSettingsData(context, cVar, buildSingleThreadExecutorService);
                s1.k.c(buildSingleThreadExecutorService, new b2.b(onboarding, buildSingleThreadExecutorService, retrieveSettingsData, crashlyticsCore.onPreExecute(retrieveSettingsData), crashlyticsCore));
                return new FirebaseCrashlytics(crashlyticsCore);
        }
    }

    public void d() {
        switch (this.f97a) {
            case 0:
                m4.a((Context) this.f98b, null, null).k().f3775o.b("Local AppMeasurementService is shutting down");
                return;
            default:
                ((m4) this.f98b).getClass();
                return;
        }
    }

    public void e(Intent intent) {
        if (intent == null) {
            f().f3767g.b("onUnbind called with null intent");
            return;
        }
        f().f3775o.a(intent.getAction(), "onUnbind called for intent. action");
    }

    public m3 f() {
        return m4.a((Context) this.f98b, null, null).k();
    }

    @Override // p1.y4
    public u1.a h() {
        return ((m4) this.f98b).f3780f;
    }

    @Override // p1.y4
    public j4 i() {
        return ((m4) this.f98b).i();
    }

    @Override // p1.y4
    public e1.c j() {
        return ((m4) this.f98b).f3788n;
    }

    @Override // p1.y4
    public m3 k() {
        return ((m4) this.f98b).k();
    }

    @Override // p1.y4
    public Context l() {
        return ((m4) this.f98b).f3776a;
    }

    public void m(Intent intent) {
        if (intent == null) {
            f().f3767g.b("onRebind called with null intent");
            return;
        }
        f().f3775o.a(intent.getAction(), "onRebind called. action");
    }

    public void n() {
        ((m4) this.f98b).i().n();
    }

    public k3 o() {
        return ((m4) this.f98b).p();
    }

    public c7 p() {
        return ((m4) this.f98b).o();
    }

    public w3 q() {
        return ((m4) this.f98b).m();
    }

    public o7 r() {
        return ((m4) this.f98b).f3781g;
    }

    public /* synthetic */ c(Context context, int i6) {
        this.f97a = i6;
        if (i6 != 1) {
            a1.n.g(context);
            this.f98b = context;
            return;
        }
        a1.n.g(context);
        Context applicationContext = context.getApplicationContext();
        a1.n.g(applicationContext);
        this.f98b = applicationContext;
    }

    public /* synthetic */ c(m4 m4Var) {
        this.f97a = 2;
        a1.n.g(m4Var);
        this.f98b = m4Var;
    }
}
