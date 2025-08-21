package y2;

import android.content.Intent;
import android.os.Handler;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4772a;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4772a) {
            case 0:
                if (!MyApplication.f1038n) {
                    Intent intent = new Intent();
                    intent.setClassName(MyApplication.f1031g.getPackageName(), MyPluginManager.getPluginProcessServiceName("vidmate"));
                    try {
                        MyApplication.f1031g.startService(intent);
                        MyApplication.f1038n = true;
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 1:
                File file = e3.d.f1199a;
                com.nemo.vidmate.update.b bVar = (com.nemo.vidmate.update.b) a.C0015a.f1061a;
                bVar.getClass();
                if (e3.d.f1200b.exists()) {
                    PluginConfig pluginConfig = bVar.f2078c;
                    y4.f.c(pluginConfig);
                    f3.c.a(pluginConfig.UUID, "vidmate", PluginProcessService.ppsOpt);
                    return;
                }
                throw new IllegalStateException("runningConfigFile missing");
            default:
                i3.c cVar = i3.c.f1903a;
                i3.c.d();
                Handler handler = i3.c.f1905c;
                if (handler != null) {
                    handler.postDelayed(i3.c.f1907f, 300000L);
                    return;
                }
                return;
        }
    }
}
