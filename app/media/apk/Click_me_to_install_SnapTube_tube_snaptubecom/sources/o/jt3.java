package o;

import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public final class jt3 {
    public final String a;
    public final Runnable b;

    public jt3(String str, Runnable runnable) {
        cr3.f(str, Format.Fields.TAG);
        cr3.f(runnable, "runnable");
        this.a = str;
        this.b = runnable;
    }

    public final Runnable a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }
}
