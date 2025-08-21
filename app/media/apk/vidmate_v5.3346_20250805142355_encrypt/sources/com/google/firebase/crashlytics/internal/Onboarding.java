package com.google.firebase.crashlytics.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.settings.SettingsCacheBehavior;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.crashlytics.internal.settings.model.AppRequestData;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.network.CreateAppSpiCall;
import com.google.firebase.crashlytics.internal.settings.network.UpdateAppSpiCall;
import java.util.concurrent.Executor;
import s1.a;
import s1.g;
import s1.h;
import u1.c;
/* loaded from: classes.dex */
public class Onboarding {

    /* renamed from: a  reason: collision with root package name */
    public final HttpRequestFactory f468a = new HttpRequestFactory();

    /* renamed from: b  reason: collision with root package name */
    public final c f469b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f470c;

    /* renamed from: d  reason: collision with root package name */
    public PackageManager f471d;
    public PackageInfo e;

    /* renamed from: f  reason: collision with root package name */
    public String f472f;

    /* renamed from: g  reason: collision with root package name */
    public String f473g;

    /* renamed from: h  reason: collision with root package name */
    public String f474h;

    /* renamed from: i  reason: collision with root package name */
    public String f475i;

    /* renamed from: j  reason: collision with root package name */
    public String f476j;

    /* renamed from: k  reason: collision with root package name */
    public IdManager f477k;

    /* renamed from: l  reason: collision with root package name */
    public DataCollectionArbiter f478l;

    public Onboarding(c cVar, Context context, IdManager idManager, DataCollectionArbiter dataCollectionArbiter) {
        this.f469b = cVar;
        this.f470c = context;
        this.f477k = idManager;
        this.f478l = dataCollectionArbiter;
    }

    public static void a(Onboarding onboarding, AppSettingsData appSettingsData, String str, SettingsController settingsController, Executor executor) {
        onboarding.getClass();
        if (AppSettingsData.STATUS_NEW.equals(appSettingsData.status)) {
            if (new CreateAppSpiCall(CommonUtils.getStringsFileValue(onboarding.f470c, "com.crashlytics.ApiEndpoint"), appSettingsData.url, onboarding.f468a, CrashlyticsCore.getVersion()).invoke(onboarding.b(appSettingsData.organizationId, str), true)) {
                settingsController.loadSettingsData(SettingsCacheBehavior.SKIP_CACHE_LOOKUP, executor);
            } else {
                Logger.getLogger().e("Failed to create app with Crashlytics service.", null);
            }
        } else if (AppSettingsData.STATUS_CONFIGURED.equals(appSettingsData.status)) {
            settingsController.loadSettingsData(SettingsCacheBehavior.SKIP_CACHE_LOOKUP, executor);
        } else if (appSettingsData.updateRequired) {
            Logger.getLogger().d("Server says an update is required - forcing a full App update.");
            new UpdateAppSpiCall(CommonUtils.getStringsFileValue(onboarding.f470c, "com.crashlytics.ApiEndpoint"), appSettingsData.url, onboarding.f468a, CrashlyticsCore.getVersion()).invoke(onboarding.b(appSettingsData.organizationId, str), true);
        }
    }

    public final AppRequestData b(String str, String str2) {
        return new AppRequestData(str, str2, this.f477k.getAppIdentifier(), this.f473g, this.f472f, CommonUtils.createInstanceIdFrom(CommonUtils.getMappingFileId(getContext()), str2, this.f473g, this.f472f), this.f475i, DeliveryMechanism.determineFrom(this.f474h).getId(), this.f476j, "0");
    }

    public void doOnboarding(final Executor executor, final SettingsController settingsController) {
        c cVar = this.f469b;
        cVar.a();
        final String str = cVar.f4490c.f4500b;
        this.f478l.waitForDataCollectionPermission().o(executor, new g<Void, AppSettingsData>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.2
            @Override // s1.g
            public h<AppSettingsData> then(Void r12) {
                return SettingsController.this.getAppSettings();
            }
        }).o(executor, new g<AppSettingsData, Void>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.1
            @Override // s1.g
            public h<Void> then(AppSettingsData appSettingsData) {
                try {
                    Onboarding.a(Onboarding.this, appSettingsData, str, settingsController, executor);
                    return null;
                } catch (Exception e) {
                    Logger.getLogger().e("Error performing auto configuration.", e);
                    throw e;
                }
            }
        });
    }

    public Context getContext() {
        return this.f470c;
    }

    public boolean onPreExecute() {
        try {
            this.f474h = this.f477k.getInstallerPackageName();
            this.f471d = this.f470c.getPackageManager();
            PackageInfo packageInfo = this.f471d.getPackageInfo(this.f470c.getPackageName(), 0);
            this.e = packageInfo;
            this.f472f = Integer.toString(packageInfo.versionCode);
            String str = this.e.versionName;
            if (str == null) {
                str = IdManager.DEFAULT_VERSION_NAME;
            }
            this.f473g = str;
            this.f475i = this.f471d.getApplicationLabel(this.f470c.getApplicationInfo()).toString();
            this.f476j = Integer.toString(this.f470c.getApplicationInfo().targetSdkVersion);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.getLogger().e("Failed init", e);
            return false;
        }
    }

    public SettingsController retrieveSettingsData(Context context, c cVar, Executor executor) {
        cVar.a();
        SettingsController create = SettingsController.create(context, cVar.f4490c.f4500b, this.f477k, this.f468a, this.f472f, this.f473g, CommonUtils.getStringsFileValue(this.f470c, "com.crashlytics.ApiEndpoint"), this.f478l);
        create.loadSettingsData(executor).f(executor, new a<Void, Object>() { // from class: com.google.firebase.crashlytics.internal.Onboarding.3
            @Override // s1.a
            public Object then(h<Void> hVar) {
                if (!hVar.n()) {
                    Logger.getLogger().e("Error fetching settings.", hVar.i());
                    return null;
                }
                return null;
            }
        });
        return create;
    }
}
