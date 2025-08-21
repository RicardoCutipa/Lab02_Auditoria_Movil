package o;
/* loaded from: classes4.dex */
public final class wj9 extends hj9 {
    public byte[] c;

    public wj9(byte[] bArr) {
        super("byte[DeviceKeyHash]");
        this.c = bArr;
    }

    @Override // o.hj9
    public final Object b() {
        return fj9.b(lj9.a(this.c), 4);
    }
}
