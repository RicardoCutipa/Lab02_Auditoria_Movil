package o;
/* loaded from: classes3.dex */
public class a68 {
    public static boolean a(float f, float f2, float f3, float f4) {
        float abs = Math.abs(f - f2);
        float abs2 = Math.abs(f3 - f4);
        if (abs < 5.0f && abs2 < 5.0f) {
            return true;
        }
        return false;
    }
}
