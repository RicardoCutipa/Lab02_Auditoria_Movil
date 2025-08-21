package o;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes.dex */
public final class v39 {
    public final List a;

    public v39(List list) {
        cr3.f(list, "displayFeatures");
        this.a = list;
    }

    public final List a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cr3.a(v39.class, obj.getClass())) {
            return cr3.a(this.a, ((v39) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return CollectionsKt___CollectionsKt.i0(this.a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
