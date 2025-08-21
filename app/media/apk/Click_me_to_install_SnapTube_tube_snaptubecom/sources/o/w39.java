package o;

import android.graphics.Rect;
/* loaded from: classes.dex */
public final class w39 {
    public final mc0 a;

    public w39(mc0 mc0Var) {
        cr3.f(mc0Var, "_bounds");
        this.a = mc0Var;
    }

    public final Rect a() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cr3.a(w39.class, obj.getClass())) {
            return cr3.a(this.a, ((w39) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "WindowMetrics { bounds: " + a() + " }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w39(Rect rect) {
        this(new mc0(rect));
        cr3.f(rect, "bounds");
    }
}
