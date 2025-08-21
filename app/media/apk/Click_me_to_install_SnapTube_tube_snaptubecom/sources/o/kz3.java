package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.jh4;
/* loaded from: classes4.dex */
public final class kz3 implements jh4 {
    public static final void b() {
        iz3.c();
    }

    @Override // java.lang.Runnable
    public void run() {
        o18.h(new Runnable() { // from class: o.jz3
            @Override // java.lang.Runnable
            public final void run() {
                kz3.b();
            }
        });
    }

    @Override // o.vg3
    public String tag() {
        return "LangPackageLoadTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
