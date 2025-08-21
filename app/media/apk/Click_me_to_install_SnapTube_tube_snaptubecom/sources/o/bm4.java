package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import o.jh4;
/* loaded from: classes4.dex */
public final class bm4 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        if (Config.I0() < 0) {
            PhoenixApplication.D().B(MediaFileScanner.From.APPLICATION_FIRST_LAUNCH);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "MediaFileScanTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
