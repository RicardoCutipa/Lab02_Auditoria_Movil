package o;
/* loaded from: classes2.dex */
public final class wd5 extends x02 {
    public final x02 a;
    public final float b;

    public wd5(x02 x02Var, float f) {
        this.a = x02Var;
        this.b = f;
    }

    @Override // o.x02
    public boolean a() {
        return this.a.a();
    }

    @Override // o.x02
    public void b(float f, float f2, float f3, com.google.android.material.shape.c cVar) {
        this.a.b(f, f2 - this.b, f3, cVar);
    }
}
