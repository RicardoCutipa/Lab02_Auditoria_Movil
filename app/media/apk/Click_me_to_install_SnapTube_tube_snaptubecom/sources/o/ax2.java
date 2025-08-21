package o;
/* loaded from: classes.dex */
public final class ax2 {
    public final int a;
    public final uv8 b;

    public ax2(int i, uv8 uv8Var) {
        cr3.f(uv8Var, "hint");
        this.a = i;
        this.b = uv8Var;
    }

    public final int a() {
        return this.a;
    }

    public final uv8 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax2)) {
            return false;
        }
        ax2 ax2Var = (ax2) obj;
        if (this.a == ax2Var.a && cr3.a(this.b, ax2Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.a + ", hint=" + this.b + ')';
    }
}
