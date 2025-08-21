package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import net.pubnative.mediation.config.PubnativeConfigManager;
import o.jh4;
/* loaded from: classes4.dex */
public final class de8 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        if (Config.W4()) {
            PhoenixApplication.B().F().r(true);
            PubnativeConfigManager.getInstance(PhoenixApplication.B().getApplicationContext()).setNeedUpdateConfig(true);
            Config.Z6();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "UpdateVersionTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
