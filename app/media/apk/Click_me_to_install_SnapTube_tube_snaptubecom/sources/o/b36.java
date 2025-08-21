package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes3.dex */
public abstract class b36 implements sz {
    public abstract Object a();

    public abstract String b();

    @Override // java.lang.Runnable
    public void run() {
        Object a = a();
        if (a != null) {
            x26.f.a().b(b(), a);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "PreloadNetDataTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
