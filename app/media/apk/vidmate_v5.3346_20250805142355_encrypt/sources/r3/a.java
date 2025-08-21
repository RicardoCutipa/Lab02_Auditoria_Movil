package r3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import c.b;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tencent.shadow.core.runtime.container.PluginContainerActivity;
/* compiled from: VidMatePluginContainerActivity.java */
@SuppressLint({"Registered"})
/* loaded from: classes.dex */
public class a extends PluginContainerActivity {
    @Override // com.tencent.shadow.core.runtime.container.PluginContainerActivity
    public final String getPartKey() {
        return "vidmate";
    }

    @Override // com.tencent.shadow.core.runtime.container.PluginContainerActivity
    public final void onCallPluginActivityMethodFailed(Exception exc) {
        if (u1.a.f4477o != null) {
            Throwable cause = exc.getCause();
            Throwable th = exc;
            if (cause != null) {
                th = exc.getCause();
            }
            u1.a.f4477o.getClass();
            if (th != null) {
                FirebaseCrashlytics.getInstance().recordException(th);
            }
            z2.a.f4849a.f(th);
        }
        try {
            Class.forName("com.nemo.vidmate.MyApplication").getMethod("startWelcome", Context.class).invoke(null, this);
        } catch (Exception unused) {
            Log.w("shadow", "start WelcomeActivity failed");
        }
    }

    public final String toString() {
        Object pluginActivity = getPluginActivity();
        if (pluginActivity == null) {
            StringBuilder c6 = b.c("null ");
            c6.append(super.toString());
            return c6.toString();
        }
        return pluginActivity.getClass().getName() + " " + super.toString();
    }
}
