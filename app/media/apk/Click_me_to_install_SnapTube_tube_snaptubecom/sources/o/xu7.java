package o;
/* loaded from: classes.dex */
public class xu7 {
    public final String a;
    public final int b;

    public xu7(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xu7)) {
            return false;
        }
        xu7 xu7Var = (xu7) obj;
        if (this.b != xu7Var.b) {
            return false;
        }
        return this.a.equals(xu7Var.a);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }
}
