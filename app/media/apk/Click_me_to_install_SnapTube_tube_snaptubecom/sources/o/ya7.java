package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.extractor.pluginlib.models.Format;
import o.sz;
/* loaded from: classes4.dex */
public final class ya7 implements sz {
    public final Runnable a;
    public final String b;

    public ya7(Runnable runnable, String str) {
        cr3.f(runnable, "runnable");
        cr3.f(str, Format.Fields.TAG);
        this.a = runnable;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.run();
    }

    @Override // o.vg3
    public String tag() {
        return this.b;
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
