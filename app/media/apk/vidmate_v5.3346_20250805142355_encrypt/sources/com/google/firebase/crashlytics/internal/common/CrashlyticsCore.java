package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.common.CrashlyticsBackgroundWorker;
import com.google.firebase.crashlytics.internal.settings.SettingsDataProvider;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import s1.h;
import s1.k;
import u1.c;
/* loaded from: classes.dex */
public class CrashlyticsCore {

    /* renamed from: a  reason: collision with root package name */
    public final Context f604a;

    /* renamed from: b  reason: collision with root package name */
    public final c f605b;

    /* renamed from: c  reason: collision with root package name */
    public final DataCollectionArbiter f606c;

    /* renamed from: d  reason: collision with root package name */
    public final long f607d;
    public CrashlyticsFileMarker e;

    /* renamed from: f  reason: collision with root package name */
    public CrashlyticsFileMarker f608f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f609g;

    /* renamed from: h  reason: collision with root package name */
    public CrashlyticsController f610h;

    /* renamed from: i  reason: collision with root package name */
    public final IdManager f611i;

    /* renamed from: j  reason: collision with root package name */
    public final BreadcrumbSource f612j;

    /* renamed from: k  reason: collision with root package name */
    public final AnalyticsEventLogger f613k;

    /* renamed from: l  reason: collision with root package name */
    public ExecutorService f614l;

    /* renamed from: m  reason: collision with root package name */
    public CrashlyticsBackgroundWorker f615m;

    /* renamed from: n  reason: collision with root package name */
    public CrashlyticsNativeComponent f616n;

    public CrashlyticsCore(c cVar, IdManager idManager, CrashlyticsNativeComponent crashlyticsNativeComponent, DataCollectionArbiter dataCollectionArbiter, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger, ExecutorService executorService) {
        this.f605b = cVar;
        this.f606c = dataCollectionArbiter;
        cVar.a();
        this.f604a = cVar.f4488a;
        this.f611i = idManager;
        this.f616n = crashlyticsNativeComponent;
        this.f612j = breadcrumbSource;
        this.f613k = analyticsEventLogger;
        this.f614l = executorService;
        this.f615m = new CrashlyticsBackgroundWorker(executorService);
        this.f607d = System.currentTimeMillis();
    }

