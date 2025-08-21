package o;

import java.util.List;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes5.dex */
public final class ax3 {
    public final JunkInfo a;
    public final List b;

    public ax3(JunkInfo junkInfo, List list) {
        cr3.f(junkInfo, "junkInfo");
        cr3.f(list, "children");
        this.a = junkInfo;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final JunkInfo b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax3)) {
            return false;
        }
        ax3 ax3Var = (ax3) obj;
        if (cr3.a(this.a, ax3Var.a) && cr3.a(this.b, ax3Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "JunkInfoWithChildren(junkInfo=" + this.a + ", children=" + this.b + ')';
    }
}
