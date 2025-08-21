package m5;
/* compiled from: Settings.java */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public int f2651a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f2652b = new int[10];

    public final int a() {
        if ((this.f2651a & 128) != 0) {
            return this.f2652b[7];
        }
        return 65535;
    }

    public final void b(int i6, int i7) {
        if (i6 >= 0) {
            int[] iArr = this.f2652b;
            if (i6 < iArr.length) {
                this.f2651a = (1 << i6) | this.f2651a;
                iArr[i6] = i7;
            }
        }
    }
}
