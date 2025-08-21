package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.configs.Config;
import o.sz;
/* loaded from: classes4.dex */
public final class ii4 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        if (Config.W() == 0) {
            Config.Y4(System.currentTimeMillis());
        }
    }

    @Override // o.vg3
    public String tag() {
        return sz.a.b(this);
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
