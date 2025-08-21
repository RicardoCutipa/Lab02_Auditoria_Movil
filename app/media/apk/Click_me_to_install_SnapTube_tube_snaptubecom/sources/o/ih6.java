package o;
/* loaded from: classes2.dex */
public final class ih6 {
    public static final ih6 b = new ih6(0);
    public final int a;

    public ih6(int i) {
        this.a = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ih6.class == obj.getClass() && this.a == ((ih6) obj).a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.a;
    }
}
