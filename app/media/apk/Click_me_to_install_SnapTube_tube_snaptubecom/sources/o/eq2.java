package o;
/* loaded from: classes5.dex */
public abstract class eq2 implements zc7 {
    public final zc7 a;

    public eq2(zc7 zc7Var) {
        cr3.f(zc7Var, "delegate");
        this.a = zc7Var;
    }

    @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // o.zc7, java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "source");
        this.a.s(qd0Var, j);
    }

    @Override // o.zc7
    public l38 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((Object) getClass().getSimpleName());
        sb.append('(');
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }
}
