package o;

import android.app.Application;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import o.jh4;
/* loaded from: classes4.dex */
public final class gb8 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        iv6.k((Application) PhoenixApplication.y());
    }

    @Override // o.vg3
    public String tag() {
        return "UIAdaptTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
