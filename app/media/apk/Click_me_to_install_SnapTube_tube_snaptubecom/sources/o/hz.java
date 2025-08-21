package o;
/* loaded from: classes2.dex */
public final class hz {
    public final int a;
    public final float b;

    public hz(int i, float f) {
        this.a = i;
        this.b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hz.class != obj.getClass()) {
            return false;
        }
        hz hzVar = (hz) obj;
        if (this.a == hzVar.a && Float.compare(hzVar.b, this.b) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.a) * 31) + Float.floatToIntBits(this.b);
    }
}
