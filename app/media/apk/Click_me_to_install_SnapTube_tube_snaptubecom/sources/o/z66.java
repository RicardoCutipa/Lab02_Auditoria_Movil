package o;

import io.protostuff.WriteSink;
/* loaded from: classes5.dex */
public final class z66 extends h69 implements xj5 {
    public z66(f34 f34Var) {
        super(f34Var);
    }

    @Override // o.xj5
    public void a(int i, float f, boolean z) {
        this.b = this.f.writeInt32LE(Float.floatToRawIntBits(f), this, this.f.writeVarInt32(l49.c(i, 5), this, this.b));
    }

    @Override // o.xj5
    public void b(int i, long j, boolean z) {
        WriteSink writeSink = this.f;
        this.b = writeSink.writeVarInt64(j, this, writeSink.writeVarInt32(l49.c(i, 0), this, this.b));
    }

    @Override // o.xj5
    public void c(int i, int i2, boolean z) {
        f(i, i2, z);
    }

    @Override // o.xj5
    public void d(int i, Object obj, vu6 vu6Var, boolean z) {
        this.b = this.f.writeVarInt32(l49.c(i, 3), this, this.b);
        vu6Var.writeTo(this, obj);
        this.b = this.f.writeVarInt32(l49.c(i, 4), this, this.b);
    }

    @Override // o.xj5
    public void e(int i, boolean z, boolean z2) {
        WriteSink writeSink = this.f;
        this.b = writeSink.writeByte(z ? (byte) 1 : (byte) 0, this, writeSink.writeVarInt32(l49.c(i, 0), this, this.b));
    }

    @Override // o.xj5
    public void f(int i, int i2, boolean z) {
        if (i2 < 0) {
            WriteSink writeSink = this.f;
            this.b = writeSink.writeVarInt64(i2, this, writeSink.writeVarInt32(l49.c(i, 0), this, this.b));
            return;
        }
        WriteSink writeSink2 = this.f;
        this.b = writeSink2.writeVarInt32(i2, this, writeSink2.writeVarInt32(l49.c(i, 0), this, this.b));
    }

    @Override // o.xj5
    public void g(int i, double d, boolean z) {
        this.b = this.f.writeInt64LE(Double.doubleToRawLongBits(d), this, this.f.writeVarInt32(l49.c(i, 1), this, this.b));
    }

    @Override // o.xj5
    public void h(int i, CharSequence charSequence, boolean z) {
        WriteSink writeSink = this.f;
        this.b = writeSink.writeStrUTF8VarDelimited(charSequence, this, writeSink.writeVarInt32(l49.c(i, 2), this, this.b));
    }
}
