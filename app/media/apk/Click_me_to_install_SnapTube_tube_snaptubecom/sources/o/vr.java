package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.base.AppStateMonitor;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.uninstall.AppUninstallSurvey;
import o.sz;
/* loaded from: classes4.dex */
public final class vr implements sz {
    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        AppStateMonitor.a aVar = AppStateMonitor.d;
        cr3.e(y, "appContext");
        aVar.a(y).d(new AppUninstallSurvey(y));
        aVar.a(y).d(new nm());
    }

    @Override // o.vg3
    public String tag() {
        return "AppStateMonitorInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
