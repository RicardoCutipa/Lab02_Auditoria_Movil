package o;
/* loaded from: classes3.dex */
public abstract class hm5 {
    public static int a(int i) {
        return Math.min(Integer.numberOfLeadingZeros((~i) & 255) - 24, 4) + 1;
    }
}
