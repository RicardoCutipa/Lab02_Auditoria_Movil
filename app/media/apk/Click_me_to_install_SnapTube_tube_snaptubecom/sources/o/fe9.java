package o;

import com.mobiuspace.framework.launchconductor.Policy;
import dalvik.system.ZipPathValidator;
import o.jh4;
/* loaded from: classes4.dex */
public final class fe9 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        if (ai.f()) {
            ZipPathValidator.clearCallback();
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
