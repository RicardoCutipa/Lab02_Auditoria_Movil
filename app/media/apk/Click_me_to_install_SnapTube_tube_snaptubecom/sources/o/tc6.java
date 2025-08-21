package o;
/* loaded from: classes5.dex */
public final class tc6 extends hk6 {
    public final String a;
    public final long b;
    public final ud0 c;

    public tc6(String str, long j, ud0 ud0Var) {
        cr3.f(ud0Var, "source");
        this.a = str;
        this.b = j;
        this.c = ud0Var;
    }

    @Override // o.hk6
    public long contentLength() {
        return this.b;
    }

    @Override // o.hk6
    public fp4 contentType() {
        String str = this.a;
        if (str == null) {
            return null;
        }
        return fp4.e.b(str);
    }

    @Override // o.hk6
    public ud0 source() {
        return this.c;
    }
}
