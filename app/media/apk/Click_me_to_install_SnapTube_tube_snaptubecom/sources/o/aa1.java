package o;
/* loaded from: classes2.dex */
public class aa1 extends y51 {
    public float a = -1.0f;

    @Override // o.y51
    public void b(com.google.android.material.shape.c cVar, float f, float f2, float f3) {
        cVar.o(0.0f, f3 * f2, 180.0f, 180.0f - f);
        double d = f3;
        double d2 = f2;
        cVar.m((float) (Math.sin(Math.toRadians(f)) * d * d2), (float) (Math.sin(Math.toRadians(90.0f - f)) * d * d2));
    }
}
