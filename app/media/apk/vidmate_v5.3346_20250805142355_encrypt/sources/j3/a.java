package j3;

import android.app.Activity;
import android.app.Application;
import android.os.Process;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.core.manager.installplugin.UnpackManager;
import com.tencent.shadow.dynamic.host.EnterCallback;
import java.io.File;
/* compiled from: AbsInitWorkflow.kt */
/* loaded from: classes.dex */
public abstract class a implements com.nemo.vidmate.update.a {

    /* renamed from: b  reason: collision with root package name */
    public final Application f2077b;

    /* renamed from: c  reason: collision with root package name */
    public volatile PluginConfig f2078c;

    public a(Application application) {
        y4.f.f(application, "context");
        this.f2077b = application;
        c.a(application);
    }

    @Override // com.nemo.vidmate.update.a
    public void a() {
        InstalledApk installedApk;
        if (e3.d.f1200b.exists()) {
            boolean z5 = c.f2079a;
            this.f2078c = c.e(e3.d.f1200b);
            if (this.f2078c != null) {
                if (!c.f2079a) {
                    PluginConfig pluginConfig = this.f2078c;
                    if (pluginConfig == null) {
                        installedApk = null;
                    } else {
                        installedApk = UnpackManager.getInstalledApk(this.f2077b, pluginConfig, "vidmate");
                    }
                    y4.f.c(installedApk);
                    c.f2079a = new File(installedApk.oDexPath, "odexDone").exists();
                    return;
                }
                return;
            }
        }
        Process.killProcess(Process.myPid());
    }

    @Override // com.nemo.vidmate.update.a
    public final PluginConfig b(boolean z5) {
        PluginConfig pluginConfig = this.f2078c;
        if (pluginConfig != null) {
            return pluginConfig;
        }
        if (z5) {
            boolean z6 = c.f2079a;
            return c.e(e3.d.f1200b);
        }
        return null;
    }

    @Override // com.nemo.vidmate.update.a
    public void c(Activity activity, String str, EnterCallback enterCallback) {
        y4.f.f(activity, "currentActivity");
        y4.f.f(str, "toActivityName");
    }

    @Override // com.nemo.vidmate.update.a
    public void d() {
    }

    @Override // com.nemo.vidmate.update.a
    public final InstalledApk e() {
        return UnpackManager.getInstalledApk(this.f2077b, b(true), "vidmate");
    }
}
