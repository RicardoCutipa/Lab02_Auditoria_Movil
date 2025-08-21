package o;
/* loaded from: classes5.dex */
public abstract class gj2 implements pm3 {
    public final pm3 a;

    public gj2(pm3 pm3Var) {
        this.a = pm3Var;
    }

    @Override // o.pm3
    public boolean readBool() {
        return this.a.readBool();
    }

    @Override // o.pm3
    public double readDouble() {
        return this.a.readDouble();
    }

    @Override // o.pm3
    public int readEnum() {
        return this.a.readEnum();
    }

    @Override // o.pm3
    public float readFloat() {
        return this.a.readFloat();
    }

    @Override // o.pm3
    public int readInt32() {
        return this.a.readInt32();
    }

    @Override // o.pm3
    public long readInt64() {
        return this.a.readInt64();
    }

    @Override // o.pm3
    public String readString() {
        return this.a.readString();
    }
}
