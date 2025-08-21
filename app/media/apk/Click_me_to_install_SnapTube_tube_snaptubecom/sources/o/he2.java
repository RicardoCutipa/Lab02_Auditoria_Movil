package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class he2 implements sz {
    public final boolean a;

    public he2(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a) {
                je2.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "FcmInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
