package o;

import android.app.Application;
import com.mbridge.msdk.MBridgeConstans;
import com.mobiuspace.framework.launchconductor.Policy;
import o.jh4;
/* loaded from: classes4.dex */
public final class m44 implements jh4 {
    public final Application a;

    public m44(Application application) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        this.a = application;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (tq3.a()) {
            sq3.a.a(this.a);
        }
    }

    @Override // o.vg3
    public String tag() {
        return jh4.a.b(this);
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
