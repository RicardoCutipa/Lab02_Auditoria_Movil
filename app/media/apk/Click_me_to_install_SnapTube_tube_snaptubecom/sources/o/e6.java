package o;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class e6 implements Application.ActivityLifecycleCallbacks {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Application application) {
            cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
            if (ProductionEnv.isLoggable()) {
                application.registerActivityLifecycleCallbacks(new e6());
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityCreated: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityDestroyed: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityPaused: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityResumed: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        cr3.f(bundle, "outState");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivitySaveInstanceState: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityStarted: " + simpleName);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        ProductionEnv.debugLog("ActivityLogCallbacks", "onActivityStopped: " + simpleName);
    }
}
