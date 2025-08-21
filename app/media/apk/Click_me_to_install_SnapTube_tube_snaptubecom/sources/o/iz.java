package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import com.snaptube.premium.app.PhoenixApplication;
import o.sz;
/* loaded from: classes4.dex */
public final class iz implements sz {
    @Override // java.lang.Runnable
    public void run() {
        AvailabilityChecker.with(PhoenixApplication.y()).check();
    }

    @Override // o.vg3
    public String tag() {
        return "AvailabilityCheckerTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
