package o;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.AppStartRecorder;
import com.wandoujia.base.config.GlobalConfig;
import o.jh4;
/* loaded from: classes4.dex */
public final class do6 implements jh4 {
    public final PhoenixApplication a;
    public final boolean b;

    public do6(PhoenixApplication phoenixApplication, boolean z) {
        cr3.f(phoenixApplication, MimeTypes.BASE_TYPE_APPLICATION);
        this.a = phoenixApplication;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b) {
            z35.O(GlobalConfig.getAppContext());
            AppStartRecorder appStartRecorder = new AppStartRecorder();
            PhoenixApplication.B().registerActivityLifecycleCallbacks(appStartRecorder);
            androidx.lifecycle.j.i.a().getLifecycle().a(appStartRecorder);
            bo6.K().b();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "SATrackerManagerTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
