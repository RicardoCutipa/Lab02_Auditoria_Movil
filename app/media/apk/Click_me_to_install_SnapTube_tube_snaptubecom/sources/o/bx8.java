package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel;
import o.sz;
/* loaded from: classes4.dex */
public final class bx8 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        HomeSettingsCleanViewModel.r.a();
    }

    @Override // o.vg3
    public String tag() {
        return "WAStatusTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
