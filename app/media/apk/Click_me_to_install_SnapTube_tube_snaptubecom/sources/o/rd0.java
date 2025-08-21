package o;
/* loaded from: classes2.dex */
public abstract class rd0 {
    public int a;

    public final void a(int i) {
        this.a = i | this.a;
    }

    public void b() {
        this.a = 0;
    }

    public final void c(int i) {
        this.a = (~i) & this.a;
    }

    public final boolean d(int i) {
        if ((this.a & i) == i) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return d(268435456);
    }

    public final boolean g() {
        return d(Integer.MIN_VALUE);
    }

    public final boolean h() {
        return d(4);
    }

    public final boolean i() {
        return d(1);
    }

    public final void j(int i) {
        this.a = i;
    }
}
