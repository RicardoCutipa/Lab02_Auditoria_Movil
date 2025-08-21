package z0;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static final a e = new a();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f4818a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f4819b = new AtomicBoolean();
    @GuardedBy("sInstance")

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<InterfaceC0068a> f4820c = new ArrayList<>();
    @GuardedBy("sInstance")

    /* renamed from: d  reason: collision with root package name */
    public boolean f4821d = false;

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* renamed from: z0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0068a {
        void a(boolean z5);
    }

    public final void a(boolean z5) {
        synchronized (e) {
            ArrayList<InterfaceC0068a> arrayList = this.f4820c;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                InterfaceC0068a interfaceC0068a = arrayList.get(i6);
                i6++;
                interfaceC0068a.a(z5);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f4818a.compareAndSet(true, false);
        this.f4819b.set(true);
        if (compareAndSet) {
            a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f4818a.compareAndSet(true, false);
        this.f4819b.set(true);
        if (compareAndSet) {
            a(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        if (i6 == 20 && this.f4818a.compareAndSet(false, true)) {
            this.f4819b.set(true);
            a(true);
        }
    }
}
