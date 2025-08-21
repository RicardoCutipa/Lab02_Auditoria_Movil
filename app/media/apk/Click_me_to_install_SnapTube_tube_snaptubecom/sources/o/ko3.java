package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import o.jh4;
/* loaded from: classes4.dex */
public final class ko3 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        if (Config.x3()) {
            Config.d5(vv7.P(PhoenixApplication.y()));
        }
    }

    @Override // o.vg3
    public String tag() {
        return "InstallVersionInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
