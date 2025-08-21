package l;

import android.view.DisplayCutout;
/* compiled from: DisplayCutoutCompat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f2202a;

    public a(DisplayCutout displayCutout) {
        this.f2202a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            return k.b.a(this.f2202a, ((a) obj).f2202a);
        }
        return false;
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f2202a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("DisplayCutoutCompat{");
        c6.append(this.f2202a);
        c6.append("}");
        return c6.toString();
    }
}
