package o;
/* loaded from: classes4.dex */
public class il6 {
    public static int b = 0;
    public static int c = 255;
    public final int a;

    public il6(int i) {
        this.a = i;
    }

    public boolean a() {
        int i = this.a;
        if (i != b && i != c) {
            return true;
        }
        return false;
    }

    public boolean b() {
        if (this.a == b) {
            return true;
        }
        return false;
    }

    public String toString() {
        return String.valueOf(this.a);
    }
}
