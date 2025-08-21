package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import o.jh4;
/* loaded from: classes4.dex */
public final class qa1 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        if (oa1.a() && fh2.c(y, "key.mars_daemon_enable")) {
            oa1.b(y);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "DaemonAgentInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