    public static h a(CrashlyticsCore crashlyticsCore, SettingsDataProvider settingsDataProvider) {
        h d2;
        crashlyticsCore.f615m.checkRunningOnThread();
        crashlyticsCore.e.create();
        Logger.getLogger().d("Initialization marker file created.");
        final CrashlyticsController crashlyticsController = crashlyticsCore.f610h;
        CrashlyticsBackgroundWorker crashlyticsBackgroundWorker = crashlyticsController.f520f;
        Runnable runnable = new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.15
            @Override // java.lang.Runnable
            public void run() {
                File[] l6;
                CrashlyticsController crashlyticsController2 = CrashlyticsController.this;
                InvalidPartFileFilter invalidPartFileFilter = new InvalidPartFileFilter();
                FilenameFilter filenameFilter = CrashlyticsController.f515z;
                File[] l7 = crashlyticsController2.l(invalidPartFileFilter);
                final HashSet hashSet = new HashSet();
                for (File file : l7) {
                    Logger.getLogger().d("Found invalid session part file: " + file);
                    hashSet.add(CrashlyticsController.i(file));
                }
                if (!hashSet.isEmpty()) {
                    for (File file2 : crashlyticsController2.l(new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.16
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file3, String str) {
                            if (str.length() < 35) {
                                return false;
                            }
                            return hashSet.contains(str.substring(0, 35));
                        }
                    })) {
                        Logger.getLogger().d("Deleting invalid session file: " + file2);
                        file2.delete();
                    }
                }
            }
        };
        crashlyticsBackgroundWorker.getClass();
        crashlyticsBackgroundWorker.submit(new CrashlyticsBackgroundWorker.AnonymousClass2(runnable));
        try {
            try {
                crashlyticsCore.f612j.registerBreadcrumbHandler(CrashlyticsCore$$Lambda$1.lambdaFactory$(crashlyticsCore));
                Settings settings = settingsDataProvider.getSettings();
                if (!settings.getFeaturesData().collectReports) {
                    Logger.getLogger().d("Collection of crash reports disabled in Crashlytics settings.");
                    d2 = k.d(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
                } else {
                    if (!crashlyticsCore.f610h.f(settings.getSessionData().maxCustomExceptionEvents)) {
                        Logger.getLogger().d("Could not finalize previous sessions.");
                    }
                    d2 = crashlyticsCore.f610h.m(settingsDataProvider.getAppSettings());
                }
            } catch (Exception e) {
                Logger.getLogger().e("Crashlytics encountered a problem during asynchronous initialization.", e);
                d2 = k.d(e);
            }
            return d2;
        } finally {
            crashlyticsCore.c();
        }
    }

    public static String getVersion() {
        return "17.2.2";
    }

    public final void b(final SettingsDataProvider settingsDataProvider) {
        Future<?> submit = this.f614l.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.2
            @Override // java.lang.Runnable
            public void run() {
                CrashlyticsCore.a(CrashlyticsCore.this, settingsDataProvider);
            }
        });
        Logger.getLogger().d("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Logger.getLogger().e("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e6) {
            Logger.getLogger().e("Problem encountered during Crashlytics initialization.", e6);
        } catch (TimeoutException e7) {
            Logger.getLogger().e("Crashlytics timed out during initialization.", e7);
        }
    }

    public final void c() {
        this.f615m.submit(new Callable<Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                try {
                    boolean remove = CrashlyticsCore.this.e.remove();
                    Logger logger = Logger.getLogger();
                    logger.d("Initialization marker file removed: " + remove);
                    return Boolean.valueOf(remove);
                } catch (Exception e) {
                    Logger.getLogger().e("Problem encountered deleting Crashlytics initialization marker.", e);
                    return Boolean.FALSE;
                }
            }
        });
    }

    public h<Boolean> checkForUnsentReports() {
        CrashlyticsController crashlyticsController = this.f610h;
        if (!crashlyticsController.f539y.compareAndSet(false, true)) {
            Logger.getLogger().d("checkForUnsentReports should only be called once per execution.");
            return k.e(Boolean.FALSE);
        }
        return crashlyticsController.f536v.f4360a;
    }

    public h<Void> deleteUnsentReports() {
        CrashlyticsController crashlyticsController = this.f610h;
        crashlyticsController.f537w.c(Boolean.FALSE);
        return crashlyticsController.f538x.f4360a;
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f609g;
    }

    public h<Void> doBackgroundInitializationAsync(final SettingsDataProvider settingsDataProvider) {
        return Utils.callTask(this.f614l, new Callable<h<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.1
            @Override // java.util.concurrent.Callable
            public h<Void> call() {
                return CrashlyticsCore.a(CrashlyticsCore.this, settingsDataProvider);
            }
        });
    }

    public void log(final String str) {
        final long currentTimeMillis = System.currentTimeMillis() - this.f607d;
        final CrashlyticsController crashlyticsController = this.f610h;
        crashlyticsController.f520f.submit(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.10
            @Override // java.util.concurrent.Callable
            public Void call() {
                if (CrashlyticsController.this.j()) {
                    return null;
                }
                CrashlyticsController.this.f527m.writeToLog(currentTimeMillis, str);
                return null;
            }
        });
    }

    public void logException(final Throwable th) {
        final CrashlyticsController crashlyticsController = this.f610h;
        final Thread currentThread = Thread.currentThread();
        crashlyticsController.getClass();
        final Date date = new Date();
        CrashlyticsBackgroundWorker crashlyticsBackgroundWorker = crashlyticsController.f520f;
        Runnable runnable = new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.11
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:19:0x00ad
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    Method dump skipped, instructions count: 237
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass11.run():void");
            }
        };
        crashlyticsBackgroundWorker.getClass();
        crashlyticsBackgroundWorker.submit(new CrashlyticsBackgroundWorker.AnonymousClass2(runnable));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onPreExecute(com.google.firebase.crashlytics.internal.settings.SettingsDataProvider r21) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.CrashlyticsCore.onPreExecute(com.google.firebase.crashlytics.internal.settings.SettingsDataProvider):boolean");
    }

    public h<Void> sendUnsentReports() {
        CrashlyticsController crashlyticsController = this.f610h;
        crashlyticsController.f537w.c(Boolean.TRUE);
        return crashlyticsController.f538x.f4360a;
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f606c.setCrashlyticsDataCollectionEnabled(bool);
    }

    public void setCustomKey(String str, String str2) {
        final CrashlyticsController crashlyticsController = this.f610h;
        crashlyticsController.getClass();
        try {
            crashlyticsController.e.setCustomKey(str, str2);
            final Map<String, String> customKeys = crashlyticsController.e.getCustomKeys();
            crashlyticsController.f520f.submit(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.13
                @Override // java.util.concurrent.Callable
                public Void call() {
                    CrashlyticsController crashlyticsController2 = CrashlyticsController.this;
                    FilenameFilter filenameFilter = CrashlyticsController.f515z;
                    new MetaDataStore(CrashlyticsController.this.h()).writeKeyData(crashlyticsController2.g(), customKeys);
                    return null;
                }
            });
        } catch (IllegalArgumentException e) {
            Context context = crashlyticsController.f517b;
            if (context != null && CommonUtils.isAppDebuggable(context)) {
                throw e;
            }
            Logger.getLogger().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void setUserId(String str) {
        final CrashlyticsController crashlyticsController = this.f610h;
        crashlyticsController.e.setUserId(str);
        final UserMetadata userMetadata = crashlyticsController.e;
        crashlyticsController.f520f.submit(new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.12
            @Override // java.util.concurrent.Callable
            public Void call() {
                CrashlyticsController crashlyticsController2 = CrashlyticsController.this;
                FilenameFilter filenameFilter = CrashlyticsController.f515z;
                String g6 = crashlyticsController2.g();
                if (g6 == null) {
                    Logger.getLogger().d("Tried to cache user data while no session was open.");
                    return null;
                }
                CrashlyticsController.this.f534t.persistUserId(g6.replaceAll("-", ""));
                new MetaDataStore(CrashlyticsController.this.h()).writeUserData(g6, userMetadata);
                return null;
            }
        });
    }
}
