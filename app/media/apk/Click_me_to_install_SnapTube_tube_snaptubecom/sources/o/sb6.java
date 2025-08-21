package o;
/* loaded from: classes5.dex */
public class sb6 {
    public static final void a(boolean z, Number number) {
        cr3.f(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
