package o;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.snaptube.premium.activity.ActionSendDispatchActivity;
import com.snaptube.premium.activity.ExploreActivity;
/* loaded from: classes4.dex */
public final class r04 extends ta7 {
    public boolean a;
    public boolean b;

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        k04.a("LaunchTracker onActivityCreated " + activity);
        this.a = activity instanceof ExploreActivity;
        this.b = activity instanceof ActionSendDispatchActivity;
        Application application = activity.getApplication();
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
    }
}
