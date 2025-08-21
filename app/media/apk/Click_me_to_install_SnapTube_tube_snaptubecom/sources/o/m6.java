package o;

import android.app.Activity;
import android.os.Bundle;
/* loaded from: classes4.dex */
public final class m6 extends ta7 {
    public final kg1 a = new kg1();

    public final String a(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        String hexString = Integer.toHexString(activity.hashCode());
        return simpleName + "{" + hexString + "}";
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        this.a.g(a(activity));
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        cr3.f(activity, "activity");
        this.a.i(a(activity));
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        cr3.f(activity, "activity");
        this.a.l(a(activity));
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        cr3.f(activity, "activity");
        this.a.m(a(activity));
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        cr3.f(activity, "activity");
        this.a.n(a(activity));
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        this.a.o(a(activity));
    }
}
