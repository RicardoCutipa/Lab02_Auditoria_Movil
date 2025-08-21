package o;
/* loaded from: classes3.dex */
public class ps4 {
    public long a;

    public long a() {
        if (this.a == 0) {
            return 0L;
        }
        return System.currentTimeMillis() - this.a;
    }

    public void b() {
        this.a = System.currentTimeMillis();
    }
}
