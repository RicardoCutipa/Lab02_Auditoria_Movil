package b2;

import com.google.firebase.crashlytics.internal.Onboarding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
/* compiled from: FirebaseCrashlytics.java */
/* loaded from: classes.dex */
public final class b implements Callable<Void> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Onboarding f322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f323b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SettingsController f324c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f325d;
    public final /* synthetic */ CrashlyticsCore e;

    public b(Onboarding onboarding, ExecutorService executorService, SettingsController settingsController, boolean z5, CrashlyticsCore crashlyticsCore) {
        this.f322a = onboarding;
        this.f323b = executorService;
        this.f324c = settingsController;
        this.f325d = z5;
        this.e = crashlyticsCore;
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        this.f322a.doOnboarding(this.f323b, this.f324c);
        if (this.f325d) {
            this.e.doBackgroundInitializationAsync(this.f324c);
            return null;
        }
        return null;
    }
}
