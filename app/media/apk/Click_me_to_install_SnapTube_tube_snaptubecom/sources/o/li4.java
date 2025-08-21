package o;
/* loaded from: classes2.dex */
public final class li4 extends x02 {
    public final float a;

    public li4(float f) {
        this.a = f - 0.001f;
    }

    @Override // o.x02
    public boolean a() {
        return true;
    }

    @Override // o.x02
    public void b(float f, float f2, float f3, com.google.android.material.shape.c cVar) {
        float sqrt = (float) ((this.a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.a, 2.0d) - Math.pow(sqrt, 2.0d));
        cVar.n(f2 - sqrt, ((float) (-((this.a * Math.sqrt(2.0d)) - this.a))) + sqrt2);
        cVar.m(f2, (float) (-((this.a * Math.sqrt(2.0d)) - this.a)));
        cVar.m(f2 + sqrt, ((float) (-((this.a * Math.sqrt(2.0d)) - this.a))) + sqrt2);
    }
}
