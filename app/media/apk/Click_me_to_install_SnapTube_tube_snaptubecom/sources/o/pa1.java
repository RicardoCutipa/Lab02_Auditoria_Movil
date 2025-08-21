package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import o.sz;
/* loaded from: classes4.dex */
public final class pa1 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        oa1.c(PhoenixApplication.y());
    }

    @Override // o.vg3
    public String tag() {
        return "ConfigInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
